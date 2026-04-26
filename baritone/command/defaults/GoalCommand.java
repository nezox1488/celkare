package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/GoalCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class GoalCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Устанавливает или убирает путь..."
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

    public java.util.List getLongDesc() {
        // Байткод инструкций: 44
        // Строковые константы: "Команда "goal" позволяет устан...", "", "Везде, где ожидаются координат..." и еще 7
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 75
        // Строковые константы: "reset", "clear", "none" и еще 3
        // Вызовы методов: baritone.api.IBaritone.getCustomGoalProcess, baritone.api.command.argument.IArgConsumer.hasAny, java.util.Arrays.asList, baritone.api.command.argument.IArgConsumer.peekString, java.util.List.contains и другие...
        // Доступ к полям: baritone.command.defaults.GoalCommand.baritone, baritone.api.command.datatypes.RelativeGoal.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 69
        // Строковые константы: "reset", "clear", "none" и еще 2
        // Вызовы методов: baritone.api.command.helpers.TabCompleteHelper.<init>, baritone.api.command.argument.IArgConsumer.hasExactlyOne, baritone.api.command.helpers.TabCompleteHelper.append, baritone.api.command.argument.IArgConsumer.hasAtMost, baritone.api.command.argument.IArgConsumer.has и другие...
        // Доступ к полям: baritone.api.command.datatypes.RelativeCoordinate.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public GoalCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "goal"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
