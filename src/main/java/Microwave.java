public class Microwave extends Device{
    int maxTime;

    //Exercise 4
    // Two-argument constructor
    public Microwave(int startPower, int maxCookingTime) {
        //Calls the superclass constructor using super (startPower) to initialize powerLevel.
        super(startPower);
        //Initializes the instance field maxTime to maxCookingTime.
        this.maxTime = maxCookingTime;

    }
    //Part of Exercise 6
    public void printDescription(){
        //Calls the superclass printDescription method
        super.printDescription();
        //Prints maxTime value
        System.out.println("Max cooking time: " + maxTime);
    }

    //Part of Exercise 8
    public void heatFood(){
        System.out.println("Food is heating");
    }

}
