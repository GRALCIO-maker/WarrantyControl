package pl.milosz.warrantycontrol.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class DeviceRequest {

    @NotBlank(message = "Nazwa urządzenia jest wymagana")
    private String name;

    @NotBlank(message = "Nazwa sklepu jest wymagana")
    private String store;

    @NotNull(message = "Data zakupu jest wymagana")
    @PastOrPresent(message = "Data zakupu nie może być w przyszłości")
    private LocalDate purchaseDate;

    @NotNull(message = "Okres gwarancji jest wymagany")
    @Positive(message = "Okres gwarancji musi być większy od zera")
    private Integer warrantyMonths;

    public DeviceRequest() {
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
}