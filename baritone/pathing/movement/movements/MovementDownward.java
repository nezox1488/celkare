package baritone.pathing.movement.movements;

// Декомпилировано с демаппингом из: baritone/pathing/movement/movements/MovementDownward.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class MovementDownward extends baritone.pathing.movement.Movement {

    // ========== ПОЛЯ ==========
    private int numTicks;

    // ========== МЕТОДЫ ==========

    public static double cost(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 52
        // Числовые константы: 1000000.0, 1000000.0, 6.666666666666667
        // Вызовы методов: baritone.pathing.movement.MovementHelper.canWalkOn, baritone.pathing.movement.CalculationContext.get, switch.sP.default, baritone.pathing.movement.MovementHelper.getMiningDurationTicks и другие...
        // Доступ к полям: baritone.pathing.movement.CalculationContext.allowDownward, switch.wy.SZ, switch.wy.iO, baritone.pathing.movement.movements.MovementDownward.FALL_N_BLOCKS_COST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double calculateCost(baritone.pathing.movement.CalculationContext arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.pathing.movement.movements.MovementDownward.cost
        // Доступ к полям: baritone.pathing.movement.movements.MovementDownward.src, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void reset() {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.pathing.movement.Movement.reset
        // Доступ к полям: baritone.pathing.movement.movements.MovementDownward.numTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MovementDownward(baritone.api.IBaritone arg0, baritone.api.utils.BetterBlockPos arg1, baritone.api.utils.BetterBlockPos arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: baritone.pathing.movement.Movement.<init>
        // Доступ к полям: baritone.pathing.movement.movements.MovementDownward.numTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set calculateValidPositions() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSet.of
        // Доступ к полям: baritone.pathing.movement.movements.MovementDownward.src, baritone.pathing.movement.movements.MovementDownward.dest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.pathing.movement.MovementState updateState(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 92
        // Числовые константы: 0.5, 0.5, 0.2
        // Вызовы методов: baritone.pathing.movement.Movement.updateState, baritone.pathing.movement.MovementState.getStatus, baritone.api.utils.IPlayerContext.playerFeet, baritone.api.utils.BetterBlockPos.equals, baritone.pathing.movement.MovementState.setStatus и другие...
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.RUNNING, baritone.pathing.movement.movements.MovementDownward.ctx, baritone.pathing.movement.movements.MovementDownward.dest, baritone.api.pathing.movement.MovementStatus.SUCCESS, baritone.api.pathing.movement.MovementStatus.UNREACHABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
