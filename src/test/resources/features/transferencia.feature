# language: es

Característica: Transferencia bancaria

  Como cliente del banco
  Quiero realizar una transferencia
  Para enviar dinero a otro usuario

  @transferencia
  Escenario: Transferencia rechazada por saldo insuficiente
    Dado que Jaime está en la pantalla de transferencia
    Cuando realiza una transferencia de "10000.00" al destinatario "Luis"
    Entonces debería ver el mensaje de error de monto "Saldo insuficiente"