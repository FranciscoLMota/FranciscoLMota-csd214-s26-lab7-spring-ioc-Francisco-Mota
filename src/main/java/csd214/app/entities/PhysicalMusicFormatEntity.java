package csd214.app.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import java.util.Objects;

@Entity
public class PhysicalMusicFormatEntity extends ProductEntity {
    @Column(name = "playback_duration_minutes", nullable = true)
    private double playbackDurationMinutes;

    @Column(name = "artist", nullable = true)
    private String artist;

    @Column(name = "date_of_release", nullable = true)
    private String dateOfRelease;

    @Column(name = "copies", nullable = true)
    private int copies;


    public double getPlaybackDurationMinutes() {
        return playbackDurationMinutes;
    }

    public void setPlaybackDurationMinutes(double playbackDurationMinutes) {
        this.playbackDurationMinutes = playbackDurationMinutes;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getDateOfRelease() {
        return dateOfRelease;
    }

    public void setDateOfRelease(String dateOfRelease) {
        this.dateOfRelease = dateOfRelease;
    }

    public int getCopies() {
        return copies;
    }

    public void setCopies(int copies) {
        this.copies = copies;
    }

    public PhysicalMusicFormatEntity(String productId, double playbackDurationMinutes, String title, String artist, String dateOfRelease, double price, int copies) {
        super(productId);
        this.playbackDurationMinutes = playbackDurationMinutes;
        setTitle(title);
        this.artist = artist;
        this.dateOfRelease = dateOfRelease;
        setPrice(price);
        this.copies = copies;
    }

    public PhysicalMusicFormatEntity(double playbackDurationMinutes, String title, String artist, String dateOfRelease, double price, int copies) {
        this.playbackDurationMinutes = playbackDurationMinutes;
        setTitle(title);
        this.artist = artist;
        this.dateOfRelease = dateOfRelease;
        setPrice(price);
        this.copies = copies;
    }

    public PhysicalMusicFormatEntity() {
    }

    @Override
    public String toString() {
        return "PhysicalMusicFormatEntity{" +
                "playbackDurationMinutes=" + playbackDurationMinutes +
                ", title='" + getTitle() + '\'' +
                ", artist='" + artist + '\'' +
                ", dateOfRelease='" + dateOfRelease + '\'' +
                ", price=" + getPrice() +
                ", copies=" + copies +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PhysicalMusicFormatEntity that = (PhysicalMusicFormatEntity) o;
        return Double.compare(playbackDurationMinutes, that.playbackDurationMinutes) == 0 && Double.compare(getPrice(), that.getPrice()) == 0 && copies == that.copies && Objects.equals(getTitle(), that.getTitle()) && Objects.equals(artist, that.artist) && Objects.equals(dateOfRelease, that.dateOfRelease);
    }

    @Override
    public int hashCode() {
        return Objects.hash(playbackDurationMinutes, getTitle(), artist, dateOfRelease, getPrice(), copies);
    }
}
