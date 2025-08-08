public class Main {
    public static void main(String[] args) {
        Engine engine = new ElectricEngine();
        Driver driver = new Human();

        Transport transport = new Transport(engine, driver);
        transport.deliver("Karachi", "Medical Supplies");
    }
}