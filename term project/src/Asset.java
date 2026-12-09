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
    public String getAssetName(){
        return assetName;
    } // 자산 이름 반환
    public String getAssetType(){
        return assetType;
    } // 자산 종류 반환
    public boolean getIsAssigned() {
        return isAssigned;
    } // 배정 여부 반환
    public boolean getIsRegistered() {
        return isRegistered;
    } // 등록 여부 반환

    public void setAssetName(String assetName){
        this.assetName = assetName;
    } // 자산 이름 변경
    public void setAssetType(String assetType){
        this.assetType = assetType;
    } // 자산 종류 변경
    public void setIsAssigned(boolean isAssigned){
        this.isAssigned = isAssigned;
    } // 배정 여부 변경
    public void setIsRegistered(boolean isRegistered){
        this.isRegistered = isRegistered;
    } // 자산 정보 출력

    public void print(){
        System.out.println("자산 번호: " + assetId);
        System.out.println("자산 이름: " + assetName);
        System.out.println("자산 종류: " + assetType);
        System.out.println("배정 여부: " + isAssigned);
        System.out.println("등록 여부: " + isRegistered);
    } // 자산 정보 출력
}