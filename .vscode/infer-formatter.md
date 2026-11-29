## Summary 🎾

I inferred the formatter settings from **`TennisGame1.java`** by analyzing its actual (and cross-checking against the rest of the project's) structural conventions, rather than relying on the pre-existing generic Eclipse built-in profile — which I found had forced tabs and uniform same-line braces, not matching the real code.

**What the analysis revealed and what I changed in `.vscode/java-formatter.xml`:**

| Setting | Was | Now (inferred) | Evidence |
|---|---|---|---|
| `tabulation.char` | `mixed` (tabs) | `space` | File uses real space indentation throughout |
| `tabulation.size` / `indentation.size` | 8 / 4 | 4 / 4 | 4-space indent levels observed consistently |
| `brace_position_for_block` | `end_of_line` | `next_line` | `if`/`for` blocks put `{` on its own line |
| `brace_position_for_switch` | `end_of_line` | `next_line` | `switch (...)\n{` pattern |
| `insert_new_line_before_else_in_if_statement` | do not insert | `insert` | `}\nelse if (...)` — else on its own line |
| `indent_switchstatements_compare_to_switch` | `false` | `true` | `case` labels indented one level past `switch` |

Note: class/method/constructor declaration braces stayed `end_of_line` (same line) — that pattern was already correct, confirmed consistent across the whole codebase.

**Validated** by reformatting `TennisGame1.java` and diffing against the original: the only remaining differences are inconsistent operator spacing (`m_score1==m_score2` → `m_score1 == m_score2`) and an inline `else { ... }` expanded to a block — both are things a deterministic formatter cannot (and shouldn't) preserve, since the original file itself is inconsistent there (it's the kata's intentionally "smelly" seed code).

**Build verification:** `./mvnw clean test` → **BUILD SUCCESS, 231/231 tests pass**, with the formatter now running automatically as part of the build using these corrected settings.

All 9 Java files were reformatted again as a result (same as last time, since the plugin is bound to the build lifecycle) — but this time using settings that genuinely reflect the project's own style rather than generic Eclipse defaults. Let me know if you'd like to review the diffs on the other files or tune further before keeping this.