package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/ETACommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class ETACommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.util.List getLongDesc() {
        // Байткод инструкций: 32
        // Строковые константы: "The ETA command provides infor...", "and the goal", "" и еще 4
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 72
        // Строковые константы: "No process in control", "Next segment: %.1fs (%.0f tick..."
        // Числовые константы: NaN, NaN, 20.0, 20.0
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.IBaritone.getPathingControlManager, baritone.api.pathing.calc.IPathingControlManager.mostRecentInControl, java.util.Optional.orElse, baritone.api.command.exception.CommandInvalidStateException.<init> и другие...
        // Доступ к полям: baritone.command.defaults.ETACommand.baritone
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

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "View the current ETA"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ETACommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "eta"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
