import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AppointmentSchedulerTest {
    @Test
    void newSchedulerHasNoAppointments() {
        AppointmentScheduler scheduler = new AppointmentScheduler();

        assertEquals(0, scheduler.getAppointmentCount());
    }
    @Test
        void  rejectsOverlappingAppointmentForSameBarber(){
        // Hazırla
        AppointmentScheduler scheduler = new AppointmentScheduler();
        Customer customer = new Customer(1, "Deneme Müşteri", "05000000000");
        Barber barber = new Barber(1, "Ahmet");
        Service service = new Service("Saç kesimi", 45);

        Appointment first = new Appointment(1, customer, barber, service, LocalDateTime.of(2026, 11, 27, 14, 0));
        Appointment second = new Appointment(2, customer, barber, service, LocalDateTime.of(2026, 11, 27, 14, 30));

        scheduler.addAppointment(first);

        // İkinci eklemeyi dene ve hatayı kontrol et
        assertThrows(IllegalArgumentException.class, () -> scheduler.addAppointment(second));

        // Reddedilen randevunun listeye girmediğini kontrol et
        assertEquals(1, scheduler.getAppointmentCount());
    }

    @Test
    void allowsBackToBackAppointmentsForSameBarber() {
        AppointmentScheduler scheduler = new AppointmentScheduler();
        Customer customer = new Customer(1, "Deneme Müşteri", "05000000000");
        Barber barber = new Barber(1, "Ahmet");
        Service service = new Service("Saç kesimi", 45);
        LocalDateTime start = LocalDateTime.of(2026, 11, 27, 14, 0);

        Appointment first = new Appointment(1, customer, barber, service, start);
        Appointment second = new Appointment(2, customer, barber, service, start.plusMinutes(45));

        scheduler.addAppointment(first);
        scheduler.addAppointment(second);

        assertEquals(2, scheduler.getAppointmentCount());
    }

    @Test
    void allowsOverlappingAppointmentsForDifferentBarbers() {
        AppointmentScheduler scheduler = new AppointmentScheduler();
        Customer firstCustomer = new Customer(1, "Deneme Müşteri 1", "05000000001");
        Customer secondCustomer = new Customer(2, "Deneme Müşteri 2", "05000000002");
        Barber firstBarber = new Barber(1, "Ahmet");
        Barber secondBarber = new Barber(2, "Mehmet");
        Service service = new Service("Saç kesimi", 45);
        LocalDateTime start = LocalDateTime.of(2026, 11, 27, 14, 0);

        Appointment first = new Appointment(1, firstCustomer, firstBarber, service, start);
        Appointment second = new Appointment(2, secondCustomer, secondBarber, service, start);

        scheduler.addAppointment(first);
        scheduler.addAppointment(second);

        assertEquals(2, scheduler.getAppointmentCount());
    }

    @Test
    void allowsRebookingAfterCancellation() {
        AppointmentScheduler scheduler = new AppointmentScheduler();
        Customer customer = new Customer(1, "Deneme Müşteri", "05000000000");
        Barber barber = new Barber(1, "Ahmet");
        Service service = new Service("Saç kesimi", 45);
        LocalDateTime start = LocalDateTime.of(2026, 11, 27, 14, 0);

        scheduler.addAppointment(new Appointment(1, customer, barber, service, start));

        assertTrue(scheduler.cancelAppointment(1));
        assertEquals(0, scheduler.getAppointmentCount());

        scheduler.addAppointment(new Appointment(2, customer, barber, service, start));

        assertEquals(1, scheduler.getAppointmentCount());
    }

    @Test
    void rejectsDuplicateAppointmentNumberAcrossBarbers() {
        AppointmentScheduler scheduler = new AppointmentScheduler();
        Customer customer = new Customer(1, "Deneme Müşteri", "05000000000");
        Barber firstBarber = new Barber(1, "Ahmet");
        Barber secondBarber = new Barber(2, "Mehmet");
        Service service = new Service("Saç kesimi", 45);
        LocalDateTime start = LocalDateTime.of(2026, 11, 27, 14, 0);

        Appointment first = new Appointment(1, customer, firstBarber, service, start);
        Appointment duplicate = new Appointment(1, customer, secondBarber, service, start.plusHours(2));

        scheduler.addAppointment(first);

        assertThrows(IllegalArgumentException.class, () -> scheduler.addAppointment(duplicate));
        assertEquals(1, scheduler.getAppointmentCount());
    }

}
