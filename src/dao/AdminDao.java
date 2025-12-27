package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import config.DatabaseConnection;
import model.Admin;

public class AdminDao {
//CRUD 
	
	public Admin login (String girilenMail, String girilenSifre) {
		
	String sql="SELECT * FROM admin WHERE adminMail=? AND adminSifre=?";
	try(Connection connection=DatabaseConnection.getConnection();
			PreparedStatement statement=connection.prepareStatement(sql);
			){
		statement.setString(1, girilenMail);
		statement.setString(2, girilenSifre);
		try(ResultSet resultSet=statement.executeQuery()){
			if(resultSet.next())
			{
				Admin  girisYapanAdmin=new Admin();
				girisYapanAdmin.setId(resultSet.getInt("id"));
				girisYapanAdmin.setAdminAd(resultSet.getString("adminAd"));
				girisYapanAdmin.setAdminSifre(resultSet.getString("adminSifre"));
				girisYapanAdmin.setAdminMail(resultSet.getString("adminMail"));
				return girisYapanAdmin;
				
			}
		}
		catch (Exception e) {
			System.out.println("kullanıcı bulunamadı ");
		}
		
	}
	catch (Exception e) {
		System.out.println("bağlantı yapılamadı");
	}
	return null;

	}
}
