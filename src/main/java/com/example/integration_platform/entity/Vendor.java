package com.example.integration_platform.entity;

//jpa
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vendors")
public class Vendor {
    @Id
    private String loginExterne;
    private String nomOrganisation;
    private String personneMorale;
    private String civilite;
    private String nom;
    private String prenom;
    private String mail;

    public Vendor() {
    }

    public String getNomOrganisation() {
        return nomOrganisation;
    }

    public void setNomOrganisation(String nomOrganisation) {
        this.nomOrganisation = nomOrganisation;
    }

    public String getLoginExterne() {
        return loginExterne;
    }

    public void setLoginExterne(String loginExterne) {
        this.loginExterne = loginExterne;
    }

    public String getPersonneMorale() {
        return personneMorale;
    }

    public void setPersonneMorale(String personneMorale) {
        this.personneMorale = personneMorale;
    }

    public String getCivilite() {
        return civilite;
    }

    public void setCivilite(String civilite) {
        this.civilite = civilite;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }


}
