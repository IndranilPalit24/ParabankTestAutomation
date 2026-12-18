# ParaBank Test Automation — Agent Rules

## Project
Java 17, Maven, Playwright Java, Cucumber 7, TestNG. App: ParaBank (config.properties → QAURL).
Windows machine. Run commands from the project root.

## How work starts
- When the user types test steps in chat, ALWAYS run the bddpipeline skill.
- Never write feature/step/page/runner files straight from chat without app-explorer running first.

## Build order (always)
Gherkin feature → Step Definition → matching Page class → Runner → testng.xml.
The step definition decides which page methods are needed; the page class then implements exactly those.

## Folder conventions (one set per feature, same pattern as Login)
- Requirement:  requirements/<name>.md            (written by the pipeline, kebab-case)
- App map:      docs/app-map/<name>.md            (written by app-explorer)
- Feature:      src/test/resources/features/<name>.feature
- Steps:        src/test/java/StepDefn/<Name>PageStepDefn/<Name>PageStepDefn.java
- Page:         src/test/java/Pages/<Name>Page/<Name>Page.java
- Runner:       src/test/java/Runners/<Name>PageRunner/<Name>PageRunner.java
- Shared steps: src/test/java/StepDefn/CommonSteps/CommonSteps.java
- Navigation:   src/main/java/Utils/Utils.java
- Runner glue (exact): glue = {"Hooks", "StepDefn.<Name>PageStepDefn", "StepDefn.CommonSteps"}
- Do NOT add feature runners to any TestNG XML. Scenarios run through the batch files only:
  testng<N>.xml → Batch<N>Runner (tags = "@testng<N>"), max 4 scenarios each.
  When a new batch is needed, create Batch<N>Runner + testng<N>.xml and add testng<N>.xml to the
  <suite-files> list in BOTH testng.xml and testng-all.xml.

## Reference implementation (copy this structure exactly)
- Feature:      src/test/resources/features/login.feature
- Step class:   src/test/java/StepDefn/LoginPageStepDefn/LoginPageStepDefn.java
- Page class:   src/test/java/Pages/LoginPage/LoginPage.java
- Shared steps: src/test/java/StepDefn/CommonSteps/CommonSteps.java
- Runner:       src/test/java/Runners/LoginPageRunner/LoginPageRunner.java
Before writing any file, read the matching reference file and copy its structure, imports order,
spacing and naming. The reference files win over anything else in this document.

## Code style (the user's style — NOT IntelliJ default)
- 4 spaces, CRLF line endings, no tabs.
- No space before ( after if/switch/catch/for/while/try:  if(  switch(  catch(  for(  while(  try(
- No space before { on methods, if, else, try, catch, static:  ){   try{   }catch(   }else{   static{
- Space before { on class declarations:  public class RegisterPage {
- No spaces around == != + :  x==null   x!=null   "text "+value
- Spaces around = in assignments.
- Comments: //Comment (no space after //).
- No unused imports.

## Feature file rules
- Background: Given User opens the Para Bank application
  (plus "And User is logged in to Para Bank" for every feature except login).
- Every Scenario tagged @positive or @negative.
- Every scenario has a test case ID tag (@TC<number>, matching the test case sheet) and exactly one batch tag (@testng<N>).
- No @testng<N> tag may appear on more than 4 scenarios across all feature files.
- New scenarios go to the lowest batch with fewer than 4; if all are full, create Batch<N>Runner and testng<N>.xml for the next N.
- Given = starting state, When = first action, And = further actions, Then = expected result.
- One Gherkin line = ONE user action or ONE check. Business wording only, no locators.

## Step class rules
- Page object as a field: private final <Name>Page <name>Page = new <Name>Page();
- Mirror the feature file: one method per Gherkin line, annotation text identical to the step,
  method name = step text in camelCase.
- Each method does only what its Gherkin line says (an "enter" step never clicks).
- Quoted values → {string}, numbers → {int}; they become method parameters.
- Section banners in this order:
  //==================== SHARED STEPS ... ====================
  //==================== POSITIVE SCENARIO: <what> ====================
  //==================== NEGATIVE SCENARIO: <what> ====================
- Assertions only in @Then methods, using org.testng.Assert, always with a message.
  If the page changes before the check, call the page's waitFor...() method first.
- Fixed expected texts are private static final String constants at the top of the class.
- NO Locator objects, NO page.locator(...), NO page.navigate(), NO waits written in step classes.
- Never redefine a step that already exists in CommonSteps or another step class.
- Test data: unique values generated in the step (e.g. "user"+System.currentTimeMillis());
  no hardcoded passwords except obviously fake test values.

## Page class rules
- No constructor. First field: private final Page page = PlaywrightManager.getPage();
- One private final Locator per element, initialised inline on one line.
- Locator field names: <what><type> in camelCase — usernameField, loginButton, accountTypeDropdown.
- Action methods take values as parameters: enterUsername(String username).
- Getters return text/state for assertions and wait for the element first (see Waits).
- Page-change waits are separate methods named waitFor<Something>(): waitForAccountsOverviewPage().
- NO assertions, NO test data, NO ConfigurationManager calls, NO page.navigate() in page classes.

## Waits — which wait to use where (NO hard waits)
All waits are condition waits: they continue the moment the condition is true and fail after the
global timeout (config "timeout", set once in PlaywrightManager). Waits live ONLY in page classes.

| Situation | Wait to use | Where |
|---|---|---|
| fill / type / check / selectOption on an input | none — Playwright auto-waits | action method |
| Click on a button or link that SUBMITS a form or NAVIGATES (Login, Register, Transfer, Apply, menu links) | `button.waitFor();` then `button.click();` with comment //Submit button: wait until visible before clicking | action method |
| Any other click (tabs, toggles, checkboxes) | none — auto-wait | action method |
| Reading text (messages, balances, labels) | `element.waitFor();` then `textContent().trim()` | getter |
| Action changes the URL | `page.waitForURL("**/<page>.htm");` | waitFor<Page>() method, called by the @Then step before its assertion |
| Element appears after an action (result panel, table, message) | `element.waitFor();` | waitFor<Element>() method |
| Spinner / loader must disappear | `loader.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));` | inside the action method, after the click |
| Element must be removed from the page | `.setState(WaitForSelectorState.DETACHED)` | waitFor<Element>Gone() method |
| Data loads in background with no visible change (last resort) | `page.waitForLoadState(LoadState.NETWORKIDLE);` + //comment why | waitFor<Something>() method |
| One action known to be slow | `button.click(new Locator.ClickOptions().setTimeout(15000));` | action method |
| Dialog / new tab | handled by the Interactions patterns below — no extra wait | action method |

Use the app map's "Wait after" column to pick the row. If the app map says "nothing visible",
use no wait.
FORBIDDEN: Thread.sleep, page.waitForTimeout, slowMo, any fixed-time delay.

## Interactions (use only when the app map says the element needs it)
- Dropdown (<select>):   accountTypeDropdown.selectOption("SAVINGS");
                         accountTypeDropdown.selectOption(new SelectOption().setLabel("Savings"));
- Checkbox / radio:      termsCheckbox.check();   termsCheckbox.uncheck();   isChecked() for getters
- Hover:                 menuLink.hover();
- Double / right click:  item.dblclick();   item.click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
- Keyboard:              searchField.press("Enter");
- Drag and drop:         sourceItem.dragTo(targetArea);
- File upload:           uploadInput.setInputFiles(Paths.get(filePath));
- Frame:                 private final Locator nameField = page.frameLocator("#frameId").locator("[name='name']");
- Dialog (alert/confirm/prompt) — register BEFORE the action that opens it:
      public String clickDeleteAndAcceptDialog(){
          String[] dialogMessage = new String[1];
          page.onceDialog(dialog -> {
              dialogMessage[0] = dialog.message();
              dialog.accept();
          });
          deleteButton.click();
          return dialogMessage[0];
      }
  (Playwright dismisses dialogs automatically if no handler is registered.)
- New tab / popup:       Page newTab = page.waitForPopup(() -> openInNewTabLink.click());
- JavaScript: page.evaluate(...) ONLY if no Playwright API can do it; add //comment saying why.

## Login and reuse
- The user never writes login steps. Every feature except login gets the Background:
    Given User opens the Para Bank application
    And User is logged in to Para Bank
  Both steps already exist in CommonSteps; credentials come from config.properties.
- Login is ALWAYS done through LoginPage + CommonSteps. No other page class may contain
  username/password/login-button locators, even if the login form is visible on that page
  (e.g. the left panel on the home page).
- Never write credentials into requirements/, docs/app-map/ or any Java file.
- Before adding any locator, search src/test/java/Pages/ for an existing locator to the same
  element. If found, call that page class's method instead of creating a new locator.
- Before adding any step, search src/test/java/StepDefn/ for the same or equivalent step text.
  If found, use that exact text in the feature file and do not write a new method.
- Elements that appear on many pages (left login panel, left menu, header links) belong to ONE
  page class only. If none exists yet, report it instead of creating it inside a feature's page.

## Two ways to start
- /bddpipeline + numbered steps  → user gives the steps (no login lines needed).
- /bdddiscover <page or feature> → app-explorer proposes scenarios, user approves, then the same
  pipeline generates the code.

## Locator preference (in this order — use the first that gives exactly ONE match)
1. page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Register"))
2. page.getByLabel("First Name")
3. page.getByPlaceholder("Enter username")
4. page.getByText("exact visible text")          (messages and static text only)
5. page.locator("#id")   — if the id has a dot: page.locator("[id='customer.firstName']")
6. page.locator("input[name='username']")
7. Short CSS scoped to a container: page.locator("#rightPanel .error")
NEVER: XPath, nth-child / index-based selectors, auto-generated class names.
Locators ONLY from docs/app-map/<name>.md.
If the chosen locator is not from options 1–3, add a one-line comment saying why:
//No label on ParaBank login inputs, using name attribute

## Forbidden
PicoContainer or any DI, ScenarioContext/TestContext, BasePage, PageObjectManager,
Thread.sleep, page.waitForTimeout, slowMo, static mutable fields, constructors in page classes.

## Never
- Never change Hooks, PlaywrightManager, ConfigurationManager, Utils, CommonSteps
  or existing Login files unless the user asks.
- Never change runner glue of existing runners.
- Never git commit or push.

## Known mistakes (never repeat)
- 2026-12-04: Login "enter" steps also clicked Login → double submit. One Gherkin line = one action.
- <date>: <what went wrong> → <rule>
- 2026-12-05: transfer-funds had an action after a Then → actions first, checks last.
- 2026-12-05: negative step placed under POSITIVE banner → steps go under their scenario's banner.
