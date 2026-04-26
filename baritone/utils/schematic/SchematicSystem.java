package baritone.utils.schematic;

// Декомпилировано с демаппингом из: baritone/utils/schematic/SchematicSystem.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final enum SchematicSystem extends java.lang.Enum implements baritone.api.schematic.ISchematicSystem {

    // ========== ПОЛЯ ==========
    private final baritone.api.command.registry.Registry registry;
    public static final baritone.utils.schematic.SchematicSystem INSTANCE;
    private static final baritone.utils.schematic.SchematicSystem[] $VALUES;

    // ========== МЕТОДЫ ==========

    private SchematicSystem(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Enum.<init>, baritone.api.command.registry.Registry.<init>, baritone.utils.schematic.format.DefaultSchematicFormats.values, java.util.Arrays.stream, java.util.Objects.requireNonNull
        // Доступ к полям: baritone.utils.schematic.SchematicSystem.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean lambda$getByFile$0(java.io.File arg0, baritone.api.schematic.format.ISchematicFormat arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.api.schematic.format.ISchematicFormat.isFileType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.api.command.registry.Registry getRegistry() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.utils.schematic.SchematicSystem.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional getByFile(java.io.File arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.api.command.registry.Registry.stream, java.util.stream.Stream.filter, java.util.stream.Stream.findFirst
        // Доступ к полям: baritone.utils.schematic.SchematicSystem.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.utils.schematic.SchematicSystem valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.utils.schematic.SchematicSystem[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lbaritone.utils.schematic.SchematicSystem;.clone
        // Доступ к полям: baritone.utils.schematic.SchematicSystem.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static baritone.utils.schematic.SchematicSystem[] $values() {
        // Байткод инструкций: 7
        // Доступ к полям: baritone.utils.schematic.SchematicSystem.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
