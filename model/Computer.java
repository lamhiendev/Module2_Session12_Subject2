package model;

public class Computer extends Asset{
    private int ram;
    private String cpu;

    public Computer(int ram, String cpu, int assetCode, String name, double purchasePrice) {
        super(assetCode, name, purchasePrice);
        this.ram = ram;
        this.cpu = cpu;
    }

    @Override
    public double getMarketValue() {
        return 0;
    }

    @Override
    public double getMarketValue(int yearUsed) {
        double value = getPurchasePrice() - (getPurchasePrice() * yearUsed * 0.2);
        return value < 0 ? 0 : value;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }
}
