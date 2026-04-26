package baritone.command.manager;

// Декомпилировано с демаппингом из: baritone/command/manager/CommandManager.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class CommandManager implements baritone.api.command.manager.ICommandManager {

    // ========== ПОЛЯ ==========
    private final baritone.api.command.registry.Registry registry;
    private final baritone.Baritone baritone;

    // ========== МЕТОДЫ ==========

    public baritone.api.command.ICommand getCommand(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, baritone.api.command.ICommand.getNames, java.lang.String.toLowerCase
        // Доступ к полям: baritone.command.manager.CommandManager.registry, baritone.api.command.registry.Registry.entries, java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.registry.Registry getRegistry() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.command.manager.CommandManager.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public CommandManager(baritone.Baritone arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, baritone.api.command.registry.Registry.<init>, baritone.command.defaults.DefaultCommands.createAll, java.util.Objects.requireNonNull, java.util.List.forEach
        // Доступ к полям: baritone.command.manager.CommandManager.registry, baritone.command.manager.CommandManager.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean execute(switch.CD arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: baritone.command.manager.CommandManager.from, baritone.command.manager.CommandManager$ExecutionWrapper.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static switch.CD expand(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "\s"
        // Вызовы методов: java.lang.String.split, java.lang.String.length, java.lang.String.substring, baritone.command.argument.CommandArguments.from, switch.CD.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.IBaritone getBaritone() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.command.manager.CommandManager.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static switch.CD expand(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.command.manager.CommandManager.expand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream tabComplete(switch.CD arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: baritone.command.manager.CommandManager.from, java.util.stream.Stream.empty, baritone.command.manager.CommandManager$ExecutionWrapper.tabComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: baritone.command.manager.CommandManager.expand, switch.CD.volatile, switch.CD.class, java.util.List.isEmpty, baritone.api.command.helpers.TabCompleteHelper.<init>
        // Доступ к полям: baritone.command.manager.CommandManager.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean execute(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.manager.CommandManager.expand, baritone.command.manager.CommandManager.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private baritone.command.manager.CommandManager$ExecutionWrapper from(switch.CD arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: switch.CD.volatile, switch.CD.class, baritone.command.argument.ArgConsumer.<init>, baritone.command.manager.CommandManager.getCommand, baritone.command.manager.CommandManager$ExecutionWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
