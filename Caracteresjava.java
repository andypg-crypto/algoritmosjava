<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Balsamiq - Catálogo</title>
  <link rel="stylesheet" href="style.css">
</head>
<body>
  <header>
    <h1>Balsamiq</h1>
    <nav>
      <a href="#">Inicio</a>
      <a href="#">Productos</a>
      <a href="#">Contacto</a>
      <a href="#" onclick="verCarrito()">🛒 Carrito (<span id="cantidad">0</span>)</a>
    </nav>
  </header>

  <main>
    <section class="productos">
      <div class="producto">
        <img src="https://via.placeholder.com/150" alt="Producto 1">
        <h3>Labial Rosado</h3>
        <p>$15.000</p>
        <button onclick="agregarAlCarrito('Labial Rosado', 15000)">Agregar</button>
      </div>
      <div class="producto">
        <img src="https://via.placeholder.com/150" alt="Producto 2">
        <h3>Crema Facial</h3>
        <p>$25.000</p>
        <button onclick="agregarAlCarrito('Crema Facial', 25000)">Agregar</button>
      </div>
      <div class="producto">
        <img src="https://via.placeholder.com/150" alt="Producto 3">
        <h3>Perfume Natural</h3>
        <p>$45.000</p>
        <button onclick="agregarAlCarrito('Perfume Natural', 45000)">Agregar</button>
      </div>
    </section>
  </main>

  <div id="carrito" class="carrito oculto">
    <h2>Carrito de Compras</h2>
    <ul id="lista-carrito"></ul>
    <p>Total: $<span id="total">0</span></p>
    <button onclick="finalizarCompra()">Pagar</button>
    <button onclick="cerrarCarrito()">Cerrar</button>
  </div>

  <script src="app.js"></script>
</body>
</html>