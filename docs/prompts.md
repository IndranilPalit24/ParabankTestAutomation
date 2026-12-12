## A. New feature (you give the steps)
/bddpipeline
Feature: <name>
Page: <page name / menu path>
Data: <accounts, values — written as constants>

@positive
Scenario: <title>
1. <one action per line>
Expect: <exact visible result>

@negative
Scenario: <title>
1. ...
   Expect: <exact visible result, or "report what the site shows">

Run: explore first, show summary, WAIT for my OK, then generate, self-check, review, run once.

## B. Discover (AI proposes the steps)
/bdddiscover <page name>

## C. Correction (when output is wrong)
In <file:line> you wrote <X>. AGENTS.md / playwright-patterns.md says <rule>.
Fix it, and tell me which rule was unclear.