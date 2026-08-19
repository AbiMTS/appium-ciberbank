# language: es

Característica: Consulta de movimientos

  Escenario: Cargar progresivamente los movimientos
    Dado que Jaime está en la pantalla de movimientos
    Cuando desplaza la lista de movimientos
    Entonces debería visualizar el contador de movimientos

    Escenario: Cerrar sesión
        Dado que Jaime está en la pantalla de movimientos
        Cuando presiona el botón atrás
        Entonces debería regresar a la pantalla de login