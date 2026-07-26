import { useState } from 'react'

export default function MascotaForm({ onCrear }) {
  const [nombre, setNombre] = useState('')
  const [especie, setEspecie] = useState('')
  const [raza, setRaza] = useState('')
  const [edad, setEdad] = useState('')

  function manejarEnvio(e) {
    e.preventDefault()
    if (!nombre || !especie) return

    onCrear({ nombre, especie, raza, edad: Number(edad) || 0, duenoId: 1 })

    setNombre('')
    setEspecie('')
    setRaza('')
    setEdad('')
  }

  return (
    <form className="form-mascota" onSubmit={manejarEnvio}>
      <input
        placeholder="Nombre"
        value={nombre}
        onChange={(e) => setNombre(e.target.value)}
      />
      <input
        placeholder="Especie (Perro, Gato...)"
        value={especie}
        onChange={(e) => setEspecie(e.target.value)}
      />
      <input
        placeholder="Raza"
        value={raza}
        onChange={(e) => setRaza(e.target.value)}
      />
      <input
        placeholder="Edad"
        type="number"
        value={edad}
        onChange={(e) => setEdad(e.target.value)}
      />
      <button type="submit">Agregar mascota</button>
    </form>
  )
}
