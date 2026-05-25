<%@page import="java.util.List"%>
<%@page import="br.com.aplcurso.model.Estado"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

    <meta http-equiv="Content-Type"
          content="text/html; charset=UTF-8">

    <title>Estados</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

</head>

<body>

<jsp:include page="menu.jsp"/>

<div class="container mt-4">

    <h1>Estados</h1>

    <p>Cadastro de Estados</p>

    <a href="estado.jsp"
       class="btn btn-success mb-3">

        Novo

    </a>

    <div class="card shadow-sm p-3">

        <table class="table table-hover">

            <thead>

                <tr>

                    <th>ID</th>
                    <th>Nome</th>
                    <th>Sigla</th>
                    <th>Excluir</th>
                    <th>Alterar</th>

                </tr>

            </thead>

            <tbody>

<%

List<Estado> lista =
(List<Estado>) request.getAttribute("listaEstados");

if(lista != null){

    for(Estado estado : lista){

%>

<tr>

    <td><%= estado.getId() %></td>

    <td><%= estado.getNomeEstado() %></td>

    <td><%= estado.getSiglaEstado() %></td>

    <td>

        <a href="EstadoExcluir?id=<%= estado.getId() %>"
           class="btn btn-danger">

            Excluir

        </a>

    </td>

    <td>

        <a href="EstadoCarregar?id=<%= estado.getId() %>"
           class="btn btn-warning">

            Alterar

        </a>

    </td>

</tr>

<%
    }
}
%>

            </tbody>

        </table>

    </div>

</div>

</body>
</html>