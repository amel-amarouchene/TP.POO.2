package com.s4m.poo.db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
public static Connection getConnection() {
	try {
	var url = "jdbc:mysql://localhost:3306/gestion_notes";
    var user = "root"; 
    var pass = "";

    return DriverManager.getConnection(url, user, pass);
}catch (SQLException e) {
    System.out.println("Erreur de connexion à la base !");
    System.out.println("Message : " + e.getMessage());
    return null;
}
}
}
