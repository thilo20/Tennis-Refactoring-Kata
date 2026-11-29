# My personal notes (java)

1. applied "Github Copilot Modernization" Extension, https://marketplace.visualstudio.com/items?itemName=vscjava.migrate-java-to-azure
- upgrading java 17 LTS to 2025, see [details](.github/modernize/java-upgrade/java-25-upgrade-1795984605)

2. fix setup for testing with vscode testing extension..
- register java 25 system-wide, providing sudo to Copilot!! (symlink restored)
- adjust .vscode/settings.json

3. infer formatter settings from [TennisGame1.java](java/src/main/java/TennisGame1.java)
- see [details](.vscode/infer-formatter.md)
- surprise: inconsistent style, changes unavoidable!

4. implement test case for using player name in wonPoint()
- fix impl, add note for testing only name of 1st player

5. ask Copilot to fix all problems with TennisGame1.java
- see [details](java/refactor-TennisGame1.md)
- interesting reasoning for "named package" decision!
- problem "unused method parameter" must remain for interface stability
- can consider suppressing rule sonarqube(java:S1172)
- actual refactoring improvements:
  - code readability massively improved, mostly due to "extract method"
  - cognitive complexity reduced!
  - naming conventions applied
  - final and unused parameter cleanups

6. add behavior test for method "TennisGame#wonPoint" about player names, running over all TennisGame implementations
- exposes different limitations and lack of spec
- see [details](java/test-game-behavior.md)

# original

_Support this and all my katas via [Patreon](https://www.patreon.com/EmilyBache)_

# Tennis Refactoring Kata

You can find out more about this exercise and where it comes from in [this YouTube video](https://youtu.be/XifUs1FhWRc). There are also some Guided Learning Hour videos that include demos of me solving parts of it.

* [Refactoring: What you need to know](https://youtu.be/K7xSsNpeM8I) - includes demo of TennisGame3 in C#
* [Refactoring Skills: Extract Function](https://youtu.be/lOAktlPd8uk) - includes demo of TennisGame6 in C#

# The Scenario

Imagine you work for a consultancy company, and one of your colleagues has been doing some work for the Tennis Society. The contract is for 10 hours billable work, and your colleague has spent 8.5 hours working on it. Unfortunately he has now fallen ill. He says he has completed the work, and the tests all pass. Your boss has asked you to take over from him. She wants you to spend an hour or so on the code so she can bill the client for the full 10 hours. She instructs you to tidy up the code a little and perhaps make some notes so you can give your colleague some feedback on his chosen design. You should also prepare to talk to your boss about the value of this refactoring work, over and above the extra billable hours.

There are several versions of this refactoring kata, each with their own design smells and challenges. I suggest you start with the first one, with the class "TennisGame1". The test suite provided is fairly comprehensive, and fast to run. You should not need to change the tests, only run them often as you refactor.

There is a deliberate error in several of the implementations - the player names are hard-coded to "player1" and "player2". After you refactor, you may want to fix this problem and add suitable test cases to prove your fix works.

If you like this Kata, you may be interested in [my books](https://leanpub.com/u/emilybache) and website [SammanCoaching.org](https://sammancoaching.org)

## Kata Description

Here is a description of the problem this code is designed to solve: [Tennis Kata](https://sammancoaching.org/kata_descriptions/tennis.html).

## Questions to discuss afterwards

* How did it feel to work with such fast, comprehensive tests?
* Did you make mistakes while refactoring that were caught by the tests?
* If you used a tool to record your test runs, review it. Could you have taken smaller steps? Made fewer refactoring mistakes?
* Did you ever make any refactoring mistakes and then back out your changes? How did it feel to throw away code?
* What would you say to your colleague if they had written this code?
* What would you say to your boss about the value of this refactoring work? Was there more reason to do it over and above the extra billable hour or so?

## Code Reading Practice
Test your code reading skills. Here is a description of what to do: [Scanning for Code Smells](https://sammancoaching.org/exercises/code_reading.html). There are suitable lists of urls to open in some of the language subdirectories.
