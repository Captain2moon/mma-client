package org.helmo.mma.admin.domains.entities;


import org.helmo.mma.admin.domains.objetValue.Email;
import org.helmo.mma.admin.domains.objetValue.Matricule;

public record User(Matricule matricule, Email email, String fullName) {
}
