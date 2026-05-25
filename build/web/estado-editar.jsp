<%@page import="br.com.aplcurso.model.Estado"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

    <meta http-equiv="Content-Type"
          content="text/html; charset=UTF-8">

    <title>Editar Estado</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

</head>

<body>

<jsp:include page="menu.jsp"/>

<%

Estado estado =
        (Estado) request.getAttribute("estado");

%>

<div class="container mt-4">

    <h1>Estados</h1>

    <p>Editar Estado</p>

    <div class="card shadow-sm p-4">

        <form action="EstadoAtualizar" method="post">

            <input type="hidden"
                   name="id"
                   value="<%= estado.getId() %>">

            <div class="form-group">

                <label>Nome Estado</label>

                <input type="text"
                       name="nomeEstado"
                       class="form-control"
                       value="<%= estado.getNomeEstado() %>"
                       required>

            </div>

            <div class="form-group">

                <label>Sigla Estado</label>

                <input type="text"
                       name="siglaEstado"
                       class="form-control"
                       maxlength="2"
                       value="<%= estado.getSiglaEstado() %>"
                       required>

            </div>

            <button type="submit"
                    class="btn btn-warning">

                Atualizar

            </button>

            <a href="EstadoListar"
               class="btn btn-primary">

                Voltar

            </a>

        </form>

    </div>

</div>

</body>
</html>