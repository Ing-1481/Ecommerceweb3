<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Resultado de la Demo</title>
    <style>
        body { font-family: Consolas, monospace; margin: 24px; }
        pre { background: #111; color: #0f0; padding: 16px; border-radius: 12px; overflow: auto; }
        a { text-decoration: none; }
    </style>
</head>
<body>
    <h2>Resultado de la Demo</h2>
    <pre>${salida}</pre>
    <p><a href="${pageContext.request.contextPath}/index.jsp">← Volver</a></p>
</body>
</html>

