package br.com.aplcursso.controller.estado;

import br.com.aplcurso.dao.EstadoDAO;
import br.com.aplcurso.model.Estado;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EstadoNovo")
public class EstadoNovo extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {
            request.setCharacterEncoding("UTF-8");
            response.setCharacterEncoding("UTF-8");

            String nomeEstado =
                    request.getParameter("nomeEstado");

            String siglaEstado =
                    request.getParameter("siglaEstado");

            Estado estado = new Estado();

            estado.setNomeEstado(nomeEstado);
            estado.setSiglaEstado(siglaEstado);

            EstadoDAO dao = new EstadoDAO();

            dao.salvar(estado);

            response.sendRedirect("EstadoListar");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(e.getMessage());
        }
    }
}