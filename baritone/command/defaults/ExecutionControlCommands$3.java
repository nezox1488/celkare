package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/ExecutionControlCommands$3.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

class ExecutionControlCommands$3 extends baritone.api.command.Command {

    // ========== ПОЛЯ ==========
    final baritone.command.defaults.ExecutionControlCommands this$0;
    final boolean[] val$paused;

    // ========== МЕТОДЫ ==========

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 27
        // Строковые константы: "Не на паузе", "Возобновлено"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.IBaritone.getBuilderProcess, baritone.api.process.IBuilderProcess.resume, baritone.api.command.exception.CommandInvalidStateException.<init>, baritone.command.defaults.ExecutionControlCommands$3.logDirect
        // Доступ к полям: baritone.command.defaults.ExecutionControlCommands$3.baritone, baritone.command.defaults.ExecutionControlCommands$3.val$paused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 20
        // Строковые константы: "Команда "resume" указывает Bar...", "", "Использование:" и еще 1
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Восстанавливает баритон после ..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ExecutionControlCommands$3(baritone.command.defaults.ExecutionControlCommands arg0, baritone.api.IBaritone arg1, java.lang.String[] arg2, boolean[] arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.command.Command.<init>
        // Доступ к полям: baritone.command.defaults.ExecutionControlCommands$3.this$0, baritone.command.defaults.ExecutionControlCommands$3.val$paused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hiddenFromHelp() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.stream.Stream.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
