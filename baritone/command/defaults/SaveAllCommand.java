package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/SaveAllCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class SaveAllCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.util.List getLongDesc() {
        // Байткод инструкций: 20
        // Строковые константы: "The saveall command saves Bari...", "", "Usage:" и еще 1
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 12
        // Строковые константы: "Saved"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.utils.IPlayerContext.worldData, baritone.api.cache.IWorldData.getCachedWorld, baritone.api.cache.ICachedWorld.save, baritone.command.defaults.SaveAllCommand.logDirect
        // Доступ к полям: baritone.command.defaults.SaveAllCommand.ctx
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

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Saves Baritone's cache for thi..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public SaveAllCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "saveall"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
