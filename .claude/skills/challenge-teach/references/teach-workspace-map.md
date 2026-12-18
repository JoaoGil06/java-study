# Reading the teach workspace

The teach skill leaves a structured trail in the workspace directory. This file is how to turn
that trail into well-grounded challenges. Read it at the start of a session, after you've glanced
at what files actually exist (don't assume all of them do — a young workspace may only have a
`MISSION.md` and one lesson).

## The artifacts, and what each is good for

### `MISSION.md` — the why
Teach's mission is the reason the user is learning the topic (an exam, a job, a project, genuine
mastery). **Treat it as your scope.** It sets:
- **Difficulty and tone** — a board-exam cram and a hobbyist refresher need different pressure.
- **Weighting** — test the things the mission cares about more heavily.
- **Format cues** — if the mission is an interview, favour "explain the tradeoff" and design-
  justification items; if it's a written exam, mirror that exam's question styles.

If the mission has shifted since the last challenge session, follow the new one and note it.

### `lessons/*.html` — your primary question source
Each lesson is one tightly-scoped thing the user was taught, and is therefore a **cluster of
testable items**. To mine a lesson:

1. **Read it for claims and skills.** A lesson teaches knowledge ("X is true because…") and usually
   a skill ("given Y, do Z"). Each claim is a potential quiz item; each skill is a potential
   practical exercise.
2. **Pull the worked examples.** A lesson's examples are gold for practicals — re-pose the same
   *kind* of problem with different numbers/inputs so the user must apply, not recall.
3. **Harvest its distractors.** Lessons often name the common mistake or the tempting-but-wrong
   approach. Those make the best multiple-choice distractors — far better than implausible filler.
4. **Reuse its vocabulary and styling.** Phrase items in the lesson's terms, and link the lesson's
   stylesheet so the challenge looks like part of the same course.

**Coverage tracking — the most important read.** Compare the set of lessons against what your
`SCORECARD.md` and `challenges/` have already tested. A lesson that has been *taught but never
challenged* is your top priority: freshly taught material produces fluency (it feels known) without
storage strength (it isn't durable yet). Closing that gap is the core job of this skill. A simple
way to track it: keep scorecard item names that reference the lesson (e.g. "L3: dependency
inversion at the boundary") so you can see at a glance which lessons have rows and which don't.

### `learning-records/*.md` — where the user stumbled
These are teach's notes on what was grasped and what wasn't — the equivalent of architectural
decision records for learning. They are the highest-signal targets you have:
- **A recorded stumble** is a known weak point. Build an item that hits it directly, then retest it
  on a spaced schedule until it's solidly correct.
- **A recorded mastery** tells you where *not* to spend time — or where to push harder, into the
  next level of difficulty.
- They also reveal **patterns** ("strong on syntax, weak on edge-case reasoning") that tell you how
  to aim a whole session, not just one item.

Cross-link: when you write a `challenge-record` about a misconception, reference the relevant
`learning-record` so the teach and challenge halves stay connected.

### `reference/*.html` — cheat sheets, algorithms, glossaries
These are the compressed, durable essence of the lessons, built for quick reference.
- **The glossary is authoritative.** Use its exact terms and definitions. If you test a definition,
  the glossary's wording is the answer key. Inconsistent vocabulary between lesson, glossary, and
  challenge confuses the user and undermines the loop.
- Algorithms and code snippets in reference docs are ready-made ordering drag-and-drops (shuffle the
  steps) and code-judgment items (introduce one bug and ask the user to find it).

### `RESOURCES.md` — the trusted sources
The citations behind the lessons. Use these when you need to **verify** a fact that a lesson states
only in passing, or when you want to test something at the edge of (or just beyond) what was taught.
Never trust your parametric memory over a cited source.

### `NOTES.md` — preferences
Shared with teach. Read it for how the user likes to work (push hard? avoid certain formats? a
deadline?). Write to it when the user expresses a new preference — but append, don't overwrite
teach's notes.

## Turning the survey into a session plan

After reading the above, you should be able to answer:
- **What's new and untested?** (taught-but-never-challenged lessons → top priority)
- **What's weak?** (recorded stumbles + scorecard ❌/💥 items → bring back fast)
- **What's aging?** (scorecard items last seen a while ago, even if previously correct)
- **What discriminations are worth forcing?** (subtopics to interleave so the user must tell them
  apart)

Build one focused challenge that blends a couple of these — usually one or two new-material items
plus one or two spaced/weak items — rather than a wall of questions on a single lesson. The blend is
what produces interleaving and spacing at the same time.
