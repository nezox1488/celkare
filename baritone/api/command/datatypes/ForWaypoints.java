package baritone.api.command.datatypes;

// Декомпилировано с демаппингом из: baritone/api/command/datatypes/ForWaypoints.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final enum ForWaypoints extends java.lang.Enum implements baritone.api.command.datatypes.IDatatypeFor {

    // ========== ПОЛЯ ==========
    private static final baritone.api.command.datatypes.ForWaypoints[] $VALUES;
    public static final baritone.api.command.datatypes.ForWaypoints INSTANCE;

    // ========== МЕТОДЫ ==========

    public java.util.stream.Stream tabComplete(baritone.api.command.datatypes.IDatatypeContext arg0) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 16
        // Вызовы методов: baritone.api.command.helpers.TabCompleteHelper.<init>, baritone.api.command.datatypes.IDatatypeContext.getBaritone, baritone.api.command.datatypes.ForWaypoints.getWaypointNames, baritone.api.command.helpers.TabCompleteHelper.append, baritone.api.command.helpers.TabCompleteHelper.sortAlphabetically
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static baritone.api.cache.IWaypoint[] lambda$getWaypointsByName$5(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.command.datatypes.ForWaypoints valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$getWaypointsByName$4(java.lang.String arg0, baritone.api.cache.IWaypoint arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.cache.IWaypoint.getName, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static baritone.api.command.datatypes.ForWaypoints[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lbaritone.api.command.datatypes.ForWaypoints;.clone
        // Доступ к полям: baritone.api.command.datatypes.ForWaypoints.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static baritone.api.cache.IWaypoint[] lambda$getWaypointsByTag$3(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.cache.IWaypoint[] get(baritone.api.command.datatypes.IDatatypeContext arg0) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 21
        // Вызовы методов: baritone.api.command.datatypes.IDatatypeContext.getConsumer, baritone.api.command.argument.IArgConsumer.getString, baritone.api.cache.IWaypoint$Tag.getByName, baritone.api.command.datatypes.IDatatypeContext.getBaritone, baritone.api.command.datatypes.ForWaypoints.getWaypointsByName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$getWaypointNames$1(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String[] lambda$getWaypointNames$2(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] getWaypointNames(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.command.datatypes.ForWaypoints.getWaypoints, java.util.stream.Stream.of, java.util.stream.Stream.map, java.util.stream.Stream.filter, java.util.stream.Stream.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static baritone.api.command.datatypes.ForWaypoints[] $values() {
        // Байткод инструкций: 7
        // Доступ к полям: baritone.api.command.datatypes.ForWaypoints.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.cache.IWaypointCollection waypoints(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.IBaritone.getWorldProvider, baritone.api.cache.IWorldProvider.getCurrentWorld, baritone.api.cache.IWorldData.getWaypoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.cache.IWaypoint[] getWaypointsByTag(baritone.api.IBaritone arg0, baritone.api.cache.IWaypoint$Tag arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: baritone.api.command.datatypes.ForWaypoints.waypoints, baritone.api.cache.IWaypointCollection.getByTag, java.util.Set.stream, java.util.Comparator.comparingLong, java.util.Comparator.reversed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(baritone.api.command.datatypes.IDatatypeContext arg0) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.api.command.datatypes.ForWaypoints.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.cache.IWaypoint[] getWaypoints(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.api.command.datatypes.ForWaypoints.waypoints, baritone.api.cache.IWaypointCollection.getAllWaypoints, java.util.Set.stream, java.util.Comparator.comparingLong, java.util.Comparator.reversed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.cache.IWaypoint[] getWaypointsByName(baritone.api.IBaritone arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.api.command.datatypes.ForWaypoints.getWaypoints, java.util.stream.Stream.of, java.util.stream.Stream.filter, java.util.stream.Stream.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ForWaypoints(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static baritone.api.cache.IWaypoint[] lambda$getWaypoints$0(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
