<!-- footer.jsp -->

<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

<style>
.footer {
    position: fixed;
    bottom: 0;
    width: 100%;
    background-color: #f1f1f1;
    text-align: center;
    padding: 15px 0;
    box-shadow: 0 -2px 5px rgba(0,0,0,0.1);
}

.contatos {
    margin-bottom: 8px;
}

.contatos p {
    font-family: fantasy;
    margin-bottom: 5px;
}

.contatos a {
    margin: 0 15px;
    text-decoration: none;
    color: #333;
    font-weight: bold;
    font-size: 16px;
    transition: 0.3s;
}

.contatos i {
    margin-right: 6px;
}

.whatsapp:hover {
    color: #25D366;
    transform: scale(1.1);
}

.instagram:hover {
    color: #E1306C;
    transform: scale(1.1);
}

.by {
    font-size: 14px;
    color: #666;
}
</style>

<hr> 
<p><b>Desenvolvendo Aplicações com Java Web</b></p> 
<hr>

<div class="footer">
    <div class="contatos">
        <p>Contatos</p>

        <a href="https://wa.me/17996589504" target="_blank" class="whatsapp">
            <i class="fab fa-whatsapp"></i> WhatsApp
        </a>

        <a href="https://instagram.com/vitordomingues1510" target="_blank" class="instagram">
            <i class="fab fa-instagram"></i> Instagram
        </a>
    </div>

    <div class="by">
        By Vitor
    </div>
</div>