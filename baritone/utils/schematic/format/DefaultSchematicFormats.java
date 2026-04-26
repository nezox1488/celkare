package baritone.utils.schematic.format;

// Декомпилировано с демаппингом из: baritone/utils/schematic/format/DefaultSchematicFormats.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract enum DefaultSchematicFormats extends java.lang.Enum implements baritone.api.schematic.format.ISchematicFormat {

    // ========== ПОЛЯ ==========
    private static final baritone.utils.schematic.format.DefaultSchematicFormats[] $VALUES;
    public static final baritone.utils.schematic.format.DefaultSchematicFormats SPONGE;
    public static final baritone.utils.schematic.format.DefaultSchematicFormats MCEDIT;
    private final java.lang.String extension;
    public static final baritone.utils.schematic.format.DefaultSchematicFormats LITEMATICA;

    // ========== МЕТОДЫ ==========

    public static baritone.utils.schematic.format.DefaultSchematicFormats[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lbaritone.utils.schematic.format.DefaultSchematicFormats;.clone
        // Доступ к полям: baritone.utils.schematic.format.DefaultSchematicFormats.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    DefaultSchematicFormats(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: baritone.utils.schematic.format.DefaultSchematicFormats.extension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static baritone.utils.schematic.format.DefaultSchematicFormats[] $values() {
        // Байткод инструкций: 15
        // Доступ к полям: baritone.utils.schematic.format.DefaultSchematicFormats.MCEDIT, baritone.utils.schematic.format.DefaultSchematicFormats.SPONGE, baritone.utils.schematic.format.DefaultSchematicFormats.LITEMATICA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFileType(java.io.File arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.File.getAbsolutePath, org.apache.commons.io.FilenameUtils.getExtension, java.lang.String.equalsIgnoreCase
        // Доступ к полям: baritone.utils.schematic.format.DefaultSchematicFormats.extension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static baritone.utils.schematic.format.DefaultSchematicFormats valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
