package baritone.pathing.movement.movements;

// Декомпилировано с демаппингом из: baritone/pathing/movement/movements/MovementDiagonal.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class MovementDiagonal extends baritone.pathing.movement.Movement {

    // ========== ПОЛЯ ==========
    private static final double SQRT_2;

    // ========== МЕТОДЫ ==========

    public java.util.List toWalkInto(baritone.utils.BlockStateInterface arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.ArrayList.<init>, baritone.pathing.movement.MovementHelper.canWalkThrough, java.util.List.add и другие...
        // Доступ к полям: baritone.pathing.movement.movements.MovementDiagonal.toWalkIntoCached, baritone.pathing.movement.movements.MovementDiagonal.positionsToBreak, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void cost(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3, int arg4, int arg5, baritone.utils.pathing.MutableMoveResult arg6) {
        // Байткод инструкций: 600
        // Числовые константы: 4.63284688441047, 2.316423442205235, 2.316423442205235, 0.001, 0.7692444761225944 и еще 1
        // Вызовы методов: baritone.pathing.movement.MovementHelper.canWalkThrough, baritone.pathing.movement.CalculationContext.get, baritone.pathing.movement.MovementHelper.canWalkOn, baritone.pathing.movement.MovementHelper.mustBeSolidToWalkOn, baritone.pathing.movement.MovementHelper.canUseFrostWalker и другие...
        // Доступ к полям: baritone.pathing.movement.CalculationContext.allowDiagonalAscend, baritone.pathing.movement.CalculationContext.allowDiagonalDescend, baritone.pathing.movement.CalculationContext.assumeWalkOnWater, switch.wy.Gu, switch.wy.lC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set calculateValidPositions() {
        // Байткод инструкций: 90
        // Вызовы методов: baritone.api.utils.BetterBlockPos.<init>, baritone.api.utils.BetterBlockPos.up, baritone.api.utils.BetterBlockPos.down, com.google.common.collect.ImmutableSet.of и другие...
        // Доступ к полям: baritone.pathing.movement.movements.MovementDiagonal.src, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.pathing.movement.movements.MovementDiagonal.dest, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List toBreak(baritone.utils.BlockStateInterface arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.ArrayList.<init>, baritone.pathing.movement.MovementHelper.canWalkThrough, java.util.List.add и другие...
        // Доступ к полям: baritone.pathing.movement.movements.MovementDiagonal.toBreakCached, baritone.pathing.movement.movements.MovementDiagonal.positionsToBreak, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean safeToCancel(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 170
        // Числовые константы: 0.25
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, switch.Ay.ai, baritone.api.utils.IPlayerContext.playerFeet, baritone.api.utils.BetterBlockPos.equals, switch.acA.<init> и другие...
        // Доступ к полям: baritone.pathing.movement.movements.MovementDiagonal.ctx, switch.adt.float, switch.adt.volatile, switch.adt.class, baritone.pathing.movement.movements.MovementDiagonal.src
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.pathing.movement.MovementState updateState(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 98
        // Числовые константы: 0.1
        // Вызовы методов: baritone.pathing.movement.Movement.updateState, baritone.pathing.movement.MovementState.getStatus, baritone.api.utils.IPlayerContext.playerFeet, baritone.api.utils.BetterBlockPos.equals, baritone.pathing.movement.MovementState.setStatus и другие...
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.RUNNING, baritone.pathing.movement.movements.MovementDiagonal.ctx, baritone.pathing.movement.movements.MovementDiagonal.dest, baritone.api.pathing.movement.MovementStatus.SUCCESS, baritone.pathing.movement.movements.MovementDiagonal.src
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean sprint() {
        // Байткод инструкций: 38
        // Вызовы методов: baritone.api.utils.IPlayerContext.playerFeet, baritone.pathing.movement.MovementHelper.isLiquid, baritone.Baritone.settings, java.lang.Boolean.booleanValue, baritone.pathing.movement.MovementHelper.canWalkThrough
        // Доступ к полям: baritone.pathing.movement.movements.MovementDiagonal.ctx, baritone.api.Settings.sprintInWater, baritone.api.Settings$Setting.value, baritone.pathing.movement.movements.MovementDiagonal.positionsToBreak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public MovementDiagonal(baritone.api.IBaritone arg0, baritone.api.utils.BetterBlockPos arg1, switch.FV arg2, switch.FV arg3, int arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: baritone.api.utils.BetterBlockPos.offset, baritone.pathing.movement.movements.MovementDiagonal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double calculateCost(baritone.pathing.movement.CalculationContext arg0) {
        // Байткод инструкций: 34
        // Числовые константы: 1000000.0
        // Вызовы методов: baritone.utils.pathing.MutableMoveResult.<init>, baritone.pathing.movement.movements.MovementDiagonal.cost
        // Доступ к полям: baritone.pathing.movement.movements.MovementDiagonal.src, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z, baritone.pathing.movement.movements.MovementDiagonal.dest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private MovementDiagonal(baritone.api.IBaritone arg0, baritone.api.utils.BetterBlockPos arg1, baritone.api.utils.BetterBlockPos arg2, baritone.api.utils.BetterBlockPos arg3, switch.FV arg4, int arg5) {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.api.utils.BetterBlockPos.offset, baritone.api.utils.BetterBlockPos.up, baritone.pathing.movement.movements.MovementDiagonal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean prepared(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private MovementDiagonal(baritone.api.IBaritone arg0, baritone.api.utils.BetterBlockPos arg1, baritone.api.utils.BetterBlockPos arg2, baritone.api.utils.BetterBlockPos arg3, baritone.api.utils.BetterBlockPos arg4) {
        // Байткод инструкций: 35
        // Вызовы методов: baritone.api.utils.BetterBlockPos.up, baritone.pathing.movement.Movement.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
