// Lớp chạy chương trình chính
public class FactoryPatternDemo {
    public static void main(String[] args) {
        ShapeFactory shapeFactory = new ShapeFactory();

        // Tạo đối tượng Circle
        Shape shape1 = shapeFactory.getShape("CIRCLE");
        shape1.draw();

        // Tạo đối tượng Rectangle
        Shape shape2 = shapeFactory.getShape("RECTANGLE");
        shape2.draw();

        // Tạo đối tượng Square
        Shape shape3 = shapeFactory.getShape("SQUARE");
        shape3.draw();
    }
}
