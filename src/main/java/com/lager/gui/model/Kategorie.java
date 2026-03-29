package com.lager.gui.model;

public class Kategorie {
	
	private Long id;
    private String name;
    private String beschreibung;
    
    public Kategorie() { }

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

	public String getBeschreibung() {
		return beschreibung;
	}

	public void setBeschreibung(String beschreibung) {
		this.beschreibung = beschreibung;
	}
    
    @Override
    public String toString() {
    	return name;
    }

}
