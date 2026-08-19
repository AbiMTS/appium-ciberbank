# language: es

Característica: Perfil y cierre de sesión

  Escenario: Cerrar sesión correctamente
    Cuando abre el menú de usuario
    Y selecciona cerrar sesión
    Entonces debería regresar a la pantalla de login

  Escenario: Regresar mediante el botón atrás
    Cuando presiona el botón atrás