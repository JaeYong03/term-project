public class AssetManager extends Person {
    private String managerName; //관리자의 이름
    private int assetCount; // 등록된 자산 수

    public AssetManager(String managerName){

        this.name = managerName;
        assetCount = 0;
    }
    // 관리자 이름 반환 및 변경
    public String getManagerName(){
        return name;
    }
    public void setManagerName(String managerName){
        this.name = managerName;
    }
    // 등록 자산 수 반환
    public int getAssetCount(){
        return assetCount;
    }

    // 자산 등록
    public void registerAsset(Asset asset) {
        if (asset.getIsRegistered() == true){
            System.out.println("이미 등록된 자산입니다.");
            return;
        }
        asset.setIsRegistered(true);
        assetCount = assetCount + 1;
        System.out.println("자산 등록 완료");
    }
}
