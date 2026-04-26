package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/RepackCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class RepackCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public RepackCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "repack", "rescan"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 20
        // Строковые константы: "Repack chunks around you. This...", "", "Usage:" и еще 1
        // Вызовы методов: java.util.Arrays.asList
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

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Re-cache chunks"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 18
        // Строковые константы: "Queued %d chunks for repacking"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.cache.WorldScanner.repack, java.lang.Integer.valueOf, java.lang.String.format, baritone.command.defaults.RepackCommand.logDirect
        // Доступ к полям: baritone.cache.WorldScanner.INSTANCE, baritone.command.defaults.RepackCommand.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
