class ShapeCalculator {

    public static void main(String[] args) {

        // Rectangle (тіктөртбұрыш)
        int width = 150;
        int height = 100;
        int rectArea = width * height;
        int rectPerimeter = 2 * (width + height);

        // Circle (шеңбер)
        int radius = 50; // 100 / 2
        double circleArea = Math.PI * radius * radius;
        double circleCircumference = 2 * Math.PI * radius;

        // Line (сызық ұзындығы)
        int x1 = 50, y1 = 200;
        int x2 = 200, y2 = 200;
        double lineLength = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));

        // Нәтижелерді шығару
        System.out.println("Rectangle area: " + rectArea);
        System.out.println("Rectangle perimeter: " + rectPerimeter);

        System.out.println("Circle area: " + circleArea);
        System.out.println("Circle circumference: " + circleCircumference);

        System.out.println("Line length: " + lineLength);
    }
}