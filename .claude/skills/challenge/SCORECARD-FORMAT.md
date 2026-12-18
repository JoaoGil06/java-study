# SCORECARD.md Format

`SCORECARD.md` is what makes the workspace get smarter over time. It tracks how the user has performed on each item and what is due to come back. Without it, every session is a fresh cold start; with it, you can run real spaced repetition — resurfacing weak and aging items, retiring mastered ones.

It is the engine behind the **spacing** and **desirable difficulty** principles in [SKILL.md](./SKILL.md).

## Structure

Track one row per **item** — a specific testable thing, not a whole challenge file (a single challenge usually exercises several items). Group items under subtopic headings when natural.

```md
# {Topic} Scorecard

_Confidence-weighted: ✅ correct & confident · ⚠️ correct but unsure · ❌ wrong · 💥 wrong but confident (priority)_

## {Subtopic}

| Item | Attempts | Last result | Last seen | Due |
|------|----------|-------------|-----------|-----|
| TCP three-way handshake order | ✅✅ | ✅ | 2026-06-28 | 2026-07-12 |
| Difference between TCP and UDP | ❌✅ | ✅ | 2026-06-30 | 2026-07-03 |
| What a SYN flood attack is | 💥 | ❌ | 2026-06-30 | 2026-07-01 |
```

## Fields

- **Item** — a short, stable description of the one thing being tested. Reuse the exact wording across sessions so history accumulates on one row instead of fragmenting.
- **Attempts** — the running history, most recent last, using the confidence-weighted symbols. The history matters: `❌❌✅` (finally getting it) reads very differently from `✅✅❌` (slipping).
- **Last result / Last seen** — the latest outcome and date, for quick scanning.
- **Due** — when the item should next resurface. This is the spaced-repetition signal you read at the start of a session.

## Scheduling logic

Spread review intervals based on how solidly the user knows an item — this is the core of spaced repetition:

- **Got it wrong (❌ or 💥):** bring it back very soon — next session or the one after.
- **Correct but unsure (⚠️):** short interval — a few days.
- **Correct and confident (✅), repeatedly:** expand the interval each time it's passed — days, then a week, then weeks. Stretching the gap right up to the edge of forgetting is what builds the most durable memory.
- **💥 (confident but wrong) is the priority flag.** These unknown-unknowns are the most valuable things to catch. Surface them fast and write a [record](./RECORD-FORMAT.md).

These intervals are heuristics, not arithmetic to agonize over. The goal is simply: weak and dangerous items come back fast, solid items come back rarely.

## Rules

- **One row per item, reused across sessions.** Don't create a new row each time — append to the attempt history so the trend is visible.
- **Confidence is part of the score, not separate.** Whether the user was sure changes what the result means, so bake it into the symbol.
- **Retire mastered items.** When something has been confidently correct across several well-spaced reviews, mark it (e.g. strike-through or a `## Retired` section) and stop spending session time on it.
- **Keep it scannable.** At the start of a session you should be able to read this in a few seconds and know what's due and what's dangerous. If it grows unwieldy, split retired items out.
