package baritone.api.schematic;

// Декомпилировано с демаппингом из: baritone/api/schematic/CompositeSchematic.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class CompositeSchematic extends baritone.api.schematic.AbstractSchematic {

    // ========== ПОЛЯ ==========
    private baritone.api.schematic.CompositeSchematicEntry[] schematicArr;
    private final java.util.List schematics;

    // ========== МЕТОДЫ ==========

    public CompositeSchematic(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: baritone.api.schematic.AbstractSchematic.<init>, java.util.ArrayList.<init>, baritone.api.schematic.CompositeSchematic.recalcArr
        // Доступ к полям: baritone.api.schematic.CompositeSchematic.schematics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public switch.sP desiredState(int arg0, int arg1, int arg2, switch.sP arg3, java.util.List arg4) {
        // Байткод инструкций: 33
        // Строковые константы: "couldn't find schematic for th..."
        // Вызовы методов: baritone.api.schematic.CompositeSchematic.getSchematic, java.lang.IllegalStateException.<init>, baritone.api.schematic.ISchematic.desiredState
        // Доступ к полям: baritone.api.schematic.CompositeSchematicEntry.schematic, baritone.api.schematic.CompositeSchematicEntry.x, baritone.api.schematic.CompositeSchematicEntry.y, baritone.api.schematic.CompositeSchematicEntry.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private baritone.api.schematic.CompositeSchematicEntry getSchematic(int arg0, int arg1, int arg2, switch.sP arg3) {
        // Байткод инструкций: 53
        // Вызовы методов: baritone.api.schematic.ISchematic.inSchematic и другие...
        // Доступ к полям: baritone.api.schematic.CompositeSchematic.schematicArr, baritone.api.schematic.CompositeSchematicEntry.x, baritone.api.schematic.CompositeSchematicEntry.y, baritone.api.schematic.CompositeSchematicEntry.z, baritone.api.schematic.CompositeSchematicEntry.schematic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(baritone.api.schematic.ISchematic arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.api.schematic.CompositeSchematicEntry.<init>, java.util.List.add, baritone.api.schematic.CompositeSchematic.recalcArr
        // Доступ к полям: baritone.api.schematic.CompositeSchematic.schematics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void recalcArr() {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.List.toArray, baritone.api.schematic.ISchematic.widthX, java.lang.Math.max, baritone.api.schematic.ISchematic.heightY, baritone.api.schematic.ISchematic.lengthZ и другие...
        // Доступ к полям: baritone.api.schematic.CompositeSchematic.schematics, baritone.api.schematic.CompositeSchematic.schematicArr, baritone.api.schematic.CompositeSchematic.x, baritone.api.schematic.CompositeSchematicEntry.x, baritone.api.schematic.CompositeSchematicEntry.schematic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean inSchematic(int arg0, int arg1, int arg2, switch.sP arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: baritone.api.schematic.CompositeSchematic.getSchematic, baritone.api.schematic.ISchematic.inSchematic
        // Доступ к полям: baritone.api.schematic.CompositeSchematicEntry.schematic, baritone.api.schematic.CompositeSchematicEntry.x, baritone.api.schematic.CompositeSchematicEntry.y, baritone.api.schematic.CompositeSchematicEntry.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void reset() {
        // Байткод инструкций: 23
        // Вызовы методов: baritone.api.schematic.ISchematic.reset
        // Доступ к полям: baritone.api.schematic.CompositeSchematic.schematicArr, baritone.api.schematic.CompositeSchematicEntry.schematic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
