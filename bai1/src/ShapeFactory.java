// Lớp Factory dùng để tạo các đối tượng Shape cụ thể
public class ShapeFactory {

    // Phương thức trả về đối tượng cụ thể dựa trên đầu vào
    public Shape getShape(String shapeType) {
        if (shapeType == null) {
            return null;
        }

        if (shapeType.equalsIgnoreCase("CIRCLE")) {
            return new Circle();
        } else if (shapeType.equalsIgnoreCase("RECTANGLE")) {
            return new Rectangle();
        } else if (shapeType.equalsIgnoreCase("SQUARE")) {
            return new Square();
        }

        return null;
    }
}
