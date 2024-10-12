package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.exception.MatriculeFormatException;
import org.helmo.mma.admin.domains.objetValue.Email;
import org.helmo.mma.admin.domains.objetValue.Matricule;

public class User {
    private final Matricule matricule;
    private Email email;
    private String fullName;

    public User (String matricule, String email, String fullName) throws MatriculeFormatException {
        this.matricule = new Matricule(matricule);
        this.email = new Email(email);
        this.fullName = fullName;
    }
}
