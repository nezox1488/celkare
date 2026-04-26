package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/ExecutionControlCommands$5.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

class ExecutionControlCommands$5 extends baritone.api.command.Command {

    // ========== ПОЛЯ ==========
    final baritone.command.defaults.ExecutionControlCommands this$0;
    final boolean[] val$paused;

    // ========== МЕТОДЫ ==========

    ExecutionControlCommands$5(baritone.command.defaults.ExecutionControlCommands arg0, baritone.api.IBaritone arg1, java.lang.String[] arg2, boolean[] arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.command.Command.<init>
        // Доступ к полям: baritone.command.defaults.ExecutionControlCommands$5.this$0, baritone.command.defaults.ExecutionControlCommands$5.val$paused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.stream.Stream.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 23
        // Строковые константы: "Отменяем все процессы баритона..."
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.IBaritone.getPathingBehavior, baritone.api.behavior.IPathingBehavior.cancelEverything, baritone.command.defaults.ExecutionControlCommands$5.logDirect
        // Доступ к полям: baritone.command.defaults.ExecutionControlCommands$5.val$paused, baritone.command.defaults.ExecutionControlCommands$5.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 20
        // Строковые константы: "Команда "cancel" отменяет все ...", "", "Использование:" и еще 1
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Отменяет все активные процессы..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hiddenFromHelp() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
