package bussiness;

import model.Asset;
import java.util.ArrayList;

public class AssetManager {
    private ArrayList<Asset> assetList = new ArrayList<>();

    public void addAsset(Asset asset) {
        assetList.add(asset);
    }

    public ArrayList<Asset> getAssetList() {
        return assetList;
    }


    public Asset search(int assetCode) {
        for (Asset asset : assetList) {
            if (asset.getAssetCode() == assetCode) {
                return asset;
            }
        }
        return null;
    }


    public ArrayList<Asset> search(double minPrice) {
        ArrayList<Asset> result = new ArrayList<>();
        for (Asset asset : assetList) {
            if (asset.getPurchasePrice() > minPrice) {
                result.add(asset);
            }
        }
        return result;
    }
}