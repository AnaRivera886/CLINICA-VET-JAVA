export default function MascotaList({ mascotas, onEliminar }) {
  if (mascotas.length === 0) {
    return <p className="vacio">No hay mascotas registradas todavía.</p>
  }

  return (
    <table className="tabla-mascotas">
      <thead>
        <tr>
          <th>Nombre</th>
          <th>Especie</th>
          <th>Raza</th>
          <th>Edad</th>
          <th></th>
        </tr>
      </thead>
      <tbody>
        {mascotas.map((m) => (
          <tr key={m.id}>
            <td>{m.nombre}</td>
            <td>{m.especie}</td>
            <td>{m.raza}</td>
            <td>{m.edad} años</td>
            <td>
              <button onClick={() => onEliminar(m.id)}>Eliminar</button>
            </td>
          </tr>
        ))}
      </tbody>
    </table>
  )
}
