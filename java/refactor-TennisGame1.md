## 🎾 Fixed — summary

**Resolved in `TennisGame1.java`:**
- Renamed `m_score1`/`m_score2` → `score1`/`score2` (naming convention)
- Made `player1Name` `final` (never reassigned)
- Removed the unused `player2Name` field (and its "value never used" duplicate finding)
- Reduced `getScore()`'s cognitive complexity from 20 → well under 15 by extracting `getTiedScore()`, `getEndGameScore()`, `getRegularScore()`
- Replaced `+=` string concatenation with `StringBuilder.append(...)` (4 locations)
- Added a `default` case to the inner `switch (tempScore)`

**Verified:** `./mvnw clean test` → **BUILD SUCCESS, 232/232 tests pass** — behavior unchanged (constructor API, `wonPoint`/`getScore` semantics all preserved).

**Two findings intentionally left unresolved** (fixing either would silently break things, not just this file):

1. **"Move this file to a named package"** — every file in this project (interface, `TennisGame2`–`7`, the test) uses the default package. Java forbids a named-package class from importing a default-package class, so moving just `TennisGame1` would break `implements TennisGame` and the test's direct reference to it. Fixing this needs a project-wide package migration, which is a much bigger, cross-cutting change — let me know if you want that.
2. **"Remove unused method parameter `player2Name`"** — this is a *new* finding surfaced by removing the unused field. I checked `TennisTest.checkPlayerNameTennisGame1` (`game.wonPoint("Steffi"); // tolerated as "not Bratt"`) which explicitly confirms by design that `TennisGame1` only ever compares against `player1Name` and never uses the second name in its output. Dropping the parameter would change the constructor to a single arg, breaking parity with the other six `TennisGame` implementations (all take `(player1, player2)`) and requiring test call-site changes — an API-breaking move I didn't want to make silently.

Separately, I noticed `TennisTest.java` has its own reported problems (default package + redundant `public` modifiers on test methods) — let me know if you'd like those addressed too.