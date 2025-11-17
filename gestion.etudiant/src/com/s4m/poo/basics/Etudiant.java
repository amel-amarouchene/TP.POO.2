package com.s4m.poo.basics;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import com.s4m.poo.db.Database;

public class Etudiant {
	private int id;
	private String nom;
	private String avis;
	private float moyenne;
	private ArrayList<Notation> notations;
	
public Etudiant(String nom, String avis, float moyenne, ArrayList<Notation> notations) {
		super();
		this.setNom(nom);
		this.setAvis(avis);
		this.setMoyenne(0);
		this.setNotations(notations);
	}
public int getId() {
	return id;
}
public String getNom() {
	return nom;
}
public void setNom(String nom) {
	this.nom = nom;
}
public String getAvis() {
	return avis;
}
public void setAvis(String avis) {
	this.avis = avis;
}
public float getMoyenne() {
	return moyenne;
}
public void setMoyenne(float moyenne) {
	this.moyenne = moyenne;
}
public ArrayList<Notation> getNotations() {
	return notations;
}
public void setNotations(ArrayList<Notation> notations) {
	this.notations = notations;
}

public void calculeerMoyenne() {
	var sumCoef=0;
	var sumCoefxNote=0;
	for (Notation n : notations) {
		sumCoef += n.getCoef();
		sumCoefxNote += n.getCoef() * n.getNote();
	}
	if (sumCoef != 0) {
		this.moyenne = sumCoefxNote/sumCoef;
	}else {
		this.moyenne=0;
	}

}
public void donnerAvis() {
	if( moyenne >= 10) {
		this.avis="Admis";
	}else {
		this.avis="Ajourne";
	}
	}
public void afficher() {
System.out.println("Nom : " + nom);
System.out.println("Moyenne : " + moyenne);
System.out.println("Avis : " + avis);
System.out.println("Notes :");
for (Notation n : notations) {
     System.out.println("  " + n);
}
}
public void saveToDB() {
    try {
        Connection con = Database.getConnection();

        if (con == null) {
            System.out.println("Impossible de se connecter !");
            return;
        }

        String sql = "INSERT INTO etudiants (nom, moyenne, avis) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, nom);
        ps.setFloat(2, moyenne);
        ps.setString(3, avis);

        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            this.id = rs.getInt(1);
        }

    } catch (Exception e) {
        System.out.println("Erreur en enregistrant l'étudiant !");
        e.printStackTrace();
    }
}

public void updateDB() {
    try {
        Connection con = Database.getConnection();

        if (con == null) {
            System.out.println("Connexion MySQL perdue !");
            return;
        }

        String sql = "UPDATE etudiants SET moyenne=?, avis=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setFloat(1, moyenne);
        ps.setString(2, avis);
        ps.setInt(3, id);

        ps.executeUpdate();

    } catch (Exception e) {
        System.out.println("Erreur en mettant à jour l'étudiant !");
        e.printStackTrace();
    }
}
}

