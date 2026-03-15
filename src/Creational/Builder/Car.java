package Creational.Builder;

public class Car {
    private String engine;
    private int seats;
    private int wheels;
    private String color;
    private boolean sunroof;
    private boolean navigationSystem;

    private Car(carBuilder builder) {
      this.engine = builder.engine;
      this.wheels = builder.wheels;
      this.seats = builder.seats;
      this.color = builder.color;
      this.sunroof = builder.sunroof;
      this.navigationSystem = builder.navigationSystem;
    }

  public String getEngine() {
    return engine;
  }
  public int getWheels() {
    return wheels;
  }
  public int getSeats() {
    return seats;
  }
  public String getColor() {
    return color;
  }
  public boolean hasSunroof() {
    return sunroof;
  }
  public boolean hasNavigationSystem() {
    return navigationSystem;
  }


    /*Remember this must be a static class
      else we again need to create car object to access this which
      almost makes no use of builder pattern.*/
    public static class carBuilder{
        public String engine;
        public int seats = 5;
        public int wheels = 4;
        public String color;
        public boolean sunroof;
        public boolean navigationSystem;

     public carBuilder setEngine(String engine) {
      this.engine = engine;
      return this;
     }

     public carBuilder setWheels(int wheels) {
      this.wheels = wheels;
      return this;
     }

     public carBuilder setSeats(int seats) {
      this.seats = seats;
      return this;
     }

     public carBuilder setColor(String color) {
      this.color = color;
      return this;
     }

     public carBuilder setSunroof(boolean sunroof) {
      this.sunroof = sunroof;
      return this;
     }

     public carBuilder setNavigationSystem(boolean navigationSystem) {
      this.navigationSystem = navigationSystem;
      return this;
     }

     public Car build(){
        return new Car(this);
     }
    }
}
