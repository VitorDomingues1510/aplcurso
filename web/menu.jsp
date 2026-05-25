<!-- menu.jsp -->

<style>
.menu-container {
    text-align: center;
    margin-top: 20px;
}

.menu-title {
    font-family: cursive;
}

.menu-links a {
    margin: 0 10px;
    text-decoration: none;
    font-weight: bold;
    color: #333;
    transition: 0.3s;
}

.menu-links a:hover {
    color: #007BFF;
}
</style>

<h1 class="menu-title">Módulo Cadastros</h1>
<hr>

<div class="menu-container">
    <h2 class="menu-title">Menu Principal</h2>

    <div class="menu-links">

        <a href="${pageContext.request.contextPath}/#">
            Home
        </a>

        |

        <a href="${pageContext.request.contextPath}/UsuarioListar">
            Usuário
        </a>

        |

        <a href="${pageContext.request.contextPath}/EstadoListar">
            Estado
        </a>

    </div>
</div>

<hr>