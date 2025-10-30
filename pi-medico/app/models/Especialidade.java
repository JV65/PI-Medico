package models;

import javax.persistence.*;
import play.db.jpa.*;
import java.util.*;

@Entity
public class Especialidade extends Model {
    public String nome;

    @OneToMany(mappedBy = "especialidade")
    public List<Medico> medicos;
}
