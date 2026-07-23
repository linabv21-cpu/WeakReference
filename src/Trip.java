import java.util.Random;

public class Trip {
    private int id;
    private String destination;
    private String participant;
    private long timestamp;

    public Trip(int id, String destination) {
        this.id = id;
        this.destination = destination;
        this.participant = "Participant-" + new Random().nextInt(10000);
        this.timestamp = System.currentTimeMillis();
    }

    public int getId() {
        return id;
    }

    public String getDestination() {
        return destination;
    }

    public String getParticipant() {
        return participant;
    }

    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Trip #" + id + " -> " + destination + " (" + participant + ")";
    }
}