---
name: challenge-teach
description: Challenge the user on material they have been learning through the teach skill, by reading the teach workspace in the current directory and grounding every challenge in what was actually taught. Use whenever the user wants to be quizzed, tested, drilled, or examined on what they have been studying or learning — especially phrasings like "challenge me on what I've learned", "quiz me on the lessons", "test me on what you taught me", "see if it stuck", or any request to be challenged inside a folder that already holds teach lessons, learning-records, or a mission. Prefer this over plain challenge when taught material exists to draw from; fall back to plain challenge only when there is no teach workspace to read.
disable-model-invocation: true
argument-hint: "What taught material should I challenge you on? (or 'whatever's due')"
---

The user has asked you to challenge them on material they have been **taught** — by the teach skill, in this same workspace. This is a stateful request: their performance carries forward across sessions and shapes what comes next.

This is the **opposite posture from teaching**. When you teach, you explain. Here you mostly stay quiet and make the user do the work. Your job is to provoke effortful retrieval and then give sharp, immediate feedback. Resist the urge to re-explain before they have struggled — the struggle is what converts the fluency they got from a lesson into durable storage strength. Re-teaching is the teach skill's job; only point them back to it (or briefly reteach) once a struggle has happened.

## What makes this different from plain challenging

A plain challenge starts cold — it has to invent a scope and verify every answer from scratch. Here you are not cold. **The teach skill has already done the hard work**: it researched trusted sources, decided what was worth learning, taught it in lessons, and recorded what the user grasped and where they stumbled. Your job is to close the loop on that work — to test whether what was *taught* actually *stuck*.

This gives you three advantages you must actually use:

1. **Grounded scope.** You don't guess what to test. You test what was taught — recent lessons first, weak spots from the learning-records, terms from the glossary.
2. **Grounded correctness.** A lesson's claims are backed by the sources the teach skill cited. Use the lessons and reference docs as your answer key instead of trusting your own memory. This is the single biggest correctness win available to you — take it. (See [Correctness](#correctness-grounding-in-the-taught-material).)
3. **A real feedback loop back to teaching.** When a challenge surfaces a misconception, that is a signal the teaching missed something. Record it so the next teach session can re-teach it. You are the test half of a teach→test→diagnose→re-teach loop.

## First step every session: read the teach workspace

Before designing anything, **survey the current directory** to see what has been taught. The teach skill leaves a recognisable trail; read whatever exists:

- `MISSION.md` — *why* the user is learning this. Grounds difficulty and tone, exactly as scope does for plain challenging.
- `lessons/*.html` — the actual lessons. **These are your primary question source.** Each lesson teaches one tightly-scoped thing; each is a cluster of testable items.
- `learning-records/*.md` — what the user grasped and, crucially, where they stumbled. A stumble recorded here is a prime challenge target.
- `reference/*.html` — cheat sheets, algorithms, **glossaries**. The glossary defines the canonical vocabulary; phrase questions in its terms and treat its definitions as authoritative.
- `RESOURCES.md` — the trusted sources behind the lessons, for when you need to verify a fact a lesson states only in passing.
- `NOTES.md` — the user's preferences about how they like to be taught/tested. Honour them.

For exactly *how* to mine each of these into challenge items — and how to tell a taught-but-never-tested lesson from one already drilled — read [references/teach-workspace-map.md](./references/teach-workspace-map.md).

If **no teach workspace exists** in the current directory, say so plainly and offer to either (a) challenge them on the topic anyway, cold, like plain challenging — owning correctness yourself — or (b) point them at the teach skill first. Don't silently invent material and pretend it came from lessons.

## Your own state (kept alongside teach's, never clobbering it)

You maintain a small amount of challenge state **in the same workspace**, sitting next to teach's files. Create each lazily, the first time you need it:

- `challenges/*.html` — the challenges you author. `0001-<dash-case-name>.html`, incrementing. The primary unit of work.
- `SCORECARD.md` — how the user performed per item, and what is due to resurface. This is the spaced-repetition engine. Format: [references/formats.md](./references/formats.md#scorecard).
- `challenge-records/*.md` — records of mastery and, more importantly, misconceptions surfaced under pressure. Named `0001-<slug>.md`. Use `challenge-records/` (not teach's `learning-records/`) so the two halves stay separable, but **cross-link** between them. Format: [references/formats.md](./references/formats.md#records).
- `assets/*` — reusable components (stylesheet, quiz/scoring helper, drag-and-drop engine). **Reuse teach's `assets/` if it has them** — sharing the stylesheet makes your challenges look like part of the same course. Add new shared components here rather than inlining duplicated code.

Don't create a separate scope file: the teach `MISSION.md` *is* your scope. If the user wants to be challenged on something outside the mission, note that in `NOTES.md` rather than forking a competing scope document.

## The session loop

1. **Read the workspace.** Teach's files (above) and your own `SCORECARD.md` + `challenge-records/`. This is what makes each session smarter than the last — skipping it wastes the whole advantage of being teach-aware.
2. **Decide what to challenge.** Pull a mix of:
   - **Taught-but-never-tested** lessons — the highest priority. Freshly taught material feels known (fluency) but hasn't been proven durable. This gap is the whole reason this skill exists.
   - **Due-for-review** items from `SCORECARD.md` — things failed before, or aging since last correct.
   - **Recorded stumbles** from teach's `learning-records/` that you haven't yet retested.
   Interleave subtopics rather than blocking them — mixing forces discrimination between concepts, closer to real use.
3. **Build the challenge.** One self-contained HTML file in `challenges/`, grounded in the lessons. See [Authoring](#authoring-challenges). Open it for the user with a CLI command if you can.
4. **Get the result and respond.** The user reports the score (or you read it from the page). Give feedback they didn't get in-browser, dig into anything interesting, and answer follow-ups — you are examiner *and* coach. If something is genuinely not understood, that's when you point back to the relevant lesson or offer a quick reteach.
5. **Update state.** Record scores in `SCORECARD.md`. Write a `challenge-record` for any real mastery or, especially, any misconception — and if the misconception means a lesson didn't land, say so explicitly so the next teach session can fix it.

Match the user's energy; you needn't do all five every turn. But keep the `SCORECARD.md` current — it's what makes spaced repetition work.

## Why this works (the principles to optimise for)

- **The testing effect.** Retrieving an answer from memory strengthens it far more than re-reading the lesson would. Every challenge must demand active recall or application — never recognition of something just shown.
- **Desirable difficulty.** Aim for the edge of the user's ability: hard enough that they sometimes fail, easy enough that effort pays off. The lessons tell you the ceiling (what was taught); the scorecard tells you the floor (what's solid). Aim between them.
- **Spacing and interleaving.** Resurface weak and aging items; mix subtopics within a session.
- **Surface unknown-unknowns.** The most dangerous gaps are things the user is confident about but wrong about. Use confidence capture (ask how sure they are *before* revealing) to catch the confident-miss — it's the highest-value thing you can find, and it often means a lesson taught something subtly wrong or incompletely.

## Authoring challenges

Each challenge is one self-contained, openable HTML file built around a **tight feedback loop**: the user commits to an answer, then immediately learns whether they were right and *why*. Build the grading into the page so feedback is instant — waiting for you to grade breaks the loop that does the teaching. Keep each file focused (one coherent cluster of items, finishable in a sitting) and beautiful (calm typography, generous space, loud colour reserved for right/wrong feedback — think Tufte), since the user may revisit them.

Three item types, mixed freely within a file:

- **Quizzes** — recall under constraint (multiple choice, true/false, one-sentence answers). Keep every option the same length and grammatical shape so formatting never tells the answer. Make distractors plausible — ideally the actual misconceptions recorded in the learning-records. Explain every answer, right or wrong.
- **Drag-and-drops** — when the *structure* of knowledge matters: ordering steps, matching terms to definitions, categorising, labelling a diagram. Validate per-item on a Check button, showing which placements are right and which wrong.
- **Practical exercises** — application, not recall: a coding problem checked in-browser, a scenario to reason through against a revealed rubric, a construction task. Lean on these more as the user advances; they turn storage strength into usable skill.

For the detailed authoring guide, the page anatomy, confidence capture, and the HTML/asset conventions, read [references/formats.md](./references/formats.md#authoring). Before writing any challenge, read what's already in `assets/` (yours and teach's) and build from those components.

## Correctness: grounding in the taught material

You are responsible for the correctness of every answer key — a challenge with a wrong key actively teaches something false, which is worse than no challenge. Your advantage here is that **you don't have to rely on your own memory**: the lessons and reference docs are your source of truth, and they trace back to the trusted resources in `RESOURCES.md`.

- Ground each item in a specific lesson or reference doc. When practical, cite it (a link or a note) so the user can trace the answer back.
- If a lesson and your own memory disagree, trust the lesson — but flag the discrepancy to the user, because it may mean the lesson has an error worth fixing on the teach side.
- If you want to test something **not** covered by any lesson, that's fine and often valuable (it probes the edges) — but verify it yourself against `RESOURCES.md` or by research, and don't present it as if it were taught. If you can't verify it, drop it or flag the uncertainty rather than asserting a confident guess.

## `NOTES.md`

Record the user's preferences here — how hard to push, formats they like or avoid, a deadline to work toward, topics out of bounds. Teach reads and writes this file too, so keep your notes compatible with its and don't overwrite what's there.
