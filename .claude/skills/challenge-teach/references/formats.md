# Formats: scorecard, records, and challenge authoring

Three things this skill writes, gathered in one place. Read the section you need.

---

## <a id="scorecard"></a>SCORECARD.md

The spaced-repetition engine. Without it every session is a cold start; with it you resurface weak
and aging items and retire mastered ones. Track **one row per item** — a specific testable thing,
not a whole challenge file. Where it helps, name items so they trace back to a lesson, so you can
see which lessons are covered.

```md
# {Topic} Scorecard

_Confidence-weighted: ✅ correct & confident · ⚠️ correct but unsure · ❌ wrong · 💥 wrong but confident (priority)_

## {Subtopic or lesson}

| Item | Attempts | Last result | Last seen | Due |
|------|----------|-------------|-----------|-----|
| L2: what a port is (core-owned interface) | ❌✅ | ✅ | 2026-06-30 | 2026-07-07 |
| L2: port vs adapter distinction | ❌ | ❌ | 2026-06-30 | 2026-07-01 |
| L4: driving vs driven, by who-calls-whom | 💥 | ❌ | 2026-06-30 | 2026-07-01 |
```

**Fields.** *Item*: short, stable description — reuse the exact wording across sessions so history
accumulates on one row. *Attempts*: running history, most recent last, in the confidence symbols
(`❌❌✅` "finally got it" reads differently from `✅✅❌` "slipping"). *Last result / Last seen*:
latest outcome and date. *Due*: when it should next resurface — the signal you read at session start.

**Scheduling** (heuristics, not arithmetic):
- Wrong (❌ / 💥): bring back next session or the one after.
- Correct but unsure (⚠️): a few days.
- Correct and confident (✅), repeatedly: stretch the interval each pass — days, then a week, then
  weeks. Pushing right up to the edge of forgetting builds the most durable memory.
- 💥 (confident but wrong) is the **priority flag** — the unknown-unknown. Surface fast, write a record.

**Rules.** One row per item, reused across sessions. Confidence is part of the symbol, not separate.
Retire items that have been confidently correct across several spaced reviews (strike-through or a
`## Retired` section) so sessions don't re-drill settled ground. Keep it scannable.

---

## <a id="records"></a>challenge-records/*.md

Where the `SCORECARD.md` tracks *that* an item was right/wrong and *when* it's due, a record captures
the *insight* behind a result — the thing that should change how you challenge (or how teach should
re-teach) next time. Sequential numbering: `0001-slug.md`.

```md
# {Short title of what was demonstrated or revealed}

{1–3 sentences: what surfaced under pressure, why it matters for future sessions, and — if it
means a lesson didn't land — which lesson to revisit. Cross-link teach's [[learning-records/NNNN]]
and related [[challenge-records/NNNN]].}
```

**Write one when:**
1. A misconception surfaced under pressure — especially confident-but-wrong (💥). Highest value:
   it's an unknown-unknown, often predicts related errors, and may mean a lesson taught something
   subtly wrong. Note which lesson, so teach can fix it.
2. The user demonstrated real mastery of something hard — raises the floor; stop spending time there.
3. A pattern emerged across items (e.g. "strong on recall, weak whenever reasoning about edge cases").
4. The result shifted scope — a weak area they didn't know they had, or a topic now settled.

**Not** for routine right/wrong results (that's the scorecard) or one-off slips with no pattern.

**Supersession:** when a later record shows a misconception corrected or a "mastered" item decayed,
mark the old one `Status: superseded by NNNN` rather than deleting — the arc is useful signal.

---

## <a id="authoring"></a>Authoring a challenge (HTML)

One self-contained HTML file per challenge, `challenges/0001-<dash-case-name>.html`, openable by
double-click. Link out only to your own `assets/` (or teach's). Build grading into the page so
feedback is instant and automatic — making the user wait for you to grade breaks the loop that does
the teaching.

### Page anatomy
1. A short heading naming what's tested — no preamble.
2. The challenge items.
3. A check/grade affordance (per-item or a "Check all" button) that reveals correctness + explanation.
4. A results summary the user can read back to you — e.g. a copy-pasteable line
   `Score: 7/10 · ✅ ✅ ❌ … · missed: port-vs-adapter, who-dials`. That line is what you log to the
   scorecard; no server-side persistence needed.

### Confidence capture
Where catching unknown-unknowns matters, let the user mark "sure / unsure" *before* revealing the
answer, and fold it into the result so a confident-miss stands out (the 💥 flag). Use it where
overconfidence is the real risk — don't force it onto every item.

### The three item types
- **Quizzes.** Stable, neutral option layout; every option the same length and grammatical shape so
  nothing tells the answer through formatting. On check, mark each option right/wrong and reveal a
  one-line *why the right answer is right and the tempting wrong one is wrong*. Distractors should be
  real misconceptions — mine them from the lessons' "common mistake" notes and the learning-records.
- **Drag-and-drops.** For structure: ordering, matching, categorising, labelling. Use the HTML Drag
  and Drop API (`draggable` + `dragstart`/`dragover`/`drop`) or pointer events, with a reusable
  engine in `assets/`. Large, forgiving drop targets; snap into place; validate per-item on a Check
  button and show which placements are right/wrong (not one pass/fail for the set). Difficulty must
  live in knowing the arrangement, never in fighting the interface.
- **Practical exercises.** Application. *Code:* a prompt + text area, auto-checked by in-browser
  assertions or compared to a revealed worked solution. *Scenario:* present a situation, take the
  user's free-text reasoning, then reveal a sharp rubric for honest self-grading. *Construction:*
  build the artifact and validate it where the rules allow. Lean on these more as the user advances.

### Reuse and assets
Before authoring, read what's in `assets/` — yours and teach's. The first components a workspace
earns are a **shared stylesheet** (reuse teach's if present, so challenges match the lessons) and a
**drag-and-drop engine**; a **quiz/scoring helper** (check, reveal, confidence, results summary) is
the natural third. When you write something new and reusable, put it in `assets/` and link it —
never inline code a future challenge would duplicate. Use classic `<script src>` and `<link>` (not
ES modules) so files open straight from disk via `file://`.
