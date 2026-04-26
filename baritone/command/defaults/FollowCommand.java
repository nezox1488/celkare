package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/FollowCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class FollowCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 49
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.hasExactlyOne, baritone.api.command.helpers.TabCompleteHelper.<init>, baritone.api.command.helpers.TabCompleteHelper.append, baritone.api.command.argument.IArgConsumer.getString, baritone.api.command.helpers.TabCompleteHelper.filterPrefix
        // Доступ к полям: baritone.command.defaults.FollowCommand$FollowList.datatype
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public FollowCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "follow"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean lambda$execute$0(switch.yL arg0, switch.XP arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: switch.yL.mz, java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Преследовать какое либо сущест..."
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

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 144
        // Строковые константы: "Преследуем всех %s", "Преследуем этих существ:", "Приследуем этот тип существ:"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMin, java.util.ArrayList.<init>, baritone.api.command.argument.IArgConsumer.hasExactlyOne, baritone.api.IBaritone.getFollowProcess, baritone.api.command.argument.IArgConsumer.getEnum и другие...
        // Доступ к полям: baritone.command.defaults.FollowCommand.baritone, baritone.command.defaults.FollowCommand$FollowGroup.filter, baritone.command.defaults.FollowCommand$FollowList.datatype, java.util.Locale.US, switch.adL.Vr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 32
        // Строковые константы: "Команда "follow" указывает Bar...", "", "Использвание:" и еще 4
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$execute$1(java.util.List arg0, switch.yL arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.stream, java.util.stream.Stream.anyMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
