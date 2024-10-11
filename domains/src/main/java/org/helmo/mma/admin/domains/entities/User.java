package org.helmo.mma.admin.domains.entities;

public class User {
    private final Matricule matricule;
    private Email email;
    private String fullName;

    public User (String matricule, String email, String fullName) {
        this.matricule = new Matricule(matricule);
        this.email = new Email(email);
        this.fullName = fullName;
    }
}
