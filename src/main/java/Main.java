public class Main {
    public static void attemptToChangePrimitive(int val) {
        System.out.println("Inside method, parameter 'val' starts as: " + val);
        val = 99; // Local change
        System.out.println("Inside method, parameter 'val' is now: " + val);
    }

    // Used for Exercise 5
    public static int sumCoordinates(Point... points) {
        int sum = 0;
        for( Point pt :points){
            sum += pt.x; //Adding all x-coordinates together
        }
        return sum;

    }

    public static void main(String[] args) {
        // --- Implement all exercises here ---

        //Exercise 1
        Point startPoint;
        startPoint = new Point(10,20);
        System.out.println(startPoint.x);
        startPoint.move(5,-3);
        startPoint.printState();

        //Exercise 2
        int originalValue = 50;
        attemptToChangePrimitive(originalValue);
        System.out.println("originalValue remains unchanged: " + originalValue);
        /* A copy of the primitive value 50 gets passed to the attemptToChangePrimitive method.
       The method stores that copy in the parameter, so any changes to the parameter variable within the method only affects the copy of the primitive value. The original primitive value remains untouched.
       Therefore, the primitive value of originalValue remains unchanged.
        */
        //Challenge
        Point refPoint = new Point(10,20);
        Point.resetPoint(refPoint);
        System.out.println(refPoint.x);
        //Modifying the internal state affects the original object because it points or refers to the actual refPoint object.
        //Calling a method like move() changes the actual object.

        //Test for Exercise 3 - This Point object uses the no-argument constructor so the coordinates are (0,0)
        Point origin = new Point();
        origin.printState();


        //Test for Exercise 5
        int sum1 = sumCoordinates( new Point(1,0), new Point(1,1), new Point(1,2), new Point(3,7));
        System.out.println("Sum of x-coordinates for the individual Point objects: " + sum1);
        Point[] arrOfPoints = { new Point(2,3), new Point(1,2), new Point(3,7), new Point(2,5)};
        int sum2 = sumCoordinates(arrOfPoints);
        System.out.println("Sum of x-coordinates for an array of Point objects: " + sum2);

        //Exercise 7
        Device d1 = new Device(10);
        Microwave m1 = new Microwave(10, 50);
        Device polyDevice;
        polyDevice = m1;
        polyDevice.printDescription();
        /*At runtime, the JVM calls the method for the object's actual runtime type.
        The actual runtime type is Microwave, not Device, so the printDescription method in the Microwave class is executed.
         */

        /*Exercise 8
        polyDevice.heatFood();
        This will cause a compile-time error
        */
        //Loop checks if polyDevice actually references a Microwave object by using the instanceOf operator
        if(polyDevice instanceof Microwave){
            //Assigns polyDevice to a Microwave object in order to access the heatFood method
            Microwave obj = (Microwave) polyDevice;
            obj.heatFood();
        }






    }

}
