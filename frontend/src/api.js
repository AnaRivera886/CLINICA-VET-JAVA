const URL_BASE = 'http://localhost:8080/api/mascotas'

export async function obtenerMascotas() {
  const res = await fetch(URL_BASE)
  return res.json()
}

export async function crearMascota(mascota) {
  const res = await fetch(URL_BASE, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(mascota)
  })
  return res.json()
}

export async function eliminarMascota(id) {
  const res = await fetch(`${URL_BASE}/${id}`, { method: 'DELETE' })
  return res.json()
}
