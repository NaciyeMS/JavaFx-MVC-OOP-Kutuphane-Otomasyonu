package model;
//model sınıfım 

public class Admin {
	private int id;
	private String adminAd;
	private String adminMail;
	private String adminSifre;
	//getter setter
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getAdminAd() {
		return adminAd;
	}
	public void setAdminAd(String adminAd) {
		this.adminAd = adminAd;
	}
	public String getAdminMail() {
		return adminMail;
	}
	public void setAdminMail(String adminMail) {
		this.adminMail = adminMail;
	}
	public String getAdminSifre() {
		return adminSifre;
	}
	public void setAdminSifre(String adminSifre) {
		this.adminSifre = adminSifre;
	}

}
