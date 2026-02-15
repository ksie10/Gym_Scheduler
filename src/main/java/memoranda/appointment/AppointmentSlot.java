package memoranda.appointment;

import memoranda.trainer.Trainer;
import java.time.LocalDateTime;

public class AppointmentSlot {
    private Trainer trainer;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private boolean booked;
    private String bookedBy;

    public AppointmentSlot(Trainer trainer, LocalDateTime startTime, LocalDateTime endTime) {
        this.trainer = trainer;
        this.startTime = startTime;
        this.endTime = endTime;
        this.booked = false;
        this.bookedBy = null;
    }

    public Trainer getTrainer() { return trainer; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public boolean isBooked() { return booked; }
    public String getBookedBy() { return bookedBy; }

    public void book(String customerName) {
        if (!booked) {
            booked = true;
            bookedBy = customerName;
        }
    }
}
