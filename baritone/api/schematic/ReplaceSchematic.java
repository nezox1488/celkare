package baritone.api.schematic;

// Декомпилировано с демаппингом из: baritone/api/schematic/ReplaceSchematic.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class ReplaceSchematic extends baritone.api.schematic.MaskSchematic {

    // ========== ПОЛЯ ==========
    private final baritone.api.utils.BlockOptionalMetaLookup filter;
    private final java.lang.Boolean[][][] cache;

    // ========== МЕТОДЫ ==========

    public ReplaceSchematic(baritone.api.schematic.ISchematic arg0, baritone.api.utils.BlockOptionalMetaLookup arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: baritone.api.schematic.MaskSchematic.<init>, baritone.api.schematic.ReplaceSchematic.widthX, baritone.api.schematic.ReplaceSchematic.heightY, baritone.api.schematic.ReplaceSchematic.lengthZ
        // Доступ к полям: baritone.api.schematic.ReplaceSchematic.filter, baritone.api.schematic.ReplaceSchematic.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 49
        // Доступ к полям: baritone.api.schematic.ReplaceSchematic.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean partOfMask(int arg0, int arg1, int arg2, switch.sP arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: baritone.api.utils.BlockOptionalMetaLookup.has, java.lang.Boolean.valueOf, java.lang.Boolean.booleanValue
        // Доступ к полям: baritone.api.schematic.ReplaceSchematic.cache, baritone.api.schematic.ReplaceSchematic.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
