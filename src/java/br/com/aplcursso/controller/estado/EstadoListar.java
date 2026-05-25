package br.com.aplcursso.controller.estado;

import br.com.aplcurso.dao.EstadoDAO;
import br.com.aplcurso.model.Estado;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "EstadoListar", urlPatterns = {"/EstadoListar"})
public class EstadoListar extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        EstadoDAO estadoDAO = new EstadoDAO();

        List<Estado> lista = estadoDAO.listar();

        request.setAttribute("listaEstados", lista);

        request.getRequestDispatcher("estado-listar.jsp")
                .forward(request, response);
    }
}