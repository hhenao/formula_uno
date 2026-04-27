document.addEventListener('DOMContentLoaded', () => {
  const base = (document.body.dataset.baseUrl || '/').trim();

  const tabla = document.getElementById('tablaCalendario');
  if (!tabla) return;

  const btnEditar = document.getElementById('btnEditar');
  const btnEliminar = document.getElementById('btnEliminar');
  const selectedLabel = document.getElementById('selectedLabel');
  const formEliminar = document.getElementById('formEliminarEvento');

  let selectedId = null;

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

  function updateActions(id, label) {
    selectedId = id;
    enableAll();
    btnEditar.href = joinUrl(base, `calendario/editar/${id}`);
    selectedLabel.textContent = label || id;
  }

  function submitEliminar(id) {
    const baseAction = formEliminar.getAttribute('action'); // .../eliminar/0
    const newAction = baseAction.replace(/\/eliminar\/\d+$/, `/eliminar/${id}`);
    formEliminar.setAttribute('action', newAction);
    formEliminar.submit();
  }

  btnEliminar?.addEventListener('click', (e) => {
    e.preventDefault();
    if (!selectedId) return;
    if (!confirm('¿Eliminar este evento del calendario?')) return;
    submitEliminar(selectedId);
  });

  document.querySelectorAll('#tablaCalendario tbody tr').forEach(tr => {
    tr.addEventListener('click', () => {
      const radio = tr.querySelector('.cal-radio');
      if (radio) radio.checked = true;

      document.querySelectorAll('#tablaCalendario tbody tr')
        .forEach(x => x.classList.remove('table-active'));
      tr.classList.add('table-active');

      const id = tr.getAttribute('data-cal-id');
      const label = tr.getAttribute('data-cal-label');
      updateActions(id, label);
    });
  });

  disableAll();
});
