package com.s4m.poo.test;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.s4m.poo.db.Database;
import com.s4m.poo.basics.Etudiant;
import com.s4m.poo.basics.Notation;
public class TestEtudiant {

	public static void main(String[] args) {
	
		ArrayList<Notation> notes1 = new ArrayList<>();
        notes1.add(new Notation(2, 18));
        notes1.add(new Notation(3, 17));
        notes1.add(new Notation(1, 15));

        Etudiant e1 = new Etudiant("Ouassim", "", 0, notes1);
        e1.calculeerMoyenne();
        e1.donnerAvis();
        e1.saveToDB();
        for (Notation n : notes1) {
        	n.saveToDB(e1.getId());
        }
        e1.updateDB();
        afficherDepuisBase(e1.getId());
        
        ArrayList<Notation> notes2 = new ArrayList<>();
        notes2.add(new Notation(2, 15));
        notes2.add(new Notation(3, 16));
        notes2.add(new Notation(1, 15));

        Etudiant e2 = new Etudiant("Amel", "", 0, notes2);
        e2.calculeerMoyenne();
        e2.donnerAvis();
        e2.saveToDB();
        for (Notation n : notes2) {
        	n.saveToDB(e2.getId());
        }
        e2.updateDB();
        afficherDepuisBase(e2.getId());
        
        ArrayList<Notation> notes3 = new ArrayList<>();
        notes3.add(new Notation(2, 14));
        notes3.add(new Notation(3, 17));
        notes3.add(new Notation(1, 15));

        Etudiant e3 = new Etudiant("Dany", "", 0, notes3);
        e3.calculeerMoyenne();
        e3.donnerAvis();
        e3.saveToDB();
        for (Notation n : notes3) {
        	n.saveToDB(e3.getId());
        }
        e3.updateDB();
        afficherDepuisBase(e3.getId());
        	
        }
  public static void afficherDepuisBase(int idEtudiant)  {
	  System.out.println("\n------ AFFICHAGE ÉTUDIANT ID = " + idEtudiant + " ------");
        try {
            Connection con = Database.getConnection();
            if (con == null) return;

            String sql1 = "SELECT * FROM etudiants WHERE id = ?";
            PreparedStatement ps1 = con.prepareStatement(sql1);
            ps1.setInt(1, idEtudiant);
            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {
                System.out.println("Nom : " + rs1.getString("nom"));
                System.out.println("Moyenne : " + rs1.getFloat("moyenne"));
                System.out.println("Avis : " + rs1.getString("avis"));
            }

            System.out.println("Notes : ");

            String sql2 = "SELECT * FROM notations WHERE etudiant_id = ?";
            PreparedStatement ps2 = con.prepareStatement(sql2);
            ps2.setInt(1, idEtudiant);
            ResultSet rs2 = ps2.executeQuery();

            while (rs2.next()) {
                System.out.println(
                    "  - coef " + rs2.getInt("coefficient") + 
                    ", note " + rs2.getFloat("note")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

  }
		
	}


