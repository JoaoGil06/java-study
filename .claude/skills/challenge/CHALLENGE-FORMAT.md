# Challenge Format

A challenge is the main thing you produce — one self-contained HTML file in `./challenges/`, titled `0001-<dash-case-name>.html` where the number increments each time. This guide is how to author one well. Read it alongside whatever is already in `./assets/`, and build from those components rather than starting from scratch.

## What makes a good challenge

- **Self-contained and openable.** One HTML file that runs by double-clicking — link out only to your own `./assets/`. Open it for the user with a CLI command when you can.
- **Built around a tight feedback loop.** The user commits to an answer, then immediately learns whether they were right and *why*. Build the grading into the page so the feedback is instant and automatic; making the user wait for you to grade breaks the loop that does the teaching.
- **Beautiful and clean.** The user may revisit these. Calm typography, generous spacing, restrained color — feedback green/red is the only place loud color earns its keep. Think Tufte. The shared stylesheet in `./assets/` is what keeps every challenge looking like one coherent set.
- **Focused.** One challenge tests a small, coherent cluster of items — not the whole topic. Short enough to finish in a sitting; working memory is small and a wall of questions just induces skimming.
- **Mixed, when it helps.** A single file can hold several question types (a few quiz items, then a drag-and-drop, then a practical). Interleaving subtopics within one challenge is good — it forces discrimination between concepts.

## Anatomy of the page

1. **A short heading** naming what's being tested — no preamble.
2. **The challenge items themselves.**
3. **A check/grade affordance** — per-item or a "Check all" button — that reveals correctness and the explanation.
4. **A results summary** at the end: score, and ideally which items were missed, so the user (and you) can read off how it went.

Make the result easy to report back. A simple visible summary line the user can read to you (e.g. "Score: 7/10 — missed: SYN flood, MTU") is enough to update the `SCORECARD.md`. You don't need server-side persistence.

## Confidence capture

Where catching unknown-unknowns matters, let the user mark how sure they are *before* the answer is revealed — a quick "sure / unsure" toggle per item. Fold it into the result so a confident-miss stands out, since that maps to the 💥 priority flag in the [scorecard](./SCORECARD-FORMAT.md). Don't force it onto every item; use it where overconfidence is the real risk.

## Authoring each type

### Quizzes

- Render options in a stable, neutral layout. Keep options the same length and grammatical shape so nothing tells the answer through formatting — a longer or more-hedged correct option lets the user game it instead of knowing it.
- On check: mark each option right/wrong and reveal a one-line explanation for *why the right answer is right and the tempting wrong one is wrong*. Explanation on every item, not just misses.
- Make wrong options plausible — ideally real misconceptions. A distractor nobody would pick tests nothing.

### Drag-and-drops

Use these when the *structure* of knowledge matters — ordering, matching, categorizing, labeling a diagram. They test relationships that multiple choice can't.

- Use the HTML Drag and Drop API (`draggable="true"` + `dragstart`/`dragover`/`drop`) or pointer events. A reusable drag-and-drop engine belongs in `./assets/` — hand-rolling drag logic per file is wasteful and bug-prone, so build it once and import it.
- Give clear drop zones, snap items into place, and validate on drop or on a "Check" button. On check, show which placements are correct and which are wrong — don't just give a single pass/fail for the whole set, or the user can't learn from it.
- Make it forgiving to handle (large targets, easy re-dragging). The difficulty should live in *knowing the right arrangement*, never in fighting the interface.

### Practical exercises

Application, not recall. The form follows the topic:

- **Code:** a prompt and a text area for the solution. Auto-check where you can — run assertions in-browser against expected output, or compare to a worked solution revealed on submit.
- **Scenario / case:** present a situation, take the user's free-text reasoning, then reveal a model answer and the key points to compare against. Auto-grading free text is hard — instead, reveal a sharp rubric so the user can grade themselves honestly, and have them report the result.
- **Construction:** build a sentence, balance an equation, assemble a query — validate the constructed artifact where the rules allow it.
- **Off-screen action:** for skills performed away from the screen, the HTML holds the brief and a checklist; the user does the thing and reports back.

## Reuse and assets

Before authoring, read `./assets/`. The first components a workspace earns are a **shared stylesheet** and a **drag-and-drop engine**; a **quiz/scoring helper** that handles check, reveal, confidence, and the results summary is the natural third. When a challenge needs something new and reusable, write it as a component in `./assets/` and link to it — never inline code a future challenge would copy. Consistent components are what let you author the tenth challenge in minutes instead of rebuilding the wheel each time.
