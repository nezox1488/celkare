package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/ExploreFilterCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class ExploreFilterCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Explore chunks from a json"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 36
        // Строковые константы: "Apply an explore filter before...", "", "The JSON file will follow this..." и еще 5
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ExploreFilterCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "explorefilter"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 81
        // Строковые константы: "invert", "either "invert" or nothing", "File not found" и еще 2
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, java.io.File.getAbsoluteFile, java.io.File.getParentFile, baritone.api.command.argument.IArgConsumer.getDatatypePost, baritone.api.command.argument.IArgConsumer.hasAny и другие...
        // Доступ к полям: baritone.api.command.datatypes.RelativeFile.INSTANCE, baritone.command.defaults.ExploreFilterCommand.mc, switch.vm.volatile, baritone.command.defaults.ExploreFilterCommand.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.hasExactlyOne, baritone.api.command.datatypes.RelativeFile.gameDir, baritone.api.command.datatypes.RelativeFile.tabComplete, java.util.stream.Stream.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
