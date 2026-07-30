package csd214.app.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class PublicationEntity extends ProductEntity {
    @Column(name = "copies", nullable = true)
    private int copies;

    public int getCopies() {
        return copies;
    }

    public void setCopies(int copies) {
        this.copies = copies;
    }

    public PublicationEntity(String title, int copies) {
        setTitle(title);
        this.copies = copies;
    }

    public PublicationEntity() {
    }
}
