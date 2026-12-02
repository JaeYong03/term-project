public class User {
    private int userId; //사용자 아이디
    private String name; // 사용자 이름
    private boolean hasAsset; // 자산 보유 여부
    private int assignedAssetId; // 배정받은 자산 번호

    public User(int userId, String name, int assignedAssetId){

        this.userId = userId;
        this.name = name;
        this.assignedAssetId = assignedAssetId;

        hasAsset = true;
    }
}
