package baritone.process;

// Декомпилировано с демаппингом из: baritone/process/BuilderProcess$BuilderCalculationContext.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class BuilderProcess$BuilderCalculationContext extends baritone.pathing.movement.CalculationContext {

    // ========== ПОЛЯ ==========
    private final int originZ;
    private final baritone.api.schematic.ISchematic schematic;
    private final int originX;
    final baritone.process.BuilderProcess this$0;
    private final java.util.List placeable;
    private final int originY;

    // ========== МЕТОДЫ ==========

    switch.sP getSchematic(int arg0, int arg1, int arg2, switch.sP arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: baritone.api.schematic.ISchematic.inSchematic, baritone.api.schematic.ISchematic.desiredState
        // Доступ к полям: baritone.process.BuilderProcess$BuilderCalculationContext.schematic, baritone.process.BuilderProcess$BuilderCalculationContext.originX, baritone.process.BuilderProcess$BuilderCalculationContext.originY, baritone.process.BuilderProcess$BuilderCalculationContext.originZ, baritone.process.BuilderProcess$BuilderCalculationContext.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public BuilderProcess$BuilderCalculationContext(baritone.process.BuilderProcess arg0) {
        // Байткод инструкций: 42
        // Числовые константы: 10.0
        // Вызовы методов: baritone.process.BuilderProcess.access$000, baritone.pathing.movement.CalculationContext.<init>, baritone.process.BuilderProcess.approxPlaceable, switch.adv.getX, switch.adv.getY
        // Доступ к полям: baritone.process.BuilderProcess$BuilderCalculationContext.this$0, baritone.process.BuilderProcess$BuilderCalculationContext.placeable, baritone.process.BuilderProcess.schematic, baritone.process.BuilderProcess$BuilderCalculationContext.schematic, baritone.process.BuilderProcess.origin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double costOfPlacingAt(int arg0, int arg1, int arg2, switch.sP arg3) {
        // Байткод инструкций: 72
        // Числовые константы: 1000000.0, 2.0, 1000000.0, 3.0, 1000000.0
        // Вызовы методов: baritone.process.BuilderProcess$BuilderCalculationContext.isPossiblyProtected, baritone.utils.pathing.BetterWorldBorder.canPlaceAt, baritone.process.BuilderProcess$BuilderCalculationContext.getSchematic, baritone.Baritone.settings, switch.sP.default и другие...
        // Доступ к полям: baritone.process.BuilderProcess$BuilderCalculationContext.worldBorder, baritone.api.Settings.buildSkipBlocks, baritone.api.Settings$Setting.value, switch.wy.VU, baritone.process.BuilderProcess$BuilderCalculationContext.placeBlockCost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double breakCostMultiplierAt(int arg0, int arg1, int arg2, switch.sP arg3) {
        // Байткод инструкций: 68
        // Числовые константы: 1000000.0
        // Вызовы методов: switch.sP.default, java.util.List.contains, baritone.process.BuilderProcess$BuilderCalculationContext.isPossiblyProtected, baritone.process.BuilderProcess$BuilderCalculationContext.getSchematic, baritone.Baritone.settings и другие...
        // Доступ к полям: baritone.process.BuilderProcess$BuilderCalculationContext.allowBreak, baritone.process.BuilderProcess$BuilderCalculationContext.allowBreakAnyway, baritone.api.Settings.buildSkipBlocks, baritone.api.Settings$Setting.value, switch.wy.VU
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
