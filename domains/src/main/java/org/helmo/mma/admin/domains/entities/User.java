package org.helmo.mma.admin.domains.entities;

import org.helmo.mma.admin.domains.objet_value.Email;
import org.helmo.mma.admin.domains.objet_value.Matricule;

import java.util.Objects;

/**
 * Représent un utilisateur dans le systéme
 * <p>
 *     Cette classe contient des information essentielles concernant un utilisateur,
 *     notamment son mattricule, son email et son nom complet.
 * </p>
 *
 * @version 1.0
 * @author Jason Engels
 */
public class User {
    private final Matricule matricule;
    private final Email email;
    private final String fullName;

    /**
     * Crée un utilisateur à partir de son matricule, email et nom
     *
     * @param matricule le matricule de l'utilisateur en format X000000 (X = une letre et 0 = un chiffre)
     * @param email l'email de l'utilisateur finisant pas @helmo.be
     * @param fullName le nom complet de l'utilisateur
     */
    public User (Matricule matricule, Email email, String fullName) {
        this.matricule = Objects.requireNonNull(matricule);
        this.email = Objects.requireNonNull(email);
        this.fullName = fullName;
    }

    public Matricule getMatricule() {
        return matricule;
    }

    public String  getEmail() {
        return email.getUserEmail();
    }

    public String getFullName() {
        return fullName;
    }

    @Override
    public boolean equals(Object other) {
       return this == other || other instanceof User that
               && matricule.equals(that.matricule)
               && email.equals(that.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matricule, email);
    }

    @Override
    public String toString() {

        return String.format("User(Matricule: %s, Email: %s, Nom: %s)",
                matricule.getUserMatricule(), email.getUserEmail(), fullName);
    }
}
