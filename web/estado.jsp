<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

    <meta http-equiv="Content-Type"
          content="text/html; charset=UTF-8">

    <title>Cadastro Estado</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

</head>

<body>

<jsp:include page="menu.jsp"/>

<div class="container mt-4">

    <h1>Estados</h1>

    <p>Cadastro de Estados</p>

    <div class="card shadow-sm p-4">

        <form action="EstadoNovo" method="post">

            <div class="form-group">

                <label>Nome Estado</label>

                <input type="text"
                       name="nomeEstado"
                       class="form-control"
                       required>

            </div>

            <div class="form-group">

                <label>Sigla Estado</label>

                <input type="text"
                       name="siglaEstado"
                       id="siglaEstado"
                       maxlength="2"
                       class="form-control"
                       required>

            </div>

            <button type="submit"
                    class="btn btn-success">

                Salvar

            </button>

            <a href="EstadoListar"
               class="btn btn-primary">

                Ver Estados

            </a>

        </form>

    </div>

</div>

</body>
</html>