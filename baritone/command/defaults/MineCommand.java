package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/MineCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class MineCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public boolean hiddenFromHelp() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.tabCompleteDatatype
        // Доступ к полям: baritone.api.command.datatypes.BlockById.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 28
        // Строковые константы: "Команда "mine" позволяет указа...", "", "Указанные блоки могут быть руд..." и еще 3
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public MineCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "mine"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 54
        // Строковые константы: "Копаем %s"
        // Вызовы методов: java.lang.Integer.valueOf, baritone.api.command.argument.IArgConsumer.getAsOrDefault, java.lang.Integer.intValue, baritone.api.command.argument.IArgConsumer.requireMin, java.util.ArrayList.<init> и другие...
        // Доступ к полям: baritone.api.command.datatypes.ForBlockOptionalMeta.INSTANCE, baritone.cache.WorldScanner.INSTANCE, baritone.command.defaults.MineCommand.ctx, baritone.command.defaults.MineCommand.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Копает выбранные блоки"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
