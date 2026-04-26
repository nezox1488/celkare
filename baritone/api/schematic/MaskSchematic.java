package baritone.api.schematic;

// Декомпилировано с демаппингом из: baritone/api/schematic/MaskSchematic.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract class MaskSchematic extends baritone.api.schematic.AbstractSchematic {

    // ========== ПОЛЯ ==========
    private final baritone.api.schematic.ISchematic schematic;

    // ========== МЕТОДЫ ==========

    protected abstract boolean partOfMask(int arg0, int arg1, int arg2, switch.sP arg3);

    public boolean inSchematic(int arg0, int arg1, int arg2, switch.sP arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: baritone.api.schematic.ISchematic.inSchematic, baritone.api.schematic.MaskSchematic.partOfMask
        // Доступ к полям: baritone.api.schematic.MaskSchematic.schematic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public switch.sP desiredState(int arg0, int arg1, int arg2, switch.sP arg3, java.util.List arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.api.schematic.ISchematic.desiredState
        // Доступ к полям: baritone.api.schematic.MaskSchematic.schematic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public MaskSchematic(baritone.api.schematic.ISchematic arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.api.schematic.ISchematic.widthX, baritone.api.schematic.ISchematic.heightY, baritone.api.schematic.ISchematic.lengthZ, baritone.api.schematic.AbstractSchematic.<init>
        // Доступ к полям: baritone.api.schematic.MaskSchematic.schematic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
