/* Widgets d'exercice réutilisables pour toutes les leçons.
 * Script classique (pas un module ES) : il marche en ouvrant le fichier directement (file://).
 *
 *   Teach.quiz(el, [{ prompt, file?, code?, options: [...], answer: index, explain: html }])
 *   Teach.classify(el, { zones: [...], items: [{ name, zone, why: html }] })
 *   Teach.recall(el, [{ prompt: html, answer: html }])
 *
 * Règle de conception des quiz : toutes les options d'une question ont le même nombre de mots,
 * et la position de la bonne réponse varie d'une question à l'autre.
 */
(function () {
  "use strict";

  function h(tag, attrs, ...kids) {
    const el = document.createElement(tag);
    for (const [k, v] of Object.entries(attrs || {})) {
      if (v === false || v == null) continue;
      if (k === "html") el.innerHTML = v;
      else el.setAttribute(k, v === true ? "" : v);
    }
    for (const kid of kids.flat()) {
      if (kid == null) continue;
      el.append(kid instanceof Node ? kid : document.createTextNode(String(kid)));
    }
    return el;
  }

  /* QCM : retour immédiat au clic, une seule tentative par question. */
  function quiz(root, questions) {
    let answered = 0;
    let correct = 0;
    const score = h("p", { class: "quiz-score", "aria-live": "polite" });

    questions.forEach((q, i) => {
      const box = h("div", { class: "q" });
      box.append(h("p", { class: "q-prompt" }, h("span", { class: "q-num" }, i + 1 + ". "), h("span", { html: q.prompt })));
      if (q.file) box.append(h("p", { class: "q-file" }, q.file));
      if (q.code) box.append(h("pre", { class: "q-code" }, h("code", {}, q.code)));

      const opts = h("div", { class: "q-options", role: "group" });
      const fb = h("div", { class: "q-feedback", "aria-live": "polite" });

      q.options.forEach((label, j) => {
        const b = h("button", { type: "button", class: "q-opt" }, label);
        b.addEventListener("click", () => {
          if (box.dataset.done) return;
          box.dataset.done = "1";
          answered++;
          const ok = j === q.answer;
          if (ok) correct++;
          b.classList.add(ok ? "is-right" : "is-wrong");
          if (!ok) opts.children[q.answer].classList.add("is-right");
          for (const other of opts.children) other.disabled = true;
          fb.className = "q-feedback " + (ok ? "ok" : "ko");
          fb.innerHTML = "";
          fb.append(h("strong", {}, ok ? "Juste. " : "Non. "), h("span", { html: q.explain }));
          update();
        });
        opts.append(b);
      });

      box.append(opts, fb);
      root.append(box);
    });

    root.append(score);
    function update() {
      score.textContent =
        answered === questions.length
          ? `Score final : ${correct} / ${questions.length}.` + (correct === questions.length ? " Parfait." : " Relis les explications des erreurs, puis refais l'exercice demain.")
          : `${correct} juste(s) sur ${answered} répondue(s), ${questions.length - answered} restante(s).`;
    }
    update();
  }

  /* Classement : choisir une zone pour chaque élément.
   * « Vérifier » ne montre que juste/faux, pour pouvoir réessayer.
   * « Montrer les réponses » donne la correction et l'explication. */
  function classify(root, { zones, items }) {
    const list = h("ol", { class: "cls-list" });
    const rows = items.map((it) => {
      const sel = h(
        "select",
        { "aria-label": "Zone de " + it.name },
        h("option", { value: "" }, "choisir…"),
        zones.map((z) => h("option", { value: z }, z))
      );
      const why = h("div", { class: "cls-why" });
      const li = h("li", { class: "cls-item" }, h("code", {}, it.name), sel, why);
      sel.addEventListener("change", () => li.classList.remove("is-right", "is-wrong"));
      list.append(li);
      return { it, sel, why, li };
    });

    const result = h("p", { class: "cls-result", "aria-live": "polite" });
    const check = h("button", { type: "button", class: "btn" }, "Vérifier");
    const reveal = h("button", { type: "button", class: "btn secondary" }, "Montrer les réponses");

    check.addEventListener("click", () => {
      let ok = 0;
      let empty = 0;
      for (const r of rows) {
        r.li.classList.remove("is-right", "is-wrong");
        if (!r.sel.value) { empty++; continue; }
        const good = r.sel.value === r.it.zone;
        if (good) ok++;
        r.li.classList.add(good ? "is-right" : "is-wrong");
      }
      result.textContent =
        `${ok} / ${rows.length} justes` +
        (empty ? `, ${empty} sans réponse.` : ".") +
        (ok === rows.length ? " Tout est juste." : " Corrige les cases rouges et revérifie avant de regarder les réponses.");
    });

    reveal.addEventListener("click", () => {
      for (const r of rows) {
        const good = r.sel.value === r.it.zone;
        r.li.classList.remove("is-right", "is-wrong");
        r.li.classList.add(good ? "is-right" : "is-wrong");
        r.why.innerHTML = (good ? "" : `<strong>${r.it.zone}</strong>. `) + (r.it.why || "");
      }
    });

    root.append(list, h("div", { class: "cls-actions" }, check, reveal, result));
  }

  /* Rappel libre : écrire sa réponse avant de voir celle du corrigé. */
  function recall(root, prompts) {
    prompts.forEach((p) => {
      const ta = h("textarea", { placeholder: "Écris ta réponse ici, sans regarder le code…", "aria-label": "Ta réponse" });
      const ans = h("div", { class: "recall-answer", hidden: true, html: "<p><strong>Corrigé.</strong></p>" + p.answer });
      const btn = h("button", { type: "button", class: "btn" }, "Comparer avec le corrigé");
      btn.addEventListener("click", () => {
        if (!ta.value.trim() && !confirmEmpty(btn)) return;
        ans.hidden = false;
        btn.disabled = true;
      });
      root.append(h("div", { class: "recall" }, h("p", { html: p.prompt }), ta, btn, ans));
    });
  }

  /* Premier clic sans réponse : on prévient au lieu d'afficher le corrigé. Deuxième clic : on l'affiche. */
  function confirmEmpty(btn) {
    if (btn.dataset.warned) return true;
    btn.dataset.warned = "1";
    btn.textContent = "Essaie d'abord, même mal. Recliquer pour voir le corrigé.";
    return false;
  }

  window.Teach = { quiz, classify, recall };
})();
