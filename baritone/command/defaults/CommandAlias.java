package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/CommandAlias.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class CommandAlias extends baritone.api.command.Command {

    // ========== ПОЛЯ ==========
    public final java.lang.String target;
    private final java.lang.String shortDesc;

    // ========== МЕТОДЫ ==========

    public CommandAlias(baritone.api.IBaritone arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: baritone.api.command.Command.<init>
        // Доступ к полям: baritone.command.defaults.CommandAlias.shortDesc, baritone.command.defaults.CommandAlias.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CommandAlias(baritone.api.IBaritone arg0, java.util.List arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.List.toArray, baritone.api.command.Command.<init>
        // Доступ к полям: baritone.command.defaults.CommandAlias.shortDesc, baritone.command.defaults.CommandAlias.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "%s %s"
        // Вызовы методов: baritone.api.IBaritone.getCommandManager, baritone.api.command.argument.IArgConsumer.rawRest, java.lang.String.format, baritone.api.command.manager.ICommandManager.tabComplete
        // Доступ к полям: baritone.command.defaults.CommandAlias.baritone, baritone.command.defaults.CommandAlias.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "%s %s"
        // Вызовы методов: baritone.api.IBaritone.getCommandManager, baritone.api.command.argument.IArgConsumer.rawRest, java.lang.String.format, baritone.api.command.manager.ICommandManager.execute
        // Доступ к полям: baritone.command.defaults.CommandAlias.baritone, baritone.command.defaults.CommandAlias.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.command.defaults.CommandAlias.shortDesc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 11
        // Строковые константы: "This command is an alias, for:..."
        // Вызовы методов: java.lang.String.format, java.util.Collections.singletonList
        // Доступ к полям: baritone.command.defaults.CommandAlias.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
