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

    // 자산 수정
    public void updateAsset(Asset asset, String name, String type){
        if (asset.getIsRegistered() == false) {
            System.out.println("등록되지 않은 자산입니다.");
            return;
        }
        asset.setAssetName(name);
        asset.setAssetType(type);
        System.out.println("자산 수정 완료");
    }

    // 자산 배정
    public void assignAsset(Asset asset, User user){
        if (asset.getIsAssigned() == true) {
            System.out.println("이미 배정된 자산입니다.");
            return;
        }
        asset.setIsAssigned(true);
        user.takeAsset(asset.getAssetId());
        System.out.println(user.getName() + "에게 자산 배정 완료되었습니다.");
    }

    // 자산 회수
    public void returnAsset(Asset asset, User user){
        if (asset.getIsAssigned() == false) {
            System.out.println("배정되지 않은 자산입니다.");
            return;
        }
        user.returnAsset();
        asset.setIsAssigned(false);
        System.out.println("자산 회수 완료");
    }

    //자산 삭제
    public void deleteAsset(Asset asset){
        if (asset.getIsAssigned() == true){
            System.out.println("먼저 자산을 회수하세요");
            return;
        }
        asset.setIsRegistered(false);
        assetCount = assetCount -1;
        System.out.println("자산 등록 해제 완료");
    }

    // 관리자 정보 출력
    public void print(){
        System.out.println("관리자: " + name);
        System.out.println("등록 자산 수: " + assetCount);
    }
}
