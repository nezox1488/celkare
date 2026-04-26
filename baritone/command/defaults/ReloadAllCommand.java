package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/ReloadAllCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class ReloadAllCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Reloads Baritone's cache for t..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 12
        // Строковые константы: "Reloaded"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.utils.IPlayerContext.worldData, baritone.api.cache.IWorldData.getCachedWorld, baritone.api.cache.ICachedWorld.reloadAllFromDisk, baritone.command.defaults.ReloadAllCommand.logDirect
        // Доступ к полям: baritone.command.defaults.ReloadAllCommand.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 20
        // Строковые константы: "The reloadall command reloads ...", "", "Usage:" и еще 1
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

    public ReloadAllCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "reloadall"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
