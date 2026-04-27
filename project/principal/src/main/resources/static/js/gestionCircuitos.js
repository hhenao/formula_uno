document.addEventListener('DOMContentLoaded', () => {
  const base = (document.body.dataset.baseUrl || '/').trim();

  const tabla = document.getElementById('tablaCircuitos');
  if (!tabla) return;

  const btnEditar = document.getElementById('btnEditar');
  const btnEliminar = document.getElementById('btnEliminar');
  const selectedLabel = document.getElementById('selectedLabel');
  const formEliminar = document.getElementById('formEliminarCircuito');

  let selectedCircuitoId = null;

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

  function updateActions(circuitoId, label) {
    selectedCircuitoId = circuitoId;
    enableAll();

    btnEditar.href = joinUrl(base, `circuito/editar/${circuitoId}`);
    selectedLabel.textContent = label || circuitoId;
  }

  function submitEliminar(circuitoId) {
    const baseAction = formEliminar.getAttribute('action');
    const newAction = baseAction.replace(/\/eliminar\/\d+$/, `/eliminar/${circuitoId}`);
    formEliminar.setAttribute('action', newAction);
    formEliminar.submit();
  }

  btnEliminar?.addEventListener('click', (e) => {
    e.preventDefault();
    if (!selectedCircuitoId) return;
    if (!confirm('¿Eliminar este circuito?')) return;
    submitEliminar(selectedCircuitoId);
  });

  document.querySelectorAll('#tablaCircuitos tbody tr').forEach(tr => {
    tr.addEventListener('click', () => {
      const radio = tr.querySelector('.circuito-radio');
      if (radio) radio.checked = true;

      document.querySelectorAll('#tablaCircuitos tbody tr')
        .forEach(x => x.classList.remove('table-active'));
      tr.classList.add('table-active');

      const circuitoId = tr.getAttribute('data-circuito-id');
      const label = tr.getAttribute('data-circuito-label');
      updateActions(circuitoId, label);
    });
  });

  disableAll();
});
