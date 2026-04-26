package baritone.command.manager;

// Декомпилировано с демаппингом из: baritone/command/manager/CommandManager$ExecutionWrapper.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

final class CommandManager$ExecutionWrapper {

    // ========== ПОЛЯ ==========
    private final java.lang.String label;
    private final baritone.api.command.ICommand command;
    private final baritone.command.argument.ArgConsumer args;

    // ========== МЕТОДЫ ==========

    CommandManager$ExecutionWrapper(baritone.api.command.ICommand arg0, java.lang.String arg1, baritone.command.argument.ArgConsumer arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: baritone.command.manager.CommandManager$ExecutionWrapper.command, baritone.command.manager.CommandManager$ExecutionWrapper.label, baritone.command.manager.CommandManager$ExecutionWrapper.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void execute() {
        // Байткод инструкций: 49
        // Вызовы методов: baritone.api.command.ICommand.executeTest, baritone.api.command.ICommand.execute, baritone.command.argument.ArgConsumer.getArgs, baritone.api.command.exception.CommandException.handle, baritone.api.command.exception.CommandUnhandledException.<init>
        // Доступ к полям: baritone.command.manager.CommandManager$ExecutionWrapper.command, baritone.command.manager.CommandManager$ExecutionWrapper.label, baritone.command.manager.CommandManager$ExecutionWrapper.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.stream.Stream tabComplete() {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.api.command.ICommand.tabComplete, java.util.stream.Stream.empty
        // Доступ к полям: baritone.command.manager.CommandManager$ExecutionWrapper.command, baritone.command.manager.CommandManager$ExecutionWrapper.label, baritone.command.manager.CommandManager$ExecutionWrapper.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
