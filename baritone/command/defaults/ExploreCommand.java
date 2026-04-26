package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/ExploreCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class ExploreCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public ExploreCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "explore"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 24
        // Строковые константы: "Tell Baritone to explore rando...", "", "Usage:" и еще 2
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.hasAtMost, baritone.api.command.argument.IArgConsumer.tabCompleteDatatype, java.util.stream.Stream.empty
        // Доступ к полям: baritone.api.command.datatypes.RelativeGoalXZ.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Explore things"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 52
        // Строковые константы: "Exploring from %s"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.hasAny, baritone.api.command.argument.IArgConsumer.requireExactly, baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.utils.IPlayerContext.playerFeet, baritone.api.command.argument.IArgConsumer.getDatatypePost и другие...
        // Доступ к полям: baritone.api.command.datatypes.RelativeGoalXZ.INSTANCE, baritone.command.defaults.ExploreCommand.ctx, baritone.command.defaults.ExploreCommand.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
