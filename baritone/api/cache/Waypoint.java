package baritone.api.cache;

// Декомпилировано с демаппингом из: baritone/api/cache/Waypoint.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class Waypoint implements baritone.api.cache.IWaypoint {

    // ========== ПОЛЯ ==========
    private final long creationTimestamp;
    private final java.lang.String name;
    private final baritone.api.utils.BetterBlockPos location;
    private final baritone.api.cache.IWaypoint$Tag tag;

    // ========== МЕТОДЫ ==========

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: baritone.api.cache.IWaypoint.getName, java.lang.String.equals, baritone.api.cache.IWaypoint.getTag, baritone.api.cache.IWaypoint.getLocation, baritone.api.utils.BetterBlockPos.equals
        // Доступ к полям: baritone.api.cache.Waypoint.name, baritone.api.cache.Waypoint.tag, baritone.api.cache.Waypoint.location
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.api.cache.Waypoint.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Waypoint(java.lang.String arg0, baritone.api.cache.IWaypoint$Tag arg1, baritone.api.utils.BetterBlockPos arg2, long arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: baritone.api.cache.Waypoint.name, baritone.api.cache.Waypoint.tag, baritone.api.cache.Waypoint.location, baritone.api.cache.Waypoint.creationTimestamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.utils.BetterBlockPos getLocation() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.api.cache.Waypoint.location
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: "%s %s %s"
        // Вызовы методов: baritone.api.utils.BetterBlockPos.from, baritone.api.utils.BetterBlockPos.toString, java.util.Date.<init>, java.util.Date.toString, java.lang.String.format
        // Доступ к полям: baritone.api.cache.Waypoint.name, baritone.api.cache.Waypoint.location, baritone.api.cache.Waypoint.creationTimestamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getCreationTimestamp() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.api.cache.Waypoint.creationTimestamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public Waypoint(java.lang.String arg0, baritone.api.cache.IWaypoint$Tag arg1, baritone.api.utils.BetterBlockPos arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.System.currentTimeMillis, baritone.api.cache.Waypoint.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.hashCode, baritone.api.cache.IWaypoint$Tag.hashCode, baritone.api.utils.BetterBlockPos.hashCode, java.lang.Long.hashCode
        // Доступ к полям: baritone.api.cache.Waypoint.name, baritone.api.cache.Waypoint.tag, baritone.api.cache.Waypoint.location, baritone.api.cache.Waypoint.creationTimestamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public baritone.api.cache.IWaypoint$Tag getTag() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.api.cache.Waypoint.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
