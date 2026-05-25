package br.com.aplcursso.controller.estado;

import br.com.aplcurso.dao.EstadoDAO;
import br.com.aplcurso.model.Estado;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "EstadoCarregar", urlPatterns = {"/EstadoCarregar"})
public class EstadoCarregar extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        EstadoDAO estadoDAO = new EstadoDAO();

        Estado estado = estadoDAO.buscar(id);

        request.setAttribute("estado", estado);

        request.getRequestDispatcher("estado-editar.jsp").forward(request, response);
    }
}