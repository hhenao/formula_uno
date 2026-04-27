document.addEventListener('DOMContentLoaded', () => {
  const base = (document.body.dataset.baseUrl || '/').trim();

  const tabla = document.getElementById('tablaPilotos');
  if (!tabla) return;

  const equipoId = tabla.dataset.equipoId;

  const btnEditar = document.getElementById('btnEditar');
  const btnEliminar = document.getElementById('btnEliminar');
  const selectedLabel = document.getElementById('selectedLabel');
  const formQuitar = document.getElementById('formQuitarPiloto');

  let selectedPilotoId = null;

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

  function updateActions(pilotoId, label) {
    selectedPilotoId = pilotoId;
    enableAll();
    btnEditar.href = joinUrl(base, `equipos/${equipoId}/pilotos/editar/${pilotoId}`);
    selectedLabel.textContent = label || pilotoId;
  }

    function submitQuitar(pilotoId) {
      const baseAction = formQuitar.getAttribute('action');
      const newAction = baseAction.replace(/\/quitar\/\d+$/, `/quitar/${pilotoId}`);
      formQuitar.setAttribute('action', newAction);
      formQuitar.submit();
    }

    btnEliminar?.addEventListener('click', (e) => {
      e.preventDefault();
      if (!selectedPilotoId) return;
      if (!confirm('¿Quitar este piloto del equipo?')) return;
      submitQuitar(selectedPilotoId);
    });

  document.querySelectorAll('#tablaPilotos tbody tr').forEach(tr => {
    tr.addEventListener('click', () => {
      const radio = tr.querySelector('.piloto-radio');
      if (radio) radio.checked = true;

      document.querySelectorAll('#tablaPilotos tbody tr')
        .forEach(x => x.classList.remove('table-active'));
      tr.classList.add('table-active');

      const pilotoId = tr.getAttribute('data-piloto-id');
      const label = tr.getAttribute('data-piloto-label');
      updateActions(pilotoId, label);
    });
  });

  disableAll();
});
