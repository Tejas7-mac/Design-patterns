package structuralDesignPattern.flyweight;

public class FlyweightDemo {
    public static void main(String[] args) {
        String[] colours = {"green","blue", "yellow"};
        int lengthOfColours = colours.length;
        for(int index = 0; index < lengthOfColours; index++) {
            Shape circle = ShapeFactory.getCircle(colours[index % lengthOfColours]);
            circle.draw(index * 10, index * 5);
        }
    }
}
