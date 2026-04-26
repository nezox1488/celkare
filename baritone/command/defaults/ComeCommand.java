package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/ComeCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class ComeCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 27
        // Строковые константы: "render view entity is null", "Coming"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, switch.vm.Ar, baritone.api.command.exception.CommandInvalidStateException.<init>, baritone.api.IBaritone.getCustomGoalProcess, switch.yL.FR
        // Доступ к полям: baritone.command.defaults.ComeCommand.mc, baritone.command.defaults.ComeCommand.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Start heading towards your cam..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.stream.Stream.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 28
        // Строковые константы: "The come command tells Bariton...", "", "This can be useful in hacked c..." и еще 3
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ComeCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "come"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
