package baritone.pathing.movement.movements;

// Декомпилировано с демаппингом из: baritone/pathing/movement/movements/MovementParkour.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class MovementParkour extends baritone.pathing.movement.Movement {

    // ========== ПОЛЯ ==========
    private final int dist;
    private static final baritone.api.utils.BetterBlockPos[] EMPTY;
    private final boolean ascend;
    private final switch.FV direction;

    // ========== МЕТОДЫ ==========

    public baritone.pathing.movement.MovementState updateState(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 266
        // Строковые константы: "sorry"
        // Числовые константы: 0.094, 1.0E-4, 0.5, 0.5, 0.7
        // Вызовы методов: baritone.pathing.movement.Movement.updateState, baritone.pathing.movement.MovementState.getStatus, baritone.api.utils.IPlayerContext.playerFeet, baritone.pathing.movement.movements.MovementParkour.logDebug, baritone.pathing.movement.MovementState.setStatus и другие...
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.RUNNING, baritone.pathing.movement.movements.MovementParkour.ctx, baritone.api.utils.BetterBlockPos.y, baritone.pathing.movement.movements.MovementParkour.src, baritone.api.pathing.movement.MovementStatus.UNREACHABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private MovementParkour(baritone.api.IBaritone arg0, baritone.api.utils.BetterBlockPos arg1, int arg2, switch.FV arg3, boolean arg4) {
        // Байткод инструкций: 39
        // Вызовы методов: baritone.api.utils.BetterBlockPos.offset, baritone.api.utils.BetterBlockPos.up, baritone.api.utils.BetterBlockPos.down, baritone.pathing.movement.Movement.<init>
        // Доступ к полям: baritone.pathing.movement.movements.MovementParkour.EMPTY, baritone.pathing.movement.movements.MovementParkour.direction, baritone.pathing.movement.movements.MovementParkour.dist, baritone.pathing.movement.movements.MovementParkour.ascend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set calculateValidPositions() {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.HashSet.<init>, baritone.api.utils.BetterBlockPos.offset, baritone.api.utils.BetterBlockPos.up, java.util.Set.add
        // Доступ к полям: baritone.pathing.movement.movements.MovementParkour.dist, baritone.pathing.movement.movements.MovementParkour.src, baritone.pathing.movement.movements.MovementParkour.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.pathing.movement.movements.MovementParkour cost(baritone.pathing.movement.CalculationContext arg0, baritone.api.utils.BetterBlockPos arg1, switch.FV arg2) {
        // Байткод инструкций: 47
        // Вызовы методов: baritone.utils.pathing.MutableMoveResult.<init>, baritone.pathing.movement.movements.MovementParkour.cost, java.lang.Math.abs, baritone.pathing.movement.CalculationContext.getBaritone, baritone.pathing.movement.movements.MovementParkour.<init>
        // Доступ к полям: baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z, baritone.utils.pathing.MutableMoveResult.x, baritone.utils.pathing.MutableMoveResult.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean checkOvershootSafety(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: baritone.utils.BlockStateInterface.get0, baritone.pathing.movement.MovementHelper.avoidWalkingInto
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static double costFromJumpDistance(int arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 9.26569376882094, 13.89854065323141, 14.255167498218103
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean safeToCancel(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.pathing.movement.MovementState.getStatus
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void cost(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3, switch.FV arg4, baritone.utils.pathing.MutableMoveResult arg5) {
        // Байткод инструкций: 500
        // Числовые константы: 3.563791874554526, 1000000.0
        // Вызовы методов: switch.FV.try, switch.FV.instanceof, baritone.pathing.movement.MovementHelper.fullyPassable, baritone.pathing.movement.CalculationContext.get, baritone.pathing.movement.MovementHelper.canWalkOn и другие...
        // Доступ к полям: baritone.pathing.movement.CalculationContext.allowParkour, baritone.pathing.movement.CalculationContext.allowJumpAt256, switch.wy.iO, switch.wy.SZ, baritone.pathing.movement.CalculationContext.assumeWalkOnWater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double calculateCost(baritone.pathing.movement.CalculationContext arg0) {
        // Байткод инструкций: 43
        // Числовые константы: 1000000.0
        // Вызовы методов: baritone.utils.pathing.MutableMoveResult.<init>, baritone.pathing.movement.movements.MovementParkour.cost
        // Доступ к полям: baritone.pathing.movement.movements.MovementParkour.src, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z, baritone.pathing.movement.movements.MovementParkour.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
