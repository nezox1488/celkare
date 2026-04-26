package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/WaypointCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class WaypointCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Команда для добавления путей"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 35
        // Строковые константы: "add", "remove", "clear" и еще 1
        // Вызовы методов: baritone.api.command.helpers.TabCompleteHelper.<init>, baritone.api.command.argument.IArgConsumer.hasExactlyOne, baritone.api.command.helpers.TabCompleteHelper.append, baritone.api.command.argument.IArgConsumer.getString, baritone.api.command.helpers.TabCompleteHelper.filterPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 90
        // Строковые константы: "add", "remove", "delete" и еще 3
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.getString, java.lang.String.hashCode, java.lang.String.equals, baritone.command.defaults.WaypointCommand$AddWaypointCommand.<init>, baritone.command.defaults.WaypointCommand$RemoveWaypointCommand.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WaypointCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "way", "waypoint", "waypoints"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 52
        // Строковые константы: "", "Добавляет путь к точке в мире", "" и еще 7
        // Вызовы методов: baritone.Baritone.settings, java.util.List.of и другие...
        // Доступ к полям: baritone.api.Settings.prefix, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
