package br.com.aplcursso.controller.estado;

import br.com.aplcurso.dao.EstadoDAO;
import br.com.aplcurso.model.Estado;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "EstadoAtualizar", urlPatterns = {"/EstadoAtualizar"})
public class EstadoAtualizar extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        String nomeEstado = request.getParameter("nomeEstado");
        String siglaEstado = request.getParameter("siglaEstado");

        Estado estado = new Estado();

        estado.setId(id);
        estado.setNomeEstado(nomeEstado);
        estado.setSiglaEstado(siglaEstado);

        EstadoDAO estadoDAO = new EstadoDAO();

        estadoDAO.atualizar(estado);

        response.sendRedirect("EstadoListar");
    }
}