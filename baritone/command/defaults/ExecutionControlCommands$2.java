package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/ExecutionControlCommands$2.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

class ExecutionControlCommands$2 extends baritone.api.command.Command {

    // ========== ПОЛЯ ==========
    final boolean[] val$paused;
    final baritone.command.defaults.ExecutionControlCommands this$0;

    // ========== МЕТОДЫ ==========

    ExecutionControlCommands$2(baritone.command.defaults.ExecutionControlCommands arg0, baritone.api.IBaritone arg1, java.lang.String[] arg2, boolean[] arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.command.Command.<init>
        // Доступ к полям: baritone.command.defaults.ExecutionControlCommands$2.this$0, baritone.command.defaults.ExecutionControlCommands$2.val$paused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 28
        // Строковые константы: "Команда "pause" устанавливает ...", "", "Это можно использовать для при..." и еще 3
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Приостанавливает баритон до те..."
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

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.stream.Stream.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 23
        // Строковые константы: "Уже на паузе", "Paused"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.command.exception.CommandInvalidStateException.<init>, baritone.command.defaults.ExecutionControlCommands$2.logDirect
        // Доступ к полям: baritone.command.defaults.ExecutionControlCommands$2.val$paused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
