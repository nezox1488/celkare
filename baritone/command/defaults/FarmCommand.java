package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/FarmCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class FarmCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.util.List getLongDesc() {
        // Байткод инструкций: 28
        // Строковые константы: "Команда "farm" начинает выращи...", "", "Использование:" и еще 3
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public FarmCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "farm"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Фармит ближайший урожай"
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
        // Байткод инструкций: 65
        // Строковые константы: "Не найдено ни одного вейпоинта", "Найдено несколько вейпоинтов", "Фармимся..."
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.command.argument.IArgConsumer.has, baritone.api.command.argument.IArgConsumer.getAs, java.lang.Integer.intValue, baritone.api.command.argument.IArgConsumer.getDatatypeFor и другие...
        // Доступ к полям: baritone.api.command.datatypes.ForWaypoints.INSTANCE, baritone.command.defaults.FarmCommand.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
