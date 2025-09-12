<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>SEM6 - Interfaces y Clases Abstractas</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 24px; }
        .card { border: 1px solid #ddd; border-radius: 12px; padding: 20px; max-width: 720px; }
        .btn { display: inline-block; padding: 10px 16px; border-radius: 10px; border: 1px solid #333; text-decoration: none; }
        .btn:hover { background: #f3f3f3; }
    </style>
</head>
<body>
    <div class="card">
        <h2>Demostración SEM6</h2>
        <p>Clase abstracta (inventario) + interfaz (pagos) en e-Commerce.</p>
        <a class="btn" href="${pageContext.request.contextPath}/demo">Ejecutar demo</a>
    </div>
</body>
</html>
