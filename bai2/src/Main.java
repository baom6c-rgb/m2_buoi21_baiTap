public class Main {
    public static void main(String[] args) {
        Gun gun = new Gun();

        System.out.println("Start");
        // 🔸 Thử bắn với pool
        gun.fireInPool();
        // 🔸 Nếu muốn test không dùng pool, thay dòng trên bằng gun.fire();

        System.out.println("Game over");
        System.out.println("Total bullet created: " + Bullet.count);
    }
}
