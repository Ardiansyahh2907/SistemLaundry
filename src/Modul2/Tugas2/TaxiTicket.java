//package Modul2.Tugas2;
//
//public class TaxiTicket extends Ticket implements Operational {
//    public double duration;
//    public double speed;
//
//    public TaxiTicket(TicketInfo ticketInfo) {
//        super(ticketInfo.passengerName(), ticketInfo.startLocation(), ticketInfo.destination(), ticketInfo.price());
//        this.duration = ticketInfo.duration();
//        this.speed = ticketInfo.speed();
//    }
//
//    @Override
//    public void checkStatus() {
//        System.out.println("Your taxi is heading to " + destination);
//    }
//
//    @Override
//    public void displayEstimateDuration() {
//        System.out.println("Estimated travel duration: " + duration + " minutes");
//    }
//
//    @Override
//    public void displayRoute() {
//        System.out.println("Route: " + startLocation + " -> " + destination);
//    }
//
//    public void slowDOWN(double speedReduction) {
//        speed -= speedReduction;
//        if (speed < Modul2.Tugas2.MainApp.MIN_SPEED) {
//            speed = Modul2.Tugas2.MainApp.MIN_SPEED;
//            speedReduction *= 0.5;
//        }
//        System.out.println("Taxi slowed down! Current speed: " + speed + " km/h");
//    }
//
//    // Method to speed up the taxi
//    public void speedUp(double speedIncrease) {
//        speed += speedIncrease;
//        if (speed > Modul2.Tugas2.MainApp.MAX_SPEED)
//            speed = Modul2.Tugas2.MainApp.MAX_SPEED;
//        System.out.println("Taxi sped up! Current speed: " + speed + " km/h");
//    }
//
//    // Method to display basic info passenger and trip
//    @Override
//    public void displayInfo() {
//        System.out.println("Passenger Name : " + passengerName);
//        System.out.println("Start Location : " + startLocation);
//        System.out.println("Destination    : " + destination);
//        System.out.println("Price          : " + price);
//        System.out.println("Final Price    : " + calculateFinalPrice());
//    }
//
//    private double calculateFinalPrice() {
//        return price + (price * Modul2.Tugas2.MainApp.TAX_RATE);
//    }
//
//    public void detailedInfo() {
//        displayInfo();
//        System.out.println("Duration       : " + duration + " minutes");
//        System.out.println("Speed          : " + speed + " km/h");
//    }
//
//    class MainApp{
//
//    }
//}
