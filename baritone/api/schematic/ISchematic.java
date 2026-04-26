package baritone.api.schematic;

// Декомпилировано с демаппингом из: baritone/api/schematic/ISchematic.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface ISchematic {

    // ========== МЕТОДЫ ==========

    public boolean inSchematic(int arg0, int arg1, int arg2, switch.sP arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: baritone.api.schematic.ISchematic.widthX, baritone.api.schematic.ISchematic.heightY, baritone.api.schematic.ISchematic.lengthZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract switch.sP desiredState(int arg0, int arg1, int arg2, switch.sP arg3, java.util.List arg4);

    public abstract int widthX();

    public void reset() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int lengthZ();

    public int size(switch.FV$class arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: switch.FV$class.ordinal, baritone.api.schematic.ISchematic.widthX, baritone.api.schematic.ISchematic.heightY, baritone.api.schematic.ISchematic.lengthZ, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: baritone.api.schematic.ISchematic$1.$SwitchMap$net$minecraft$util$Direction$Axis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract int heightY();

}
