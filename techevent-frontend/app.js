/* =============================================
   TechEvent - Frontend JavaScript
   API Base URL
   ============================================= */

const API_BASE = 'http://localhost:8080/api';


const formEvento         = document.getElementById('formEvento');
const ponenteSelect      = document.getElementById('ponenteSelect');
const tbodyEventos       = document.getElementById('tbodyEventos');
const btnCargarEventos   = document.getElementById('btnCargarEventos');
const btnRefreshPonentes = document.getElementById('btnRefreshPonentes');
const mensajeForm        = document.getElementById('mensajeForm');
const mensajeEventos     = document.getElementById('mensajeEventos');
const loadingEventos     = document.getElementById('loadingEventos');

// Modal
const modalEliminar       = document.getElementById('modalEliminar');
const modalMensaje        = document.getElementById('modalMensaje');
const btnConfirmarEliminar = document.getElementById('btnConfirmarEliminar');
const btnCancelarEliminar  = document.getElementById('btnCancelarEliminar');

let eventoAEliminar = null; // id del evento pendiente de eliminar

// =============================================
// UTILIDADES
// =============================================

function mostrarMensaje(elemento, tipo, texto) {
    elemento.className = `mensaje ${tipo}`;
    elemento.textContent = texto;
    setTimeout(() => {
        elemento.className = 'mensaje';
        elemento.textContent = '';
    }, 4000);
}

function getBadgeClass(tipo) {
    switch (tipo?.toLowerCase()) {
        case 'conferencia': return 'badge badge-conferencia';
        case 'hackathon':   return 'badge badge-hackathon';
        case 'taller':      return 'badge badge-taller';
        default:            return 'badge badge-default';
    }
}

// =============================================
// PONENTES — cargar select
// =============================================

async function cargarPonentes() {
    try {
        const response = await fetch(`${API_BASE}/ponentes`);
        if (!response.ok) throw new Error('Error al cargar ponentes');
        const ponentes = await response.json();

        // Limpiar y rellenar el select
        ponenteSelect.innerHTML = '<option value="">-- Seleccionar ponente --</option>';
        ponentes.forEach(p => {
            const option = document.createElement('option');
            option.value = p.id;
            option.textContent = `${p.nombre} (${p.especialidad})`;
            ponenteSelect.appendChild(option);
        });
    } catch (error) {
        mostrarMensaje(mensajeForm, 'error', 'No se pudieron cargar los ponentes. Verifica que el backend esté activo.');
    }
}

// =============================================
// EVENTOS — Listar todos
// =============================================

async function cargarEventos() {
    loadingEventos.classList.remove('hidden');
    tbodyEventos.innerHTML = '';
    mensajeEventos.className = 'mensaje';

    try {
        const response = await fetch(`${API_BASE}/eventos`);
        if (!response.ok) throw new Error('Error al cargar eventos');
        const eventos = await response.json();

        loadingEventos.classList.add('hidden');

        if (eventos.length === 0) {
            tbodyEventos.innerHTML = `
                <tr>
                    <td colspan="7" class="empty-state">No hay eventos registrados aún.</td>
                </tr>`;
            return;
        }

        eventos.forEach(evento => {
            const ponenteNombre = evento.ponente ? evento.ponente.nombre : 'Sin asignar';
            const tr = document.createElement('tr');
            tr.innerHTML = `
                <td>${evento.id}</td>
                <td><strong>${evento.nombre}</strong></td>
                <td><span class="${getBadgeClass(evento.tipo)}">${evento.tipo}</span></td>
                <td>${evento.fecha}</td>
                <td>${evento.capacidad} personas</td>
                <td>👤 ${ponenteNombre}</td>
                <td>
                    <button class="btn btn-danger btn-sm" onclick="abrirModalEliminar(${evento.id}, '${evento.nombre.replace(/'/g, "\\'")}')">
                        🗑️ Eliminar
                    </button>
                </td>`;
            tbodyEventos.appendChild(tr);
        });

    } catch (error) {
        loadingEventos.classList.add('hidden');
        mostrarMensaje(mensajeEventos, 'error', 'No se pudieron cargar los eventos. Verifica que el backend esté activo.');
    }
}

// =============================================
// EVENTOS — Registrar nuevo
// =============================================

formEvento.addEventListener('submit', async (e) => {
    e.preventDefault();

    const nombre    = document.getElementById('nombreEvento').value.trim();
    const tipo      = document.getElementById('tipoEvento').value;
    const fecha     = document.getElementById('fechaEvento').value.trim();
    const capacidad = parseInt(document.getElementById('capacidadEvento').value);
    const ponenteId = parseInt(ponenteSelect.value);

    if (!nombre || !tipo || !fecha || !capacidad || !ponenteId) {
        mostrarMensaje(mensajeForm, 'error', 'Por favor, completa todos los campos obligatorios.');
        return;
    }

    const nuevoEvento = {
        nombre,
        tipo,
        fecha,
        capacidad,
        ponente: { id: ponenteId }
    };

    try {
        const response = await fetch(`${API_BASE}/eventos`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(nuevoEvento)
        });

        if (!response.ok) {
            const errData = await response.json();
            const errMsg = Object.values(errData).join(', ');
            throw new Error(errMsg || 'Error al registrar el evento');
        }

        const eventoCreado = await response.json();
        mostrarMensaje(mensajeForm, 'success', `✅ Evento "${eventoCreado.nombre}" registrado exitosamente.`);
        formEvento.reset();

        // Recargar tabla si ya estaba cargada
        if (tbodyEventos.querySelector('tr td:not(.empty-state)')) {
            cargarEventos();
        }

    } catch (error) {
        mostrarMensaje(mensajeForm, 'error', `❌ Error: ${error.message}`);
    }
});

// =============================================
// EVENTOS — Eliminar (con modal de confirmación)
// =============================================

function abrirModalEliminar(id, nombre) {
    eventoAEliminar = id;
    modalMensaje.textContent = `¿Estás seguro de que deseas eliminar el evento "${nombre}"? Esta acción no se puede deshacer.`;
    modalEliminar.classList.remove('hidden');
}

btnCancelarEliminar.addEventListener('click', () => {
    eventoAEliminar = null;
    modalEliminar.classList.add('hidden');
});

btnConfirmarEliminar.addEventListener('click', async () => {
    if (!eventoAEliminar) return;

    try {
        const response = await fetch(`${API_BASE}/eventos/${eventoAEliminar}`, {
            method: 'DELETE'
        });

        if (!response.ok) throw new Error('Error al eliminar el evento');

        modalEliminar.classList.add('hidden');
        eventoAEliminar = null;
        mostrarMensaje(mensajeEventos, 'success', '✅ Evento eliminado correctamente.');
        cargarEventos();

    } catch (error) {
        modalEliminar.classList.add('hidden');
        mostrarMensaje(mensajeEventos, 'error', `❌ Error al eliminar: ${error.message}`);
    }
});

// Cerrar modal al hacer clic fuera
modalEliminar.addEventListener('click', (e) => {
    if (e.target === modalEliminar) {
        eventoAEliminar = null;
        modalEliminar.classList.add('hidden');
    }
});

// =============================================
// INICIALIZACIÓN
// =============================================

btnCargarEventos.addEventListener('click', cargarEventos);
btnRefreshPonentes.addEventListener('click', () => {
    cargarPonentes();
    mostrarMensaje(mensajeForm, 'success', 'Lista de ponentes actualizada.');
});

// Al cargar la página: traer ponentes automáticamente
document.addEventListener('DOMContentLoaded', () => {
    cargarPonentes();
    cargarEventos();
});
