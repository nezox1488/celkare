package baritone.api.command;

// Декомпилировано с демаппингом из: baritone/api/command/DelayedCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract class DelayedCommand extends baritone.api.command.Command {

    // ========== ПОЛЯ ==========
    private java.time.Duration durationBetweenExecute;
    private long lastExecutionTime;

    // ========== МЕТОДЫ ==========

    public java.time.Duration getDurationBetweenExecute() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.api.command.DelayedCommand.durationBetweenExecute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getTimeRemaining() {
        // Байткод инструкций: 34
        // Строковые константы: "%.1f секунд"
        // Числовые константы: 1000, 1000.0, 1000
        // Вызовы методов: java.time.Duration.toMillis, java.lang.System.currentTimeMillis, java.lang.Float.valueOf, java.lang.String.format
        // Доступ к полям: baritone.api.command.DelayedCommand.durationBetweenExecute, baritone.api.command.DelayedCommand.lastExecutionTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getLastExecutionTime() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.api.command.DelayedCommand.lastExecutionTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.System.currentTimeMillis
        // Доступ к полям: baritone.api.command.DelayedCommand.lastExecutionTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.command.exception.CommandException executeTest() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.System.currentTimeMillis, java.time.Duration.toMillis, baritone.api.command.DelayedCommand.getTimeRemaining, baritone.api.command.exception.CommandDelayException.<init>
        // Доступ к полям: baritone.api.command.DelayedCommand.lastExecutionTime, baritone.api.command.DelayedCommand.durationBetweenExecute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public DelayedCommand(baritone.api.IBaritone arg0, java.time.Duration arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.api.command.Command.<init>
        // Доступ к полям: baritone.api.command.DelayedCommand.durationBetweenExecute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
