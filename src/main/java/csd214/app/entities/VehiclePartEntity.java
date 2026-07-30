package csd214.app.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import java.util.Objects;

@Entity
public class VehiclePartEntity extends ProductEntity {
    @Column(name = "manufacturer")
    private String manufacturer;

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public VehiclePartEntity() {
    }

    public VehiclePartEntity(String manufacturer, double price) {
        this.manufacturer = manufacturer;
        setPrice(price);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        VehiclePartEntity that = (VehiclePartEntity) o;
        return Double.compare(getPrice(), that.getPrice()) == 0 && Objects.equals(manufacturer, that.manufacturer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(manufacturer, getPrice());
    }

    @Override
    public String toString() {
        return "VehiclePartEntity{" +
                "manufacturer='" + manufacturer + '\'' +
                ", price=" + getPrice() +
                "} " + super.toString();
    }
}
