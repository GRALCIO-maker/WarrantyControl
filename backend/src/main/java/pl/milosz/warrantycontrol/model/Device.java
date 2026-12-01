package pl.milosz.warrantycontrol.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

@Entity
@Table(name = "devices")
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nazwa urządzenia jest wymagana")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Nazwa sklepu jest wymagana")
    @Column(nullable = false)
    private String store;

    @NotNull(message = "Data zakupu jest wymagana")
    @PastOrPresent(message = "Data zakupu nie może być w przyszłości")
    @Column(nullable = false)
    private LocalDate purchaseDate;

    @NotNull(message = "Okres gwarancji jest wymagany")
    @Positive(message = "Okres gwarancji musi być większy od zera")
    @Column(nullable = false)
    private Integer warrantyMonths;

    public Device() {
    }

    public Device(String name, String store, LocalDate purchaseDate, Integer warrantyMonths) {
        this.name = name;
        this.store = store;
        this.purchaseDate = purchaseDate;
        this.warrantyMonths = warrantyMonths;
    }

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

    public String getStore() {
        return store;
    }

    public void setStore(String store) {
        this.store = store;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public Integer getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(Integer warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    public LocalDate getWarrantyEndDate() {
        if (purchaseDate == null || warrantyMonths == null) {
            return null;
        }
        return purchaseDate.plusMonths(warrantyMonths);
    }

    public long getDaysUntilWarrantyEnds() {
        LocalDate endDate = getWarrantyEndDate();
        if (endDate == null) {
            return 0;
        }
        return java.time.temporal.ChronoUnit.DAYS.between(
                LocalDate.now(), endDate
        );
    }

    public boolean isWarrantyActive() {
        LocalDate endDate = getWarrantyEndDate();
        return endDate != null && !endDate.isBefore(LocalDate.now());
    }
}