package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/ProcCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class ProcCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.stream.Stream.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ProcCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "proc"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 28
        // Строковые константы: "The proc command provides misc...", "", "You are not expected to unders..." и еще 3
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "View process state information"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 60
        // Строковые константы: "No process in control", "Class: %s\nPriority: %f\nTempora...", "None"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.IBaritone.getPathingControlManager, baritone.api.pathing.calc.IPathingControlManager.mostRecentInControl, java.util.Optional.orElse, baritone.api.command.exception.CommandInvalidStateException.<init> и другие...
        // Доступ к полям: baritone.command.defaults.ProcCommand.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
