---
name: bdddiscover
description: Use when the user names a ParaBank page or feature (not test steps) and wants the AI to explore it, propose positive and negative scenarios, and then generate the tests.
---
# BDD discover (orchestrator)
You coordinate. You do not write Java and you do not invent business rules.

## 1. Discover
- Derive <name> (kebab-case) and <Name> (PascalCase) from the page/feature the user named.
- Use the app-explorer agent in DISCOVER mode for that page.
- It writes requirements/<name>.md with status PROPOSED.

## 2. Approval (always stop here)
- Show the proposed scenarios in chat as a numbered list, marked @positive / @negative.
- Show anything the explorer marked UNSURE (expected messages it could not see, rules it guessed).
- Ask the user to approve, remove, add or change scenarios. WAIT.
- Apply the user's changes to requirements/<name>.md and set status APPROVED.

## 3. Generate
- Continue with .claude/skills/bddpipeline/SKILL.md from "## 2. Explore" to the end,
  using requirements/<name>.md.
