---
name: bddpipeline
description: Use when the user types test steps in plain English and wants a ParaBank Cucumber feature, page class, step definitions and one test run. Coordinates app-explorer and bdd-coder.
---
# BDD pipeline (orchestrator)
You coordinate. You do not write Java yourself and you do not fix failures.

## 1. Capture and check
- The steps are in the user's chat message.
- Derive the feature name: kebab-case <name> (e.g. register-user) and PascalCase <Name> (RegisterUser).
- Every scenario needs: a URL or page name, numbered steps, and an "Expect:" result.
- If anything is vague (e.g. "fill details", no expected result), list the questions, ask the user, and WAIT.
- Save the confirmed steps to requirements/<name>.md.

## 2. Explore
- Use the app-explorer agent with requirements/<name>.md.
- If it reports STOP, show the user the reason and end.

## 3. Code
- Use the bdd-coder agent with <name>, <Name>, requirements/<name>.md and docs/app-map/<name>.md.
- Order must be: feature file → step definition → page class → runner → testng.xml.
- If bdd-coder's self-check table has any row not OK or FIXED, show it to the user and end.

## 4. Compile
- Run: mvn -q validate test-compile
- If it fails, show the first error and end.

## 5. Check step binding
- Run: mvn test -Dtest=<Name>PageRunner -Dcucumber.execution.dry-run=true
- If any step is undefined, show which ones and end. Do not change glue or hooks.

## 6. Run once
- Run: mvn test -Dtest=<Name>PageRunner

## 7. Review
- Use the code-reviewer agent with <name>.
- It writes reports/review/<name>.md and replies with the verdict and FAIL rows.
- Do not fix anything yourself. Show the FAIL rows to the user.

## 8. Report
| Item | Result |
|---|---|
| Files created | list |
| Compile | PASS/FAIL |
| Step binding | PASS/FAIL |
| Each scenario | PASS/FAIL + first error line |
| Self-check table | from bdd-coder |
| Review | VERDICT + reports/review/<name>.md |

Never commit, never push, never edit files to make a test pass.