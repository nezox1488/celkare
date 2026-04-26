package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/AxisCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class AxisCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.util.List getLongDesc() {
        // Байткод инструкций: 20
        // Строковые константы: "The axis command sets a goal t...", "", "Usage:" и еще 1
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Set a goal to the axes"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public AxisCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "axis", "highway"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 24
        // Строковые константы: "Goal: %s"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.pathing.goals.GoalAxis.<init>, baritone.api.IBaritone.getCustomGoalProcess, baritone.api.process.ICustomGoalProcess.setGoal, java.lang.Object.toString
        // Доступ к полям: baritone.command.defaults.AxisCommand.baritone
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

}
