import java.time.LocalDateTime;

public class Appointment {

    private int appointmentNo;
    private Customer customer;
    private Barber barber;
    private Service service;
    private LocalDateTime startTime;

    public Appointment(int appointmentNo, Customer customer, Barber barber, Service service, LocalDateTime startTime) {
        if (appointmentNo <= 0) {
            throw new IllegalArgumentException("Invalid appointment number");
        }
        if (customer == null){
            throw new IllegalArgumentException("Customer is null");
        }
        if (barber == null){
            throw new IllegalArgumentException("Barber is null");
        }
        if (service == null){
            throw new IllegalArgumentException("Service is null");
        }
        if (startTime == null){
            throw new IllegalArgumentException("Start time is null");
        }

        this.appointmentNo = appointmentNo;
        this.customer = customer;
        this.barber = barber;
        this.service = service;
        this.startTime = startTime;
    }

    public int getAppointmentNo() {
        return appointmentNo;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Barber getBarber() {
        return barber;
    }

    public Service getService() {
        return service;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return this.startTime.plusMinutes(this.service.getDurationMinutes());
    }
}
