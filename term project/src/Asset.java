public class Asset {
    private int assetId; //자산 아이디
    private String assetName; //자산 이름
    private String assetType; // 자산 유형
    private boolean isAssigned; // 자산 배정 여부
    private boolean isRegistered; // 자산 등록 여부

    public Asset(int assetId, String assetName, String assetType){
        this.assetId = assetId;
        this.assetName = assetName;
        this.assetType = assetType;

        isRegistered = false;
        isAssigned = false;
    }

    public int getAssetId (){
        return assetId;
    } // 자산 번호 반환
    public String getAssetname(){
        return assetName;
    } // 자산 이름 반환
    public String getAssetType(){
        return assetType;
    } // 자산 종류 반환
    public boolean getisAssigned() {
        return isAssigned;
    } // 배정 여부 반환
    public boolean getisRegistered() {
        return isRegistered;
    } // 등록 여부 반환
}

