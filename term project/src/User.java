public class User extends Person {
    private int userId; //사용자 아이디
    private boolean hasAsset; // 자산 보유 여부
    private int assignedAssetId; // 배정받은 자산 번호

    public User(int userId,String name){

        this.userId = userId;
        this.name = name;
        assignedAssetId = 0;
        hasAsset = false;
    }
    // 메서드 반환
    public int getUserId(){
        return userId;
    } // 사용자 아이디 반환
    public int getAssignedAssetId(){
        return assignedAssetId;
    } // 배정받은 자산 번호 반환
    public boolean gethasAsset(){
        return hasAsset;
    } // 자산 보유 여부 반환

    // 사용자 정보 출력
    public void print(){
        System.out.println("사용자 번호 " + userId);
        System.out.println("시용자 이름 " + name);
        System.out.println("자산 보유 여부 " + hasAsset);
        System.out.println("배정 받은 자산 번호 " + assignedAssetId);
    }

    public void takeAsset(int assetId){
        assignedAssetId = assetId;
        hasAsset = true;
    } // 자산 받기

    public void returnAsset(){
        assignedAssetId = 0;
        hasAsset =false;
    } // 자산 반납
}

