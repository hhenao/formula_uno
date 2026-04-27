document.addEventListener('DOMContentLoaded', () => {
  const base = (document.body.dataset.baseUrl || '/').trim();

  const tabla = document.getElementById('tablaCoches');
  if (!tabla) return;

  const equipoId = tabla.dataset.equipoId;

  const btnEditar = document.getElementById('btnEditar');
  const btnEliminar = document.getElementById('btnEliminar');
  const selectedLabel = document.getElementById('selectedLabel');
  const formEliminar = document.getElementById('formEliminarCoche');

  let selectedAutoId = null;

  function joinUrl(baseUrl, path) {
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
    [btnEditar, btnEliminar].forEach(b => setDisabled(b, true));
  }

  function enableAll() {
    [btnEditar, btnEliminar].forEach(b => setDisabled(b, false));
  }

  function updateActions(autoId, label) {
    selectedAutoId = autoId;
    enableAll();

    // 🔁 Ajusta rutas si tus endpoints son otros
    btnEditar.href = joinUrl(base, `equipos/${equipoId}/coches/editar/${autoId}`);
    btnEliminar.href = joinUrl(base, `equipos/${equipoId}/coches/eliminar/${autoId}`);

    selectedLabel.textContent = label || autoId;
  }

    function submitEliminar(cocheId) {
      const baseAction = formEliminar.getAttribute('action');
      const newAction = baseAction.replace(/\/eliminar\/\d+$/, `/eliminar/${cocheId}`);
      formEliminar.setAttribute('action', newAction);
      formEliminar.submit();
    }

  // Confirmación eliminar
  btnEliminar?.addEventListener('click', (e) => {
    e.preventDefault();
    if (!selectedAutoId)  return; 
    if (!confirm('¿Eliminar este coche del equipo?')) return;
    submitEliminar(selectedAutoId);
  });

  // Selección por click en fila
  document.querySelectorAll('#tablaCoches tbody tr').forEach(tr => {
    tr.addEventListener('click', () => {
      const radio = tr.querySelector('.coche-radio');
      if (radio) radio.checked = true;

      document.querySelectorAll('#tablaCoches tbody tr')
        .forEach(x => x.classList.remove('table-active'));
      tr.classList.add('table-active');

      const autoId = tr.getAttribute('data-auto-id');
      const label = tr.getAttribute('data-auto-label');
      updateActions(autoId, label);
    });
  });

  disableAll();
});
