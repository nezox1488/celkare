package baritone.api.command;

// Декомпилировано с демаппингом из: baritone/api/command/Command.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract class Command implements baritone.api.command.ICommand {

    // ========== ПОЛЯ ==========
    protected final java.util.List names;
    protected baritone.api.IBaritone baritone;
    protected baritone.api.utils.IPlayerContext ctx;

    // ========== МЕТОДЫ ==========

    public final java.util.List getNames() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.api.command.Command.names
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.exception.CommandException executeTest() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Command(baritone.api.IBaritone arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, java.util.stream.Stream.of, java.util.stream.Stream.map, java.util.stream.Stream.toList, baritone.api.IBaritone.getPlayerContext
        // Доступ к полям: baritone.api.command.Command.names, baritone.api.command.Command.baritone, baritone.api.command.Command.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String lambda$new$0(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.toLowerCase
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
