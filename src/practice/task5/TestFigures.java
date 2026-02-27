package practice.task5;


public class TestFigures {
    public static void main(String[] args) {
        Figure[] figures = {
                new Circle(5),
                new Rectangle(5, 7),
                new Triangle(3,4,5)
        };
        for (Figure figure : figures) {

            System.out.printf("%s: area = %.2f; perimeter = %.2f\n",
                    figure.getClass().getSimpleName(), figure.area(), figure.perimeter());

            if(figure instanceof Rectangle) {
                System.out.printf("Rectangle diagonal= %.2f\n", ((Rectangle) figure).diagonal());
            }
        }
    }
}
