package com.s4m.poo.basics;
import com.s4m.poo.db.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Notation {
	private  int coef;
	private float note;
public Notation(int coef, float note) {
		this.coef = coef;
		this.note = note;
	}

public int getCoef() {
	return coef;
}
public void setCoef(int coef) {
	this.coef = coef;
}
public float getNote() {
	return note;
}
public void setNote(float note) {
	this.note = note;
}

@Override
public String toString() {
	return "Notation [coef=" + coef + ", note=" + note + "]";
}
public void saveToDB(int etudiantId) {
    try {
        Connection con = Database.getConnection();

        if (con == null) {
            System.out.println("Erreur : Connexion MySQL indisponible !");
            return;
            	
         }
String sql = "INSERT INTO notations (etudiant_id, coefficient, note) VALUES (?, ?, ?)";
PreparedStatement ps = con.prepareStatement(sql);
ps.setInt(1, etudiantId);
ps.setInt(2, coef);
ps.setFloat(3, note);
ps.executeUpdate();

} catch (SQLException e) {
System.out.println("Erreur lors de l'insertion de la notation !");
e.printStackTrace();
}
}
}

