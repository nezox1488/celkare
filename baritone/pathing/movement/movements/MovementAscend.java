package baritone.pathing.movement.movements;

// Декомпилировано с демаппингом из: baritone/pathing/movement/movements/MovementAscend.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class MovementAscend extends baritone.pathing.movement.Movement {

    // ========== ПОЛЯ ==========
    private int ticksWithoutPlacement;

    // ========== МЕТОДЫ ==========

    public void reset() {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.pathing.movement.Movement.reset
        // Доступ к полям: baritone.pathing.movement.movements.MovementAscend.ticksWithoutPlacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set calculateValidPositions() {
        // Байткод инструкций: 22
        // Вызовы методов: baritone.pathing.movement.movements.MovementAscend.getDirection, baritone.api.utils.BetterBlockPos.subtract, switch.acA.up, baritone.api.utils.BetterBlockPos.<init>, baritone.api.utils.BetterBlockPos.up
        // Доступ к полям: baritone.pathing.movement.movements.MovementAscend.src, baritone.pathing.movement.movements.MovementAscend.dest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.pathing.movement.MovementState updateState(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 283
        // Числовые константы: 0.5, 0.5, 0.5, 0.5, 0.1 и еще 2
        // Вызовы методов: baritone.api.utils.IPlayerContext.playerFeet, baritone.pathing.movement.MovementState.setStatus, baritone.pathing.movement.Movement.updateState, baritone.pathing.movement.MovementState.getStatus, baritone.api.utils.BetterBlockPos.equals и другие...
        // Доступ к полям: baritone.pathing.movement.movements.MovementAscend.ctx, baritone.api.utils.BetterBlockPos.y, baritone.pathing.movement.movements.MovementAscend.src, baritone.api.pathing.movement.MovementStatus.UNREACHABLE, baritone.api.pathing.movement.MovementStatus.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double cost(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 255
        // Числовые константы: 1000000.0, 1000000.0, 1000000.0, 1000000.0, 1000000.0 и еще 10
        // Вызовы методов: baritone.pathing.movement.CalculationContext.get, baritone.pathing.movement.MovementHelper.canWalkOn, baritone.pathing.movement.CalculationContext.costOfPlacingAt, baritone.pathing.movement.MovementHelper.isReplaceable, switch.FV.try и другие...
        // Доступ к полям: baritone.pathing.movement.CalculationContext.bsi, baritone.pathing.movement.movements.MovementAscend.HORIZONTALS_BUT_ALSO_DOWN_____SO_EVERY_DIRECTION_EXCEPT_UP, switch.wy.SZ, switch.wy.iO, baritone.pathing.movement.movements.MovementAscend.JUMP_ONE_BLOCK_COST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean headBonkClear() {
        // Байткод инструкций: 29
        // Вызовы методов: baritone.api.utils.BetterBlockPos.up, switch.FV.volatile, baritone.api.utils.BetterBlockPos.offset, baritone.pathing.movement.MovementHelper.canWalkThrough
        // Доступ к полям: baritone.pathing.movement.movements.MovementAscend.src, baritone.pathing.movement.movements.MovementAscend.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double calculateCost(baritone.pathing.movement.CalculationContext arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: baritone.pathing.movement.movements.MovementAscend.cost
        // Доступ к полям: baritone.pathing.movement.movements.MovementAscend.src, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z, baritone.pathing.movement.movements.MovementAscend.dest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean safeToCancel(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.pathing.movement.MovementState.getStatus
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.RUNNING, baritone.pathing.movement.movements.MovementAscend.ticksWithoutPlacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public MovementAscend(baritone.api.IBaritone arg0, baritone.api.utils.BetterBlockPos arg1, baritone.api.utils.BetterBlockPos arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: baritone.api.utils.BetterBlockPos.up, baritone.api.utils.BetterBlockPos.down, baritone.pathing.movement.Movement.<init>
        // Доступ к полям: baritone.pathing.movement.movements.MovementAscend.ticksWithoutPlacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
