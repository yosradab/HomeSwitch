package com.example.demo.entities;

import javax.persistence.*;
import java.util.Date;

@Entity
public class Forum {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description ;
    @Lob  // Indicates a large object
    @Column(columnDefinition = "BLOB")

    private byte[] photo;
    private String avis ;
    private String equipements ;
    private String localisation ;
    private Date reciproque;
    private Date anyechange ;
    private Date guestpoints ;

    public Forum() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public byte[] getPhoto() {
        return photo;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    public String getAvis() {
        return avis;
    }

    public void setAvis(String avis) {
        this.avis = avis;
    }

    public String getEquipements() {
        return equipements;
    }

    public void setEquipements(String equipements) {
        this.equipements = equipements;
    }

    public String getLocalisation() {
        return localisation;
    }

    public void setLocalisation(String localisation) {
        this.localisation = localisation;
    }

    public Date getReciproque() {
        return reciproque;
    }

    public void setReciproque(Date reciproque) {
        this.reciproque = reciproque;
    }

    public Date getAnyechange() {
        return anyechange;
    }

    public void setAnyechange(Date anyechange) {
        this.anyechange = anyechange;
    }

    public Date getGuestpoints() {
        return guestpoints;
    }

    public void setGuestpoints(Date guestpoints) {
        this.guestpoints = guestpoints;
    }

    public Forum(String description, byte[] photo, String avis, String equipements, String localisation, Date reciproque, Date anyechange, Date guestpoints) {
        this.description = description;
        this.photo = photo;
        this.avis = avis;
        this.equipements = equipements;
        this.localisation = localisation;
        this.reciproque = reciproque;
        this.anyechange = anyechange;
        this.guestpoints = guestpoints;
    }
}
