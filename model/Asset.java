package model;

public abstract class Asset {
    private int assetCode;
    private String name;
    private double purchasePrice;

    Asset(int assetCode, String name, double purchasePrice) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
    }

    public abstract double getMarketValue();

    public int getAssetCode() {
        return assetCode;
    }

    public void setAssetCode(int assetCode) {
        this.assetCode = assetCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public abstract double getMarketValue(int yearUsed);
}
