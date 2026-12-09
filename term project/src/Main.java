public class Main {
    public static void main()
    {
        Asset asset = new Asset(101, "과일 재고 관리 프로그램", "소프트웨어");
        User user1 = new User(1, "철수");
        User user2 = new User(2, "영희");
        AssetManager manager = new AssetManager("점장");

        // 자산 등록, 수정, 출력
        manager.registerAsset(asset);
        manager.updateAsset(asset, "과일 재고 관리 프로그램 2.0", "소프트웨어");
        asset.print();
        System.out.println("-------");

        // 중복 배정 실도
        manager.assignAsset(asset, user1);
        manager.assignAsset(asset, user2);
        user1.print();
        System.out.println("------");

        //자산 회수
        manager.returnAsset(asset, user1);
        manager.deleteAsset(asset);
        manager.print();
    }
}