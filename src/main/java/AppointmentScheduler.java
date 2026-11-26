import java.util.ArrayList;
import java.util.List;

public class AppointmentScheduler {

    private List<Appointment> appointmentList = new ArrayList<>();

    void addAppointment(Appointment appointment) {
        for (Appointment a : appointmentList) {
            if (a.getBarber().getId() == appointment.getBarber().getId()) {
                if (appointment.getStartTime().isBefore(a.getEndTime()) && a.getStartTime().isBefore(appointment.getEndTime())) {
                    throw new IllegalArgumentException("Appointment overlaps an existing booking");
                }
            }
            if (a.getAppointmentNo() == appointment.getAppointmentNo()) {
                throw new IllegalArgumentException("You can't add an appointment with the same appointment no");
            }
        }
        appointmentList.add(appointment);
    }

    public int getAppointmentCount() {
        return appointmentList.size();
    }

    public boolean cancelAppointment(int appointmentNo) {
        for ( Appointment a : appointmentList) {
            if (a.getAppointmentNo() == appointmentNo) {
                appointmentList.remove(a);
                return true;
            }
        }
        return false;
    }
}
