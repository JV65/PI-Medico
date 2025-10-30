package models;

import javax.persistence.*;
import play.db.jpa.*;

@Entity
public class Medico extends Model {
    public String nome;
    public int crm;

    @ManyToOne
    public Especialidade especialidade;

	public Operador first() {
		
		return null;
	}
}
