package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/SchematicaCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class SchematicaCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.util.List getLongDesc() {
        // Байткод инструкций: 20
        // Строковые константы: "Builds the schematic currently...", "", "Usage:" и еще 1
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public SchematicaCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "schematica"
        // Вызовы методов: baritone.api.command.Command.<init>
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
        // Строковые константы: "Builds the loaded schematic"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.IBaritone.getBuilderProcess, baritone.api.process.IBuilderProcess.buildOpenSchematic
        // Доступ к полям: baritone.command.defaults.SchematicaCommand.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
