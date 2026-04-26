package baritone.utils.schematic.format.defaults;

// Декомпилировано с демаппингом из: baritone/utils/schematic/format/defaults/LitematicaSchematic.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class LitematicaSchematic extends baritone.utils.schematic.StaticSchematic {

    // ========== ПОЛЯ ==========
    private final switch.adv offsetMinCorner;
    private final switch.FM nbt;

    // ========== МЕТОДЫ ==========

    public switch.adv getOffsetMinCorner() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.utils.schematic.format.defaults.LitematicaSchematic.offsetMinCorner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getZ() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.utils.schematic.format.defaults.LitematicaSchematic.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public LitematicaSchematic(switch.FM arg0, boolean arg1) {
        // Байткод инструкций: 91
        // Строковые константы: "x", "y", "z" и еще 15
        // Вызовы методов: baritone.utils.schematic.StaticSchematic.<init>, baritone.utils.schematic.format.defaults.LitematicaSchematic.getMinOfSchematic, switch.adv.<init>, switch.FM.try, switch.FM.transient и другие...
        // Доступ к полям: baritone.utils.schematic.format.defaults.LitematicaSchematic.nbt, baritone.utils.schematic.format.defaults.LitematicaSchematic.offsetMinCorner, baritone.utils.schematic.format.defaults.LitematicaSchematic.y, baritone.utils.schematic.format.defaults.LitematicaSchematic.x, baritone.utils.schematic.format.defaults.LitematicaSchematic.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String[] getRegions(switch.FM arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Regions"
        // Вызовы методов: switch.FM.try, switch.FM.class, java.util.Set.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static switch.sP setPropertyValue(switch.sP arg0, switch.Io arg1, java.lang.String arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: switch.Io.volatile, java.util.Optional.isPresent, java.util.Optional.get, switch.sP.class, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int getBitsPerBlock(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 2.0, 2.0
        // Вызовы методов: java.lang.Math.log, java.lang.Math.ceil, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getMinOfSchematic(java.lang.String arg0) {
        // Байткод инструкций: 32
        // Числовые константы: 2147483647
        // Вызовы методов: baritone.utils.schematic.format.defaults.LitematicaSchematic.getRegions, baritone.utils.schematic.format.defaults.LitematicaSchematic.getMinOfSubregion, java.lang.Math.min
        // Доступ к полям: baritone.utils.schematic.format.defaults.LitematicaSchematic.nbt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public baritone.utils.schematic.format.defaults.LitematicaSchematic getCopy(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.utils.schematic.format.defaults.LitematicaSchematic.<init>
        // Доступ к полям: baritone.utils.schematic.format.defaults.LitematicaSchematic.nbt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void fillInSchematic() {
        // Байткод инструкций: 62
        // Строковые константы: "Regions", "BlockStatePalette"
        // Вызовы методов: baritone.utils.schematic.format.defaults.LitematicaSchematic.getRegions, switch.FM.try, switch.FM.float, baritone.utils.schematic.format.defaults.LitematicaSchematic.getBlockList, switch.CS.size и другие...
        // Доступ к полям: baritone.utils.schematic.format.defaults.LitematicaSchematic.nbt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getY() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.utils.schematic.format.defaults.LitematicaSchematic.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDirect(int arg0, int arg1, int arg2, switch.sP arg3) {
        // Байткод инструкций: 10
        // Доступ к полям: baritone.utils.schematic.format.defaults.LitematicaSchematic.states
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeSubregionIntoSchematic(switch.FM arg0, java.lang.String arg1, switch.sP[] arg2, baritone.utils.schematic.format.defaults.LitematicaSchematic$LitematicaBitArray arg3) {
        // Байткод инструкций: 93
        // Строковые константы: "x", "y", "z"
        // Вызовы методов: baritone.utils.schematic.format.defaults.LitematicaSchematic.getMinOfSubregion, switch.adv.<init>, baritone.utils.schematic.format.defaults.LitematicaSchematic.inSubregion, switch.adv.getX, switch.adv.getZ и другие...
        // Доступ к полям: baritone.utils.schematic.format.defaults.LitematicaSchematic.y, baritone.utils.schematic.format.defaults.LitematicaSchematic.z, baritone.utils.schematic.format.defaults.LitematicaSchematic.x, baritone.utils.schematic.format.defaults.LitematicaSchematic.states, baritone.utils.schematic.format.defaults.LitematicaSchematic.offsetMinCorner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long getVolume(switch.FM arg0, java.lang.String arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "Regions", "Size", "x" и еще 6
        // Вызовы методов: switch.FM.try, switch.FM.transient, java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long[] getBlockStates(switch.FM arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Строковые константы: "Regions", "BlockStates"
        // Вызовы методов: switch.FM.try, switch.FM.catch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static switch.sP[] getBlockList(switch.CS arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "Name", "Properties"
        // Вызовы методов: switch.CS.size, switch.CS.protected, switch.FM.default, switch.Me.<init>, switch.adI.volatile
        // Доступ к полям: switch.adL.mQ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static switch.sP getBlockState(switch.zC arg0, switch.FM arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: switch.zC.static, switch.FM.class, java.util.Set.toArray, switch.zC.continue, switch.Lw.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getX() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.utils.schematic.format.defaults.LitematicaSchematic.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getMinOfSubregion(switch.FM arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 30
        // Строковые константы: "Regions", "Position", "Regions" и еще 1
        // Вызовы методов: switch.FM.try, switch.FM.transient, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean inSubregion(switch.FM arg0, java.lang.String arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 48
        // Строковые константы: "Regions", "Size", "x" и еще 6
        // Вызовы методов: switch.FM.try, switch.FM.transient, java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
