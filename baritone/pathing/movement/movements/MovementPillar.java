package baritone.pathing.movement.movements;

// Декомпилировано с демаппингом из: baritone/pathing/movement/movements/MovementPillar.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class MovementPillar extends baritone.pathing.movement.Movement {

    // ========== МЕТОДЫ ==========

    public MovementPillar(baritone.api.IBaritone arg0, baritone.api.utils.BetterBlockPos arg1, baritone.api.utils.BetterBlockPos arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: baritone.api.utils.BetterBlockPos.up, baritone.pathing.movement.Movement.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean prepared(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: baritone.api.utils.IPlayerContext.playerFeet, baritone.api.utils.BetterBlockPos.equals, baritone.api.utils.BetterBlockPos.down, baritone.utils.BlockStateInterface.getBlock, baritone.pathing.movement.MovementState.setInput
        // Доступ к полям: baritone.pathing.movement.movements.MovementPillar.ctx, baritone.pathing.movement.movements.MovementPillar.src, switch.wy.SZ, switch.wy.iO, baritone.api.utils.input.Input.SNEAK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static switch.acA getAgainst(baritone.pathing.movement.CalculationContext arg0, baritone.api.utils.BetterBlockPos arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: baritone.api.utils.BetterBlockPos.north, baritone.pathing.movement.CalculationContext.get, baritone.pathing.movement.MovementHelper.isBlockNormalCube, baritone.api.utils.BetterBlockPos.south, baritone.api.utils.BetterBlockPos.east
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set calculateValidPositions() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSet.of
        // Доступ к полям: baritone.pathing.movement.movements.MovementPillar.src, baritone.pathing.movement.movements.MovementPillar.dest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean hasAgainst(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 43
        // Вызовы методов: baritone.pathing.movement.CalculationContext.get, baritone.pathing.movement.MovementHelper.isBlockNormalCube
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static baritone.pathing.movement.MovementState$MovementTarget lambda$updateState$0(baritone.api.utils.Rotation arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.pathing.movement.MovementState$MovementTarget.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.pathing.movement.MovementState updateState(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 535
        // Строковые константы: "Unable to climb vines. Conside..."
        // Числовые константы: 0.2, 0.2, 0.2, 0.5, 0.5 и еще 3
        // Вызовы методов: baritone.pathing.movement.Movement.updateState, baritone.pathing.movement.MovementState.getStatus, baritone.api.utils.IPlayerContext.playerFeet, baritone.pathing.movement.MovementState.setStatus, baritone.utils.BlockStateInterface.get и другие...
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.RUNNING, baritone.pathing.movement.movements.MovementPillar.ctx, baritone.api.utils.BetterBlockPos.y, baritone.pathing.movement.movements.MovementPillar.src, baritone.api.pathing.movement.MovementStatus.UNREACHABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double cost(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 256
        // Числовые константы: 1000000.0, 1000000.0, 1000000.0, 1000000.0, 8.51063829787234 и еще 10
        // Вызовы методов: baritone.pathing.movement.CalculationContext.get, switch.sP.default, switch.sP.float, baritone.pathing.movement.movements.MovementPillar.hasAgainst, baritone.pathing.movement.MovementHelper.isWater и другие...
        // Доступ к полям: switch.wy.SZ, switch.wy.iO, switch.Mm.while, switch.rc.volatile, baritone.pathing.movement.CalculationContext.bsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double calculateCost(baritone.pathing.movement.CalculationContext arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.pathing.movement.movements.MovementPillar.cost
        // Доступ к полям: baritone.pathing.movement.movements.MovementPillar.src, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
