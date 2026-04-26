package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/BlacklistCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class BlacklistCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Blacklist closest block"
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

    public BlacklistCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "blacklist"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 20
        // Строковые константы: "While going to a block this co...", "", "Usage:" и еще 1
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 31
        // Строковые константы: "GetToBlockProcess is not curre...", "Blacklisted closest instances", "No known locations, unable to ..."
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.IBaritone.getGetToBlockProcess, baritone.api.process.IGetToBlockProcess.isActive, baritone.api.command.exception.CommandInvalidStateException.<init>, baritone.api.process.IGetToBlockProcess.blacklistClosest
        // Доступ к полям: baritone.command.defaults.BlacklistCommand.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
