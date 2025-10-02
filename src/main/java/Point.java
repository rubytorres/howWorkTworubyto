public class Point {
    public int x = 0;
    public int y = 0;

    // Default Constructor
    //Uses explicit constructor invocation to call the one-integer argument constructor
    public Point() {
        this(0);
    }

    // Two-argument constructor
    public Point(int x, int y) {
        // Shadowing resolution used here
        this.x = x;
        this.y = y;
    }

    // One-integer argument constructor
    public Point(int size) {
        //Assigns x and y to size value
        x = size;
        y = size;

    }

    //This method was added to do the challenge in Exercise 2
    public static void resetPoint(Point p){
        p.move(0,0);
        p = new Point(0,0);
    }

    public void move(int deltaX, int deltaY) {
        x += deltaX;
        y += deltaY;
    }

    public void printState() {
        System.out.println("Point coordinates: (" + x + ", " + y + ")");
    }

}
