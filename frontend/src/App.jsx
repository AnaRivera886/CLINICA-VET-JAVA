import { useEffect, useState } from 'react'
import { obtenerMascotas, crearMascota, eliminarMascota } from './api'
import MascotaList from './components/MascotaList'
import MascotaForm from './components/MascotaForm'

export default function App() {
  const [mascotas, setMascotas] = useState([])

  async function cargarMascotas() {
    const datos = await obtenerMascotas()
    setMascotas(datos)
  }

  useEffect(() => {
    cargarMascotas()
  }, [])

  async function manejarCrear(mascota) {
    await crearMascota(mascota)
    cargarMascotas()
  }

  async function manejarEliminar(id) {
    await eliminarMascota(id)
    cargarMascotas()
  }

  return (
    <div className="contenedor">
      <h1>🐾 Clínica Veterinaria</h1>

      <MascotaForm onCrear={manejarCrear} />
      <MascotaList mascotas={mascotas} onEliminar={manejarEliminar} />
    </div>
  )
}
