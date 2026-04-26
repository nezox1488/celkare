package baritone.pathing.movement;

// Декомпилировано с демаппингом из: baritone/pathing/movement/CalculationContext.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class CalculationContext {

    // ========== ПОЛЯ ==========
    public double backtrackCostFavoringCoefficient;
    public final int maxFallHeightNoWater;
    public final baritone.utils.BlockStateInterface bsi;
    public final baritone.api.IBaritone baritone;
    public final java.util.List allowBreakAnyway;
    public final baritone.utils.pathing.BetterWorldBorder worldBorder;
    public final baritone.cache.WorldData worldData;
    public final double walkOnWaterOnePenalty;
    public final switch.afp world;
    public final boolean allowDiagonalAscend;
    public final boolean assumeWalkOnWater;
    public final boolean allowDownward;
    public final boolean allowParkourAscend;
    public final baritone.pathing.precompute.PrecomputedData precomputedData;
    public final double breakBlockAdditionalCost;
    public final boolean safeForThreadedUse;
    public final boolean allowJumpAt256;
    public final boolean allowParkour;
    public final boolean allowBreak;
    public final boolean allowParkourPlace;
    private static final switch.VB STACK_BUCKET_WATER;
    public final int frostWalker;
    public final boolean canSprint;
    public final boolean hasWaterBucket;
    public final int maxFallHeightBucket;
    public final double waterWalkSpeed;
    public final baritone.utils.ToolSet toolSet;
    public final boolean allowDiagonalDescend;
    public final boolean hasThrowaway;
    protected final double placeBlockCost;
    public double jumpPenalty;

    // ========== МЕТОДЫ ==========

    public boolean isLoaded(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.utils.BlockStateInterface.isLoaded
        // Доступ к полям: baritone.pathing.movement.CalculationContext.bsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double placeBucketCost() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.movement.CalculationContext.placeBlockCost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public switch.sP get(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.utils.BlockStateInterface.get0
        // Доступ к полям: baritone.pathing.movement.CalculationContext.bsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final baritone.api.IBaritone getBaritone() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.movement.CalculationContext.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public CalculationContext(baritone.api.IBaritone arg0, boolean arg1) {
        // Байткод инструкций: 271
        // Числовые константы: 3.0, 9.09090909090909, 4.63284688441047
        // Вызовы методов: java.lang.Object.<init>, baritone.pathing.precompute.PrecomputedData.<init>, baritone.api.IBaritone.getPlayerContext, baritone.api.utils.IPlayerContext.player, baritone.api.utils.IPlayerContext.world и другие...
        // Доступ к полям: baritone.pathing.movement.CalculationContext.precomputedData, baritone.pathing.movement.CalculationContext.safeForThreadedUse, baritone.pathing.movement.CalculationContext.baritone, baritone.pathing.movement.CalculationContext.world, baritone.pathing.movement.CalculationContext.worldData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double costOfPlacingAt(int arg0, int arg1, int arg2, switch.sP arg3) {
        // Байткод инструкций: 27
        // Числовые константы: 1000000.0, 1000000.0, 1000000.0
        // Вызовы методов: baritone.pathing.movement.CalculationContext.isPossiblyProtected, baritone.utils.pathing.BetterWorldBorder.canPlaceAt
        // Доступ к полям: baritone.pathing.movement.CalculationContext.hasThrowaway, baritone.pathing.movement.CalculationContext.worldBorder, baritone.pathing.movement.CalculationContext.placeBlockCost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean isPossiblyProtected(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public CalculationContext(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.pathing.movement.CalculationContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double breakCostMultiplierAt(int arg0, int arg1, int arg2, switch.sP arg3) {
        // Байткод инструкций: 23
        // Числовые константы: 1000000.0, 1000000.0
        // Вызовы методов: switch.sP.default, java.util.List.contains, baritone.pathing.movement.CalculationContext.isPossiblyProtected
        // Доступ к полям: baritone.pathing.movement.CalculationContext.allowBreak, baritone.pathing.movement.CalculationContext.allowBreakAnyway
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public switch.sP get(switch.acA arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: switch.acA.getX, switch.acA.getY, switch.acA.getZ, baritone.pathing.movement.CalculationContext.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public switch.zC getBlock(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.pathing.movement.CalculationContext.get, switch.sP.default
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
