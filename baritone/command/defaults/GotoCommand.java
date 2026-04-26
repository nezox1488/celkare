package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/GotoCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class GotoCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 50
        // Строковые константы: "Идем к: %s"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.peekDatatypeOrNull, baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.IBaritone.getPlayerContext, baritone.api.utils.IPlayerContext.playerFeet, baritone.api.command.argument.IArgConsumer.getDatatypePost
        // Доступ к полям: baritone.api.command.datatypes.RelativeCoordinate.INSTANCE, baritone.command.defaults.GotoCommand.baritone, baritone.api.command.datatypes.RelativeGoal.INSTANCE, baritone.api.command.datatypes.ForBlockOptionalMeta.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hiddenFromHelp() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.tabCompleteDatatype
        // Доступ к полям: baritone.api.command.datatypes.BlockById.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 40
        // Строковые константы: "Команда "goto" указывает Barit...", "", "Везде, где ожидаются координат..." и еще 6
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected GotoCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "goto"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Идти к координатам или блоку"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
