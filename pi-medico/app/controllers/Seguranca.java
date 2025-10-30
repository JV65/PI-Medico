package controllers;

import play.mvc.*;

public class Seguranca extends Controller {

    @Before
    static void verificarLogin() {
        // Ignora a verificação se estiver acessando a página de login
        if (request.controller.equals("Operadores")) {
            return;
        }

        // Se não houver sessão, redireciona para login
        if (session.get("usuarioLogado") == null) {
            flash.error("Você precisa estar logado!");
            Operadores.login();
        }
    }
}

