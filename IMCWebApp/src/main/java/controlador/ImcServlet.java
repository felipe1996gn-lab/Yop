package controlador;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import modelo.Imc;

public class ImcServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        double peso = Double.parseDouble(request.getParameter("peso"));
        double altura = Double.parseDouble(request.getParameter("altura"));

        Imc imcObj = new Imc(peso, altura);
        double imc = imcObj.calcularImc();
        String clasificacion = imcObj.clasificarImc(imc);

        request.setAttribute("imc", String.format("%.2f", imc));
        request.setAttribute("clasificacion", clasificacion);

        RequestDispatcher rd = request.getRequestDispatcher("Resultado.jsp");
        rd.forward(request, response);
    }
}