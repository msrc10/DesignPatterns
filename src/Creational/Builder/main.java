package Creational.Builder;

public class main {
    public static void main(String[] args) {

        Car.carBuilder builder = new Car.carBuilder(); // we will create this builder once so that 
                                                       // we can use as many times since
                                                       // carBuildeer is a static class

        Car car1 = builder.setEngine("ram")
                          .setColor("black")
                          .setSunroof(false)
                          .setNavigationSystem(true)
                          .build();

        System.out.println(car1.getEngine());
    }
}
