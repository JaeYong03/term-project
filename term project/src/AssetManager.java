public class AssetManager extends Person {
    private String managerName; //관리자의 이름
    private int assetCount; // 등록된 자산 수

    public AssetManager(String managerName){

        this.name = managerName;
        assetCount = 0;
    }

    public String getManagerName(){
        return name;
    }
    public void setManagerName(String managerName){
        this.name = managerName;
    }
}
