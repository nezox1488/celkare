package baritone.pathing.movement.movements;

// Декомпилировано с демаппингом из: baritone/pathing/movement/movements/MovementTraverse.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class MovementTraverse extends baritone.pathing.movement.Movement {

    // ========== ПОЛЯ ==========
    private boolean wasTheBridgeBlockAlwaysThere;

    // ========== МЕТОДЫ ==========

    public boolean prepared(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: baritone.api.utils.IPlayerContext.playerFeet, baritone.api.utils.BetterBlockPos.equals, baritone.api.utils.BetterBlockPos.down, baritone.utils.BlockStateInterface.getBlock, baritone.pathing.movement.MovementState.setInput
        // Доступ к полям: baritone.pathing.movement.movements.MovementTraverse.ctx, baritone.pathing.movement.movements.MovementTraverse.src, switch.wy.SZ, switch.wy.iO, baritone.api.utils.input.Input.SNEAK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean safeToCancel(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: baritone.pathing.movement.MovementState.getStatus, baritone.api.utils.BetterBlockPos.down, baritone.pathing.movement.MovementHelper.canWalkOn
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.RUNNING, baritone.pathing.movement.movements.MovementTraverse.ctx, baritone.pathing.movement.movements.MovementTraverse.dest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void reset() {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.pathing.movement.Movement.reset
        // Доступ к полям: baritone.pathing.movement.movements.MovementTraverse.wasTheBridgeBlockAlwaysThere
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MovementTraverse(baritone.api.IBaritone arg0, baritone.api.utils.BetterBlockPos arg1, baritone.api.utils.BetterBlockPos arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: baritone.api.utils.BetterBlockPos.up, baritone.api.utils.BetterBlockPos.down, baritone.pathing.movement.Movement.<init>
        // Доступ к полям: baritone.pathing.movement.movements.MovementTraverse.wasTheBridgeBlockAlwaysThere
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double cost(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 390
        // Числовые константы: 4.63284688441047, 2.316423442205235, 2.316423442205235, 1000000.0, 1000000.0 и еще 15
        // Вызовы методов: baritone.pathing.movement.CalculationContext.get, switch.sP.default, baritone.pathing.movement.MovementHelper.mustBeSolidToWalkOn, baritone.pathing.movement.MovementHelper.canUseFrostWalker, baritone.pathing.movement.MovementHelper.canWalkOn и другие...
        // Доступ к полям: baritone.pathing.movement.CalculationContext.assumeWalkOnWater, baritone.pathing.movement.CalculationContext.waterWalkSpeed, switch.wy.Gu, switch.wy.lC, baritone.pathing.movement.CalculationContext.walkOnWaterOnePenalty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.util.Set calculateValidPositions() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSet.of
        // Доступ к полям: baritone.pathing.movement.movements.MovementTraverse.src, baritone.pathing.movement.movements.MovementTraverse.dest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double calculateCost(baritone.pathing.movement.CalculationContext arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: baritone.pathing.movement.movements.MovementTraverse.cost
        // Доступ к полям: baritone.pathing.movement.movements.MovementTraverse.src, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z, baritone.pathing.movement.movements.MovementTraverse.dest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public baritone.pathing.movement.MovementState updateState(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 969
        // Строковые константы: "Wrong Y coordinate", "Unable to climb vines. Conside..."
        // Числовые константы: 0.5, 0.5, 0.83, 26.0, 0.1 и еще 12
        // Вызовы методов: baritone.pathing.movement.Movement.updateState, baritone.utils.BlockStateInterface.get, baritone.pathing.movement.MovementState.getStatus, baritone.Baritone.settings, java.lang.Boolean.booleanValue и другие...
        // Доступ к полям: baritone.pathing.movement.movements.MovementTraverse.ctx, baritone.pathing.movement.movements.MovementTraverse.positionsToBreak, baritone.api.pathing.movement.MovementStatus.RUNNING, baritone.api.Settings.walkWhileBreaking, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
