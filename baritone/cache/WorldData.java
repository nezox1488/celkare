package baritone.cache;

// Декомпилировано с демаппингом из: baritone/cache/WorldData.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class WorldData implements baritone.api.cache.IWorldData {

    // ========== ПОЛЯ ==========
    public final switch.FU dimension;
    public final baritone.cache.CachedWorld cache;
    public final java.nio.file.Path directory;
    private final baritone.cache.WaypointCollection waypoints;

    // ========== МЕТОДЫ ==========

    public void onClose() {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.Baritone.getExecutor, java.util.concurrent.Executor.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    WorldData(java.nio.file.Path arg0, switch.FU arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "cache", "waypoints"
        // Вызовы методов: java.lang.Object.<init>, java.nio.file.Path.resolve, baritone.cache.CachedWorld.<init>, baritone.cache.WaypointCollection.<init>
        // Доступ к полям: baritone.cache.WorldData.directory, baritone.cache.WorldData.cache, baritone.cache.WorldData.waypoints, baritone.cache.WorldData.dimension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$onClose$0() {
        // Байткод инструкций: 7
        // Строковые константы: "Started saving the world in a ..."
        // Вызовы методов: java.io.PrintStream.println, baritone.cache.CachedWorld.save
        // Доступ к полям: java.lang.System.out, baritone.cache.WorldData.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.cache.IWaypointCollection getWaypoints() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.cache.WorldData.waypoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.cache.ICachedWorld getCachedWorld() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.cache.WorldData.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
