package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/PathCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class PathCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Двигаться к цели (Goal)"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.stream.Stream.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public PathCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "path"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hiddenFromHelp() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 20
        // Строковые константы: "Команда "path" указывает Barit...", "", "Использование:" и еще 1
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 18
        // Строковые константы: "Прокладывание пути..."
        // Вызовы методов: baritone.api.IBaritone.getCustomGoalProcess, baritone.api.command.argument.IArgConsumer.requireMax, baritone.cache.WorldScanner.repack, baritone.api.process.ICustomGoalProcess.path, baritone.command.defaults.PathCommand.logDirect
        // Доступ к полям: baritone.command.defaults.PathCommand.baritone, baritone.cache.WorldScanner.INSTANCE, baritone.command.defaults.PathCommand.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
