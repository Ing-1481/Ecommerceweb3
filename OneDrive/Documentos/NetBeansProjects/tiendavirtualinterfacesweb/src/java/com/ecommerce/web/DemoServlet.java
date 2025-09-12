
package com.ecommerce.web;
import com.ecommerce.GestorInventario;
import com.ecommerce.InventarioDigital;
import com.ecommerce.InventarioFisico;
import com.ecommerce.PagoPayPal;
import com.ecommerce.PagoTarjeta;
import com.ecommerce.ProcesoPago;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "DemoServlet", urlPatterns = {"/demo"})
public class DemoServlet extends HttpServlet {

    /**
     *
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        StringBuilder sb = new StringBuilder();

        // Inventario Físico
        GestorInventario fisico = new InventarioFisico();
        fisico.anadirProducto("Laptop", 10);
        sb.append("Producto físico añadido: Laptop | Cantidad: 10\n");
        fisico.actualizarStock("Laptop", 15);
        sb.append("Stock físico actualizado: Laptop → 15\n");
        fisico.eliminarProducto("Laptop");
        sb.append("Producto físico eliminado: Laptop\n");

        sb.append("------------------------------\n");

        // Inventario Digital
        GestorInventario digital = new InventarioDigital();
        digital.anadirProducto("Licencia Windows", 50);
        sb.append("Producto digital añadido: Licencia Windows | Licencias: 50\n");
        digital.actualizarStock("Licencia Windows", 45);
        sb.append("Stock digital actualizado: Licencia Windows → 45\n");
        digital.eliminarProducto("Licencia Windows");
        sb.append("Producto digital eliminado: Licencia Windows\n");

        sb.append("------------------------------\n");

        // Pago con Tarjeta
        ProcesoPago pagoTarjeta = new PagoTarjeta();
        pagoTarjeta.iniciarPago(150.75);
        sb.append("Iniciando pago con tarjeta. Monto: $150.75\n");
        if (pagoTarjeta.verificarPago()) {
            pagoTarjeta.confirmarPago();
            sb.append("Pago con tarjeta confirmado.\n");
        }

        sb.append("------------------------------\n");

        // Pago con PayPal
        ProcesoPago pagoPayPal = new PagoPayPal();
        pagoPayPal.iniciarPago(89.99);
        sb.append("Iniciando pago con PayPal. Monto: $89.99\n");
        if (pagoPayPal.verificarPago()) {
            pagoPayPal.confirmarPago();
            sb.append("Pago con PayPal confirmado.\n");
        }

        // Enviar resultado a JSP
        request.setAttribute("salida", sb.toString());
        request.getRequestDispatcher("/resultado.jsp").forward(request, response);
    }
}

