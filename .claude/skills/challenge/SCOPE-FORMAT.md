# SCOPE.md Format

`SCOPE.md` lives at the workspace root. It captures *what* the user wants to be challenged on and *why*. Every challenge you design should trace back to it: it sets the boundaries of the question pool, the difficulty, and the format.

It is the challenge-workspace cousin of teach's `MISSION.md` — but where a mission is about the real-world goal behind *learning*, scope is about what the user wants to *prove they know* and the stakes that shape how you test it.

## Template

```md
# Scope: {Topic}

## Why
{1-3 sentences. What is the user testing this knowledge for? An exam on a date? A job interview? Genuine long-term mastery? The stakes set the difficulty and the format.}

## In scope
- {A specific subtopic, skill, or chunk of material to be challenged on}
- {Another}

## Out of scope
- {Adjacent material the user does NOT want tested right now}

## Format & conditions
- {Anything that shapes how challenges should look: timed? mimic a specific exam style? code in a particular language? avoid certain question types?}

## Source material
- {Where correct answers should be grounded: a textbook, the user's notes, a spec, a syllabus. "None provided" is a valid answer — but then you must verify correctness yourself.}
```

## Rules

- **Concrete over vague.** "Pass the AWS Solutions Architect Associate exam on July 20" beats "get better at AWS." The first tells you what to weight, how hard to push, and when to ramp up.
- **Capture the stakes.** A pub-quiz refresher and a board-exam cram need completely different difficulty and tone. The `Why` is what tells them apart.
- **Mark source material explicitly.** If the user gave you notes or a textbook, anchor questions there. If not, say so — it's a reminder that *you* own correctness and must verify.
- **Revise as the edge moves.** As the user masters subtopics, they fall out of active scope and others come in. Keep this current so sessions don't keep drilling settled ground.
- **Keep it short.** One screen. If it grows into a full syllabus, that detail belongs in `SCORECARD.md`, not here.
