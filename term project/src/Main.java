public class Main {
    public static void main()
    {
        Asset asset = new Asset(1, "과일 재고 관리 프로그램", "소프트웨어");
        User user = new User(1, "철수");
        user.print();
        AssetManager Manager = new AssetManager("점장");

    }
}