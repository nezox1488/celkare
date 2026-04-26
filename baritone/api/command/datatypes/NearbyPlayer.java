package baritone.api.command.datatypes;

// Декомпилировано с демаппингом из: baritone/api/command/datatypes/NearbyPlayer.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final enum NearbyPlayer extends java.lang.Enum implements baritone.api.command.datatypes.IDatatypeFor {

    // ========== ПОЛЯ ==========
    public static final baritone.api.command.datatypes.NearbyPlayer INSTANCE;
    private static final baritone.api.command.datatypes.NearbyPlayer[] $VALUES;

    // ========== МЕТОДЫ ==========

    private static boolean lambda$get$0(java.lang.String arg0, switch.qs arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: switch.qs.Dq, switch.adZ.getString, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(baritone.api.command.datatypes.IDatatypeContext arg0) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.api.command.datatypes.NearbyPlayer.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.command.datatypes.NearbyPlayer[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lbaritone.api.command.datatypes.NearbyPlayer;.clone
        // Доступ к полям: baritone.api.command.datatypes.NearbyPlayer.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public switch.qs get(baritone.api.command.datatypes.IDatatypeContext arg0) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 15
        // Вызовы методов: baritone.api.command.datatypes.IDatatypeContext.getConsumer, baritone.api.command.argument.IArgConsumer.getString, baritone.api.command.datatypes.NearbyPlayer.getPlayers, java.util.List.stream, java.util.stream.Stream.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.command.datatypes.NearbyPlayer valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private NearbyPlayer(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.stream.Stream tabComplete(baritone.api.command.datatypes.IDatatypeContext arg0) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 18
        // Вызовы методов: baritone.api.command.helpers.TabCompleteHelper.<init>, baritone.api.command.datatypes.NearbyPlayer.getPlayers, java.util.List.stream, java.util.stream.Stream.map, baritone.api.command.helpers.TabCompleteHelper.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static baritone.api.command.datatypes.NearbyPlayer[] $values() {
        // Байткод инструкций: 7
        // Доступ к полям: baritone.api.command.datatypes.NearbyPlayer.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List getPlayers(baritone.api.command.datatypes.IDatatypeContext arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.api.command.datatypes.IDatatypeContext.getBaritone, baritone.api.IBaritone.getPlayerContext, baritone.api.utils.IPlayerContext.world, switch.afp.finally
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
