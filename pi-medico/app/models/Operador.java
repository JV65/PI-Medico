package models;

import javax.persistence.*;
import play.db.jpa.*;

@Entity
public class Operador extends Model {
    public String login;
    public String senha;
    public boolean admin;
}
