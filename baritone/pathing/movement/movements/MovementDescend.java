package baritone.pathing.movement.movements;

// Декомпилировано с демаппингом из: baritone/pathing/movement/movements/MovementDescend.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class MovementDescend extends baritone.pathing.movement.Movement {

    // ========== ПОЛЯ ==========
    private int numTicks;
    public boolean forceSafeMode;

    // ========== МЕТОДЫ ==========

    public boolean skipToAscend() {
        // Байткод инструкций: 43
        // Вызовы методов: baritone.api.utils.BetterBlockPos.down, baritone.api.utils.BetterBlockPos.subtract, switch.acA.add, baritone.api.utils.BetterBlockPos.<init>, baritone.pathing.movement.MovementHelper.canWalkThrough
        // Доступ к полям: baritone.pathing.movement.movements.MovementDescend.dest, baritone.pathing.movement.movements.MovementDescend.src, baritone.pathing.movement.movements.MovementDescend.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean safeMode() {
        // Байткод инструкций: 44
        // Вызовы методов: baritone.api.utils.BetterBlockPos.down, baritone.api.utils.BetterBlockPos.subtract, switch.acA.add, baritone.pathing.movement.movements.MovementDescend.skipToAscend, switch.acA.up
        // Доступ к полям: baritone.pathing.movement.movements.MovementDescend.forceSafeMode, baritone.pathing.movement.movements.MovementDescend.dest, baritone.pathing.movement.movements.MovementDescend.src, baritone.pathing.movement.movements.MovementDescend.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean dynamicFallCost(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3, int arg4, int arg5, double arg6, switch.sP arg7, baritone.utils.pathing.MutableMoveResult arg8) {
        // Байткод инструкций: 233
        // Числовые константы: 3.7062775075283763, 6.666666666666667
        // Вызовы методов: baritone.pathing.movement.CalculationContext.get, switch.sP.default, baritone.pathing.movement.MovementHelper.canWalkThrough, baritone.pathing.movement.MovementHelper.isWater, baritone.pathing.movement.MovementHelper.isFlowing и другие...
        // Доступ к полям: baritone.pathing.movement.movements.MovementDescend.FALL_N_BLOCKS_COST, baritone.pathing.movement.CalculationContext.assumeWalkOnWater, baritone.pathing.movement.CalculationContext.bsi, baritone.utils.pathing.MutableMoveResult.x, baritone.utils.pathing.MutableMoveResult.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void cost(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3, int arg4, int arg5, baritone.utils.pathing.MutableMoveResult arg6) {
        // Байткод инструкций: 160
        // Числовые константы: 1000000.0, 1000000.0, 1000000.0, 3.7062775075283763, 2.0 и еще 1
        // Вызовы методов: baritone.pathing.movement.CalculationContext.get, baritone.pathing.movement.MovementHelper.getMiningDurationTicks, switch.sP.default, baritone.pathing.movement.MovementHelper.canWalkOn, baritone.pathing.movement.movements.MovementDescend.dynamicFallCost и другие...
        // Доступ к полям: switch.wy.SZ, switch.wy.iO, switch.wy.Gu, baritone.pathing.movement.movements.MovementDescend.FALL_N_BLOCKS_COST, baritone.utils.pathing.MutableMoveResult.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.pathing.movement.MovementState updateState(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 278
        // Числовые константы: 0.5, 0.5, 0.17, 0.5, 0.83 и еще 10
        // Вызовы методов: baritone.pathing.movement.Movement.updateState, baritone.pathing.movement.MovementState.getStatus, baritone.api.utils.IPlayerContext.playerFeet, baritone.api.utils.BetterBlockPos.getX, baritone.api.utils.BetterBlockPos.getY и другие...
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.RUNNING, baritone.pathing.movement.movements.MovementDescend.ctx, baritone.pathing.movement.movements.MovementDescend.dest, baritone.pathing.movement.movements.MovementDescend.src, switch.adt.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set calculateValidPositions() {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.api.utils.BetterBlockPos.up, com.google.common.collect.ImmutableSet.of
        // Доступ к полям: baritone.pathing.movement.movements.MovementDescend.src, baritone.pathing.movement.movements.MovementDescend.dest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forceSafeMode() {
        // Байткод инструкций: 4
        // Доступ к полям: baritone.pathing.movement.movements.MovementDescend.forceSafeMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MovementDescend(baritone.api.IBaritone arg0, baritone.api.utils.BetterBlockPos arg1, baritone.api.utils.BetterBlockPos arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: baritone.api.utils.BetterBlockPos.up, baritone.api.utils.BetterBlockPos.down, baritone.pathing.movement.Movement.<init>
        // Доступ к полям: baritone.pathing.movement.movements.MovementDescend.numTicks, baritone.pathing.movement.movements.MovementDescend.forceSafeMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double calculateCost(baritone.pathing.movement.CalculationContext arg0) {
        // Байткод инструкций: 34
        // Числовые константы: 1000000.0
        // Вызовы методов: baritone.utils.pathing.MutableMoveResult.<init>, baritone.pathing.movement.movements.MovementDescend.cost
        // Доступ к полям: baritone.pathing.movement.movements.MovementDescend.src, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z, baritone.pathing.movement.movements.MovementDescend.dest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void reset() {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.pathing.movement.Movement.reset
        // Доступ к полям: baritone.pathing.movement.movements.MovementDescend.numTicks, baritone.pathing.movement.movements.MovementDescend.forceSafeMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
