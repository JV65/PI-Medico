package controllers;

import play.mvc.*;
import java.util.*;
import models.*;



@With(Seguranca.class) // Interceptador (criado depois)
public class Medicos extends Controller {

    public static void listar() {
        List<Medico> medicos = Medico.findAll();
        render(medicos);
    }

    public static void form() {
        List<Especialidade> especialidades = Especialidade.findAll();
        render(especialidades);
    }

    public static void salvar(Medico medico) {
        if(medico.nome == null || medico.nome.trim().isEmpty()) {
            flash.error("O nome do médico é obrigatório!");
            form();
        }

        if(medico.crm <= 0) {
            flash.error("O CRM deve ser maior que zero!");
            form();
        }

        Medico existente = Medico.find("byCrm", medico.crm).first();
        if(existente != null) {
            flash.error("Já existe um médico com esse CRM!");
            form();
        }

        medico.save();
        flash.success("Médico cadastrado com sucesso!");
        listar();
    }

    public static void editar(Long id) {
        Medico medico = Medico.findById(id);
        List<Especialidade> especialidades = Especialidade.findAll();
        render(medico, especialidades);
    }

    public static void atualizar(Long id, Medico medico) {
        Medico medicoExistente = Medico.findById(id);
        medicoExistente.nome = medico.nome;
        medicoExistente.crm = medico.crm;
        medicoExistente.especialidade = medico.especialidade;
        medicoExistente.save();
        flash.success("Médico atualizado!");
        listar();
    }

    public static void remover(Long id) {
        Boolean admin = Boolean.valueOf(session.get("admin"));
        if(!admin) {
            flash.error("Somente administradores podem remover médicos!");
            listar();
        }
        Medico medico = Medico.findById(id);
        medico.delete();
        flash.success("Médico removido com sucesso!");
        listar();
    }

	
}
