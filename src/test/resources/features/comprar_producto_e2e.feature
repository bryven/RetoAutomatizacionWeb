#language: es

Característica: como analista de pruebas debo comoprobar que el proceso de compra de la pagina saucedemo este funcionando

  @flujo_compra
  Escenario: compra de un producto
    Dado el usuario inicia sesion en la pagina
    Cuando compra un producto
    Entonces se muestra el mensaje de confirmacion de la orden