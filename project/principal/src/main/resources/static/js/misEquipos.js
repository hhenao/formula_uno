document.addEventListener('DOMContentLoaded', () => {
  const base = (document.body.dataset.baseUrl || '/').trim(); // p.ej. "/" o "/miapp/"

  const btnEditar = document.getElementById('btnEditar');
  const btnGestionarMiembros = document.getElementById('btnGestionarMiembros');
  const btnGestionarPilotos = document.getElementById('btnGestionarPilotos');
  const btnGestionarCoches = document.getElementById('btnGestionarCoches');
  const btnEliminar = document.getElementById('btnEliminar');
  const selectedLabel = document.getElementById('selectedLabel');

  let selectedId = null;

  function joinUrl(baseUrl, path) {
    // Evita "//" al concatenar
    const b = baseUrl.endsWith('/') ? baseUrl : baseUrl + '/';
    const p = path.startsWith('/') ? path.substring(1) : path;
    return b + p;
  }

  function setDisabled(el, disabled) {
    if (!el) return;

    if (disabled) {
      el.classList.add('disabled');
      el.setAttribute('aria-disabled', 'true');
      el.setAttribute('tabindex', '-1');
      el.href = '#';
    } else {
      el.classList.remove('disabled');
      el.setAttribute('aria-disabled', 'false');
      el.removeAttribute('tabindex');
    }
  }

  function disableAll() {
    [btnEditar, btnGestionarMiembros, btnGestionarPilotos, btnGestionarCoches, btnEliminar]
      .forEach(b => setDisabled(b, true));
  }

  function enableAll() {
    [btnEditar, btnGestionarMiembros, btnGestionarPilotos, btnGestionarCoches, btnEliminar]
      .forEach(b => setDisabled(b, false));
  }

  function updateActions(id, nombre) {
    selectedId = id;
    enableAll();

    // 🔁 Ajusta rutas si las tuyas difieren
    btnEditar.href = joinUrl(base, `equipos/editar/${id}`);
    btnGestionarMiembros.href = joinUrl(base, `equipos/${id}/gestion`);
    btnGestionarPilotos.href = joinUrl(base, `equipos/${id}/pilotos`);
    btnGestionarCoches.href = joinUrl(base, `equipos/${id}/coches`);
    btnEliminar.href = joinUrl(base, `equipos/eliminar/${id}`);

    selectedLabel.textContent = `${id} — ${nombre || ''}`.trim();
  }

  // Confirmación de eliminar
  if (btnEliminar) {
    btnEliminar.addEventListener('click', (e) => {
      if (!selectedId) {
        e.preventDefault();
        return;
      }
      if (!confirm('¿Eliminar este equipo?')) {
        e.preventDefault();
      }
    });
  }

  // Selección por click en fila (y resaltar)
  document.querySelectorAll('#tablaEquipos tbody tr').forEach(tr => {
    tr.addEventListener('click', (ev) => {
      const radio = tr.querySelector('.equipo-radio');
      if (radio) radio.checked = true;

      document.querySelectorAll('#tablaEquipos tbody tr')
        .forEach(x => x.classList.remove('table-active'));
      tr.classList.add('table-active');

      const id = tr.getAttribute('data-equipo-id');
      const nombre = tr.getAttribute('data-equipo-nombre');
      updateActions(id, nombre);
    });
  });

  // Estado inicial
  disableAll();
});
