/* Quiz reutilizável com feedback imediato.
 *
 * Uso no HTML:
 *   <div class="quiz" data-correct="2" data-why="Explicação mostrada após responder.">
 *     <p class="q">Pergunta?</p>
 *     <div class="opts">
 *       <button>Opção A</button><button>Opção B</button><button>Opção C</button>
 *     </div>
 *   </div>
 *   <p class="quiz-score"></p>   (opcional: placar)
 *
 * data-correct é o índice (0-based) do botão correto.
 * As opções são embaralhadas a cada carregamento para que a posição não vire pista.
 */
(function () {
  function shuffle(parent) {
    const kids = Array.from(parent.children);
    for (let i = kids.length - 1; i > 0; i--) {
      const j = Math.floor(Math.random() * (i + 1));
      [kids[i], kids[j]] = [kids[j], kids[i]];
    }
    kids.forEach(k => parent.appendChild(k));
  }

  document.addEventListener("DOMContentLoaded", () => {
    const quizzes = document.querySelectorAll(".quiz");
    const score = document.querySelector(".quiz-score");
    let answered = 0, right = 0;
    const render = () => {
      if (score) score.textContent = `${right} de ${quizzes.length} certas na primeira tentativa` +
        (answered < quizzes.length ? ` · faltam ${quizzes.length - answered}` : "");
    };

    quizzes.forEach(quiz => {
      const opts = quiz.querySelector(".opts");
      const buttons = Array.from(opts.querySelectorAll("button"));
      const correct = buttons[Number(quiz.dataset.correct)];
      correct.dataset.ok = "1";
      shuffle(opts);

      const why = document.createElement("p");
      why.className = "why";
      why.setAttribute("aria-live", "polite");
      quiz.appendChild(why);

      let firstTry = true;
      buttons.forEach(btn => btn.addEventListener("click", () => {
        if (btn.dataset.ok) {
          btn.classList.add("correct");
          buttons.forEach(b => (b.disabled = true));
          why.textContent = "✓ " + (quiz.dataset.why || "");
          answered++; if (firstTry) right++;
          render();
        } else {
          btn.classList.add("wrong");
          btn.disabled = true;
          why.textContent = "Ainda não. Relê e tenta outra vez.";
          firstTry = false;
        }
      }));
    });
    render();
  });
})();
