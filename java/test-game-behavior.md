# prompt

apply #sym:checkPlayerNameTennisGame1 to all TennisGame implementations using reflection. Ignore current test results.

# answer

## 🎾 Done

Generalized `checkPlayerNameTennisGame1` into a reflection-driven parameterized test, `checkPlayerNameTolerance`, that runs the exact same scenario against all 7 implementations:

```java
public static Stream<Class<? extends TennisGame>> getAllTennisGameClasses() {
    return Stream.of(TennisGame1.class, TennisGame2.class, TennisGame3.class, TennisGame4.class,
            TennisGame5.class, TennisGame6.class, TennisGame7.class);
}

@ParameterizedTest
@MethodSource("getAllTennisGameClasses")
public void checkPlayerNameTolerance(Class<? extends TennisGame> gameClass) throws ReflectiveOperationException {
    TennisGame game = gameClass.getDeclaredConstructor(String.class, String.class).newInstance("Bratt", "Greg");
    game.wonPoint("Bratt"); // only test name of first player
    game.wonPoint("Greg");
    game.wonPoint("Steffi"); // tolerated as "not Bratt"
    assertEquals("Fifteen-Thirty", game.getScore());
}
```

Removed the now-unused `org.junit.jupiter.api.Test` import since the single `@Test` method is gone.

**Result** (238 tests run, as requested — results ignored, not fixed):

| # | Implementation | Outcome |
|---|---|---|
| 1 | `TennisGame1` | ✅ Pass |
| 2 | `TennisGame2` | ❌ `Love-Forty` instead of `Fifteen-Thirty` |
| 3 | `TennisGame3` | ❌ `Love-Forty` instead of `Fifteen-Thirty` |
| 4 | `TennisGame4` | ✅ Pass |
| 5 | `TennisGame5` | 💥 `IllegalArgumentException: Invalid player name.` (`TennisGame5.wonPoint`) |
| 6 | `TennisGame6` | ❌ `Love-Forty` instead of `Fifteen-Thirty` |
| 7 | `TennisGame7` | ❌ `Current score: Love-Forty, enjoy your game!` instead of `Fifteen-Thirty` |

The failures reveal real behavioral differences: `TennisGame2/3/6/7` compare `playerName` against the literal `"player1"` string rather than the stored name, so `"Bratt"`/`"Greg"`/`"Steffi"` all fall through to player2's score (0-3 → `Love-Forty`); `TennisGame5` throws on any unrecognized name instead of tolerating it. `./mvnw test` now reports `BUILD FAILURE` (4 failures, 1 error) — left as-is per your instruction, since this test is meant to characterize the divergence, not to be made green.