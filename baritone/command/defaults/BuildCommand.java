package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/BuildCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class BuildCommand extends baritone.api.command.Command {

    // ========== ПОЛЯ ==========
    private static final java.io.File schematicsDir;

    // ========== МЕТОДЫ ==========

    public java.util.List getLongDesc() {
        // Байткод инструкций: 24
        // Строковые константы: "Build a schematic from a file.", "", "Usage:" и еще 2
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 22
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.hasExactlyOne, baritone.api.command.datatypes.RelativeFile.tabComplete, baritone.api.command.argument.IArgConsumer.has, baritone.api.command.argument.IArgConsumer.get, baritone.api.command.argument.IArgConsumer.tabCompleteDatatype
        // Доступ к полям: baritone.command.defaults.BuildCommand.schematicsDir, baritone.api.command.datatypes.RelativeBlockPos.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 76
        // Строковые константы: "Couldn't load the schematic. M...", "Successfully loaded schematic ..."
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.getDatatypePost, java.io.File.getAbsoluteFile, java.io.File.getAbsolutePath, org.apache.commons.io.FilenameUtils.getExtension, java.lang.String.isEmpty и другие...
        // Доступ к полям: baritone.api.command.datatypes.RelativeFile.INSTANCE, baritone.command.defaults.BuildCommand.schematicsDir, baritone.api.Settings.schematicFallbackExtension, baritone.api.Settings$Setting.value, baritone.command.defaults.BuildCommand.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Build a schematic"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public BuildCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "build"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
