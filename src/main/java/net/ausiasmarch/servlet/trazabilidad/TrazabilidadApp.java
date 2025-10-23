package net.ausiasmarch.servlet.trazabilidad;

import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/trazaapp")
public class TrazabilidadApp {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        ServletContext oApplication = request.getServletContext();

        Integer numero = 1;

        if (oApplication.getAttribute("num") == null) {
            numero = 1;
        } else {
            numero = (Integer) oApplication.getAttribute("num");
            numero++;
        }
        oApplication.setAttribute("num", numero);
        //mostrar el numero en una página html
        response.setContentType("text/html");
        response.getWriter().println("<html><body><h1>Contexto de la aplicación: </h1></body></html>");
    }
}
