import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Customer firstCustomer = new Customer(1, "Deneme Müşteri 1", "05000000001");
        Customer secondCustomer = new Customer(2, "Deneme Müşteri 2", "05000000002");
        Barber barber = new Barber(1, "Nurettin");
        Service service = new Service("Saç kesimi", 45);
        LocalDateTime start = LocalDateTime.of(2026, 11, 27, 14, 0);

        Appointment first = new Appointment(1, firstCustomer, barber, service, start);
        Appointment second = new Appointment(2, secondCustomer, barber, service, start.plusMinutes(45));
        Appointment third = new Appointment(3, firstCustomer, barber, service, start.plusMinutes(45));

        AppointmentScheduler scheduler = new AppointmentScheduler();
        scheduler.addAppointment(first);
        scheduler.addAppointment(second);

        try {
            scheduler.addAppointment(third);
        } catch (IllegalArgumentException e) {
            System.out.println("Randevu #3 reddedildi: " + e.getMessage());
        }

        if (scheduler.cancelAppointment(2)) {
            System.out.println("Randevu #2 iptal edildi.");
            scheduler.addAppointment(third);
            System.out.println("Randevu #3 boşalan saate eklendi.");
        }

        System.out.println("Toplam randevu: " + scheduler.getAppointmentCount());

    }
}