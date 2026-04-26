package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/ForceCancelCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class ForceCancelCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.util.List getLongDesc() {
        // Байткод инструкций: 20
        // Строковые константы: "Как cancel, но более с большой...", "", "Использование:" и еще 1
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Принудительно отменяет все про..."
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
        // Байткод инструкций: 16
        // Строковые константы: "Принудительно отменены все про..."
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.IBaritone.getPathingBehavior, baritone.api.behavior.IPathingBehavior.cancelEverything, baritone.api.behavior.IPathingBehavior.forceCancel, baritone.command.defaults.ForceCancelCommand.logDirect
        // Доступ к полям: baritone.command.defaults.ForceCancelCommand.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ForceCancelCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "forcecancel"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
