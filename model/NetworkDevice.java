package model;

public class NetworkDevice extends Asset {
    int numberOfPorts;
    public NetworkDevice(int numberOfPorts, int assetCode, String name, double purchasePrice) {
        super(assetCode, name, purchasePrice);
        this.numberOfPorts = numberOfPorts;
    }

    @Override
    public double getMarketValue() {
        return 0;
    }

    @Override
    public double getMarketValue(int yearUsed) {
        double value = getPurchasePrice() - (getPurchasePrice() * yearUsed * 0.1);
        return value < 0 ? 0 : value;
    }

    public int getNumberOfPorts() {
        return numberOfPorts;
    }

    public void setNumberOfPorts(int numberOfPorts) {
        this.numberOfPorts = numberOfPorts;
    }
}
