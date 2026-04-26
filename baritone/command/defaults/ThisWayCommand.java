package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/ThisWayCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class ThisWayCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public ThisWayCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "thisway", "forward"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 37
        // Строковые константы: "Goal: %s"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireExactly, baritone.api.utils.IPlayerContext.playerFeetAsVec, baritone.api.utils.IPlayerContext.player, java.lang.Float.floatValue, baritone.api.command.argument.IArgConsumer.getAs
        // Доступ к полям: baritone.command.defaults.ThisWayCommand.ctx, switch.yw.double, baritone.command.defaults.ThisWayCommand.baritone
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

    public java.util.List getLongDesc() {
        // Байткод инструкций: 20
        // Строковые константы: "Creates a GoalXZ some amount o...", "", "Usage:" и еще 1
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Travel in your current directi..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
