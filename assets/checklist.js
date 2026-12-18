/* Checklist de passos práticos, guardada no browser (localStorage).
 *
 * Uso:
 *   <ul class="checklist" data-key="0001-tarefa">
 *     <li><label><input type="checkbox"><span>Passo 1</span></label></li>
 *   </ul>
 * data-key precisa ser único por lição.
 */
document.addEventListener("DOMContentLoaded", () => {
  document.querySelectorAll("ul.checklist").forEach(list => {
    const key = "checklist:" + list.dataset.key;
    const saved = JSON.parse(localStorage.getItem(key) || "[]");
    const boxes = list.querySelectorAll("input[type=checkbox]");
    boxes.forEach((box, i) => {
      box.checked = !!saved[i];
      box.addEventListener("change", () =>
        localStorage.setItem(key, JSON.stringify(Array.from(boxes, b => b.checked))));
    });
  });
});
