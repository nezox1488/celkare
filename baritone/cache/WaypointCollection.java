package baritone.cache;

// Декомпилировано с демаппингом из: baritone/cache/WaypointCollection.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class WaypointCollection implements baritone.api.cache.IWaypointCollection {

    // ========== ПОЛЯ ==========
    private static final long WAYPOINT_MAGIC_VALUE = 121977993584;
    private final java.util.Map waypoints;
    private final java.nio.file.Path directory;

    // ========== МЕТОДЫ ==========

    private static long lambda$getMostRecentByTag$0(baritone.api.cache.IWaypoint arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.api.cache.IWaypoint.getCreationTimestamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public baritone.api.cache.IWaypoint getMostRecentByTag(baritone.api.cache.IWaypoint$Tag arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.get, java.util.Set.stream, java.util.Comparator.comparingLong, java.util.stream.Stream.min, java.util.Optional.orElse
        // Доступ к полям: baritone.cache.WaypointCollection.waypoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getByTag(baritone.api.cache.IWaypoint$Tag arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.get, java.util.Collections.unmodifiableSet
        // Доступ к полям: baritone.cache.WaypointCollection.waypoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeWaypoint(baritone.api.cache.IWaypoint arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: baritone.api.cache.IWaypoint.getTag, java.util.Map.get, java.util.Set.remove, baritone.cache.WaypointCollection.save
        // Доступ к полям: baritone.cache.WaypointCollection.waypoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    WaypointCollection(java.nio.file.Path arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>, java.nio.file.Files.exists, java.nio.file.Files.createDirectories, java.io.PrintStream.println, java.util.HashMap.<init>
        // Доступ к полям: baritone.cache.WaypointCollection.directory, java.lang.System.out, baritone.cache.WaypointCollection.waypoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void load(baritone.api.cache.IWaypoint$Tag arg0) {
        // Байткод инструкций: 166
        // Числовые константы: 121977993584
        // Вызовы методов: java.util.HashSet.<init>, java.util.Map.put, baritone.api.cache.IWaypoint$Tag.name, java.lang.String.toLowerCase, java.nio.file.Path.resolve и другие...
        // Доступ к полям: baritone.cache.WaypointCollection.waypoints, baritone.cache.WaypointCollection.directory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addWaypoint(baritone.api.cache.IWaypoint arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: baritone.api.cache.IWaypoint.getTag, java.util.Map.get, java.util.Set.add, baritone.cache.WaypointCollection.save
        // Доступ к полям: baritone.cache.WaypointCollection.waypoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set getAllWaypoints() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.values, java.util.Collection.stream, java.util.stream.Stream.flatMap, java.util.stream.Collectors.toSet, java.util.stream.Stream.collect
        // Доступ к полям: baritone.cache.WaypointCollection.waypoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void load() {
        // Байткод инструкций: 22
        // Вызовы методов: baritone.api.cache.IWaypoint$Tag.values, baritone.cache.WaypointCollection.load
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void save(baritone.api.cache.IWaypoint$Tag arg0) {
        // Байткод инструкций: 144
        // Числовые константы: 121977993584
        // Вызовы методов: baritone.api.cache.IWaypoint$Tag.name, java.lang.String.toLowerCase, java.nio.file.Path.resolve, java.nio.file.Path.toFile, java.io.FileOutputStream.<init> и другие...
        // Доступ к полям: baritone.cache.WaypointCollection.directory, baritone.cache.WaypointCollection.waypoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
