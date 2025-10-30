package controllers;

import play.mvc.*;
import models.Operador;

public class Operadores extends Controller {

    // Mostra a tela de login
    public static void login() {
        render();
    }

    public static void logar(String login, String senha) {
        Operador op = (Operador) Operador.find("byLoginAndSenha", login, senha).first();

        if (op != null) {
            // Salva o login e o status de admin na sessão
            session.put("usuarioLogado", op.login);
            session.put("admin", op.admin);

            flash.success("Bem-vindo, " + op.login + "!");
            Medicos.listar(); // vai pra listagem de médicos
        } else {
            flash.error("Usuário ou senha incorretos!");
            login();
        }
    }


    // Faz o logout e limpa a sessão
    public static void logout() {
        session.clear();
        flash.success("Logout realizado com sucesso!");
        login();
    }
}
