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

    public int getUserId(){
        return userId;
    }
    public int getAssignedAssetId(){
        return assignedAssetId;
    }
    public boolean gethasAsset(){
        return hasAsset;
    }
}
