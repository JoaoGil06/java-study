# Record Format

Records live in `./records/` and use sequential numbering: `0001-slug.md`, `0002-slug.md`, etc. Create the directory lazily — only when you write the first record.

They are the challenge-workspace cousin of teach's learning records, but tuned for assessment. Where the `SCORECARD.md` tracks *that* an item was right or wrong and *when* it's due, a record captures the *insight* behind a result — the kind of thing that should change how you challenge the user next time, and that a row in a table can't hold.

## Template

```md
# {Short title of what was demonstrated or revealed}

{1-3 sentences: what surfaced under pressure, and why it matters for future sessions.}
```

That's the whole format. A record can be a single paragraph. The value is capturing the insight and *why* it changes what to do next — not in filling out sections.

## When to write a record

Write one when any of these is true:

1. **A misconception surfaced under pressure** — especially a confident-but-wrong (💥) answer. These are the highest-value records: they reveal an unknown-unknown, often predict related errors, and should be retested deliberately until corrected.
2. **The user demonstrated real mastery of something hard** — not a lucky guess, but clear command of a difficult item. This raises the floor; you can stop spending time here and push into harder territory.
3. **A pattern emerged across items** — e.g. "strong on syntax, weak whenever a question requires reasoning about edge cases." Patterns are more actionable than any single result because they tell you *how* to aim the next session.
4. **The scope shifted because of what a result revealed** — the user discovered a weak area they didn't know they had, or a topic turned out to be settled. Cross-link to [[SCOPE.md]] and update it.

### What does *not* qualify

- A routine right-or-wrong result. That's what the `SCORECARD.md` is for. A record is for the *insight*, not the score.
- A one-off slip with no pattern behind it. Wait to see if it recurs.

## Numbering

Scan `./records/` for the highest existing number and increment by one.

## Supersession

When a later record shows a misconception has been corrected, or that a "mastered" item has decayed, mark the old record `Status: superseded by NNNN` rather than deleting it. The arc of how the user's understanding moved is itself useful signal for calibrating difficulty.
