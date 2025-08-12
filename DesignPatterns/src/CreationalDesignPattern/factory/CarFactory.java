package CreationalDesignPattern.factory;

/**
 * Car factory class
 */
public class CarFactory {
        public static Car getCar(String carType) {
            if(carType == null){
                return null;
            } else if(carType.equalsIgnoreCase("sedan")) {
                return new Sedan();
            } else if(carType.equalsIgnoreCase("SUV")){
                return new Suv();
            }
            return null;
        }
}
