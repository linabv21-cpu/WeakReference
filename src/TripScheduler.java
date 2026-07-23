import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class TripScheduler {

    private static final List<Trip> leakyTripList = new ArrayList<>();

    private static List<WeakReference<Trip>> weakTripList = new ArrayList<>();

    public static void generateLeakyTrips(int count) {
        for (int i = 0; i < count; i++) {
            Trip trip = new Trip(i, "Destination-" + i);
            leakyTripList.add(trip);
        }
    }

    public static void generateWeakTrips(int count) {
        for (int i = 0; i < count; i++) {
            Trip trip = new Trip(i, "Destination-" + i);
            weakTripList.add(new WeakReference<>(trip));
        }
    }

    public static void clearWeakReferences() {
        weakTripList.clear();
    }

    public static int countAliveWeakTrips() {
        int alive = 0;
        for (WeakReference<Trip> ref : weakTripList) {
            if (ref.get() != null) {
                alive++;
            }
        }
        return alive;
    }

    public static void printMemoryUsage(String label) {
        System.gc();
        Runtime runtime = Runtime.getRuntime();
        long usedMemory = runtime.totalMemory() - runtime.freeMemory();
        System.out.println(label + ": " + usedMemory / 1024 + " KB");
    }
}