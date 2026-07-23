public class Main {
    public static void main(String[] args) {
        System.out.println("Эксперимент с памятью JVM");
        System.out.println();

        // память в состоянии покоя
        TripScheduler.printMemoryUsage("Память до создания объектов");
        System.out.println();

        // симулируем утечку - складываем всё в статический список без очистки
        System.out.println("Генерируем 500 000 объектов Trip с утечкой (leakyTripList)...");
        TripScheduler.generateLeakyTrips(500_000);
        TripScheduler.printMemoryUsage("Память после утечки");
        System.out.println();

        // пробуем "почистить" - но ссылки в статическом списке всё равно живы
        leakyTripListAttemptClear();
        TripScheduler.printMemoryUsage("Память после попытки очистки утечки");
        System.out.println();

        // теперь тот же объём данных, но через WeakReference
        System.out.println("Генерируем 500 000 объектов Trip через WeakReference...");
        TripScheduler.generateWeakTrips(500_000);
        TripScheduler.printMemoryUsage("Память после генерации через WeakReference");
        System.out.println("Живых объектов в weakTripList: " + TripScheduler.countAliveWeakTrips());
        System.out.println();

        // без сильных ссылок сборщик мусора должен убрать эти объекты сам
        System.out.println("Убираем сильные ссылки и снова вызываем GC...");
        TripScheduler.printMemoryUsage("Память после сборки мусора (WeakReference)");
        System.out.println("Живых объектов в weakTripList после GC: " + TripScheduler.countAliveWeakTrips());
    }

    // пытаемся отчистить leakyTripList - демонстрация того, что просто вызов gc не поможет,
    // пока список сам не очищен вручную
    private static void leakyTripListAttemptClear() {
        System.gc();
    }
}