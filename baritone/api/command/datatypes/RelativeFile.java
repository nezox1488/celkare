package baritone.api.command.datatypes;

// Декомпилировано с демаппингом из: baritone/api/command/datatypes/RelativeFile.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final enum RelativeFile extends java.lang.Enum implements baritone.api.command.datatypes.IDatatypePost {

    // ========== ПОЛЯ ==========
    public static final baritone.api.command.datatypes.RelativeFile INSTANCE;
    private static final baritone.api.command.datatypes.RelativeFile[] $VALUES;

    // ========== МЕТОДЫ ==========

    private static boolean lambda$tabComplete$2(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Строковые константы: " "
        // Вызовы методов: java.lang.String.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static baritone.api.command.datatypes.RelativeFile[] $values() {
        // Байткод инструкций: 7
        // Доступ к полям: baritone.api.command.datatypes.RelativeFile.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private RelativeFile(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.stream.Stream tabComplete(baritone.api.command.argument.IArgConsumer arg0, java.io.File arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 73
        // Вызовы методов: baritone.api.command.datatypes.RelativeFile.getCanonicalFileUnchecked, baritone.api.command.argument.IArgConsumer.getString, java.nio.file.FileSystems.getDefault, java.nio.file.FileSystem.getPath, java.nio.file.Path.isAbsolute и другие...
        // Доступ к полям: java.io.File.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$tabComplete$0(java.nio.file.Path arg0, java.nio.file.Path arg1, java.io.File arg2) {
        // Байткод инструкций: 22
        // Строковые константы: ""
        // Вызовы методов: java.nio.file.Path.isAbsolute, java.io.File.toPath, java.nio.file.Path.relativize, java.nio.file.Path.toString, java.io.File.isDirectory
        // Доступ к полям: java.io.File.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.command.datatypes.RelativeFile valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object apply(baritone.api.command.datatypes.IDatatypeContext arg0, java.lang.Object arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.api.command.datatypes.RelativeFile.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream tabComplete(baritone.api.command.datatypes.IDatatypeContext arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.stream.Stream.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$tabComplete$1(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.toLowerCase, java.lang.String.startsWith
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.io.File apply(baritone.api.command.datatypes.IDatatypeContext arg0, java.io.File arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 33
        // Строковые константы: "./", "invalid path"
        // Вызовы методов: java.io.File.<init>, java.nio.file.FileSystems.getDefault, baritone.api.command.datatypes.IDatatypeContext.getConsumer, baritone.api.command.argument.IArgConsumer.getString, java.nio.file.FileSystem.getPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.io.File getCanonicalFileUnchecked(java.io.File arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.File.getCanonicalFile, java.io.UncheckedIOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.command.datatypes.RelativeFile[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lbaritone.api.command.datatypes.RelativeFile;.clone
        // Доступ к полям: baritone.api.command.datatypes.RelativeFile.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.File gameDir() {
        // Байткод инструкций: 20
        // Строковые константы: "."
        // Вызовы методов: java.io.File.getAbsoluteFile, java.io.File.getName, java.lang.String.equals, java.io.File.getParentFile
        // Доступ к полям: baritone.api.utils.Helper.HELPER, baritone.api.utils.Helper.mc, switch.vm.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
