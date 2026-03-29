package com.lager.gui.model;

public class Lieferant {
	
	private Long id;
    private String name;
    private String email;
    private String telefon;
    
    public Lieferant() { }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefon() {
		return telefon;
	}

	public void setTelefon(String telefon) {
		this.telefon = telefon;
	}
    
    @Override
    public String toString() {
    	return name;
    }

}
