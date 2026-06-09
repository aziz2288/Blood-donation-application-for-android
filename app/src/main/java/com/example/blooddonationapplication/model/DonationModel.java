package com.example.blooddonationapplication.model;

public class DonationModel {
    private int id;
    private String type;
    private int quantity;
    private String status;

    public DonationModel() {
    }

    public DonationModel(int id, String type, int quantity, String status) {
        this.id = id;
        this.type = type;
        this.quantity = quantity;
        this.status = status;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Méthode toString pour débogage
    @Override
    public String toString() {
        return "Don{" +
                "id='" + id + '\'' +
                ", typeDeDon='" + type + '\'' +
                ", quantity='" + quantity + '\'' +
                ", statut='" + status + '\'' +
                "}";
    }
}
