package baritone.pathing.movement.movements;

// Декомпилировано с демаппингом из: baritone/pathing/movement/movements/MovementFall.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class MovementFall extends baritone.pathing.movement.Movement {

    // ========== ПОЛЯ ==========
    private static final switch.VB STACK_BUCKET_WATER;
    private static final switch.VB STACK_BUCKET_EMPTY;

    // ========== МЕТОДЫ ==========

    public boolean safeToCancel(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: baritone.api.utils.IPlayerContext.playerFeet, baritone.api.utils.BetterBlockPos.equals, baritone.pathing.movement.MovementState.getStatus
        // Доступ к полям: baritone.pathing.movement.movements.MovementFall.ctx, baritone.pathing.movement.movements.MovementFall.src, baritone.api.pathing.movement.MovementStatus.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean willPlaceBucket() {
        // Байткод инструкций: 43
        // Вызовы методов: baritone.pathing.movement.CalculationContext.<init>, baritone.utils.pathing.MutableMoveResult.<init>, baritone.pathing.movement.CalculationContext.get, baritone.pathing.movement.movements.MovementDescend.dynamicFallCost
        // Доступ к полям: baritone.pathing.movement.movements.MovementFall.baritone, baritone.pathing.movement.movements.MovementFall.src, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.pathing.movement.MovementState updateState(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 447
        // Числовые константы: 90.0, 0.094, 0.1, 0.1, 0.4 и еще 5
        // Вызовы методов: baritone.pathing.movement.Movement.updateState, baritone.pathing.movement.MovementState.getStatus, baritone.api.utils.IPlayerContext.playerFeet, baritone.api.utils.IPlayerContext.playerHead, baritone.api.utils.VecUtils.getBlockPosCenter и другие...
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.RUNNING, baritone.pathing.movement.movements.MovementFall.ctx, baritone.pathing.movement.movements.MovementFall.dest, switch.qs.this, baritone.pathing.movement.movements.MovementFall.STACK_BUCKET_WATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set calculateValidPositions() {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.HashSet.<init>, java.util.Set.add, baritone.api.utils.BetterBlockPos.up
        // Доступ к полям: baritone.pathing.movement.movements.MovementFall.src, baritone.api.utils.BetterBlockPos.y, baritone.pathing.movement.movements.MovementFall.dest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private switch.FV avoid() {
        // Байткод инструкций: 31
        // Вызовы методов: baritone.api.utils.IPlayerContext.world, baritone.api.utils.IPlayerContext.playerFeet, baritone.api.utils.BetterBlockPos.down, switch.afp.getBlockState, switch.sP.default
        // Доступ к полям: baritone.pathing.movement.movements.MovementFall.ctx, switch.wy.SZ, switch.Dw.public
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static baritone.api.utils.BetterBlockPos[] buildPositionsToBreak(baritone.api.utils.BetterBlockPos arg0, baritone.api.utils.BetterBlockPos arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: baritone.api.utils.BetterBlockPos.getX, baritone.api.utils.BetterBlockPos.getZ, baritone.api.utils.BetterBlockPos.getY, baritone.api.utils.BetterBlockPos.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean prepared(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: baritone.pathing.movement.MovementState.getStatus, baritone.pathing.movement.MovementHelper.canWalkThrough, baritone.pathing.movement.Movement.prepared
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.WAITING, baritone.pathing.movement.movements.MovementFall.positionsToBreak, baritone.pathing.movement.movements.MovementFall.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double calculateCost(baritone.pathing.movement.CalculationContext arg0) {
        // Байткод инструкций: 34
        // Числовые константы: 1000000.0
        // Вызовы методов: baritone.utils.pathing.MutableMoveResult.<init>, baritone.pathing.movement.movements.MovementDescend.cost
        // Доступ к полям: baritone.pathing.movement.movements.MovementFall.src, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z, baritone.pathing.movement.movements.MovementFall.dest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public MovementFall(baritone.api.IBaritone arg0, baritone.api.utils.BetterBlockPos arg1, baritone.api.utils.BetterBlockPos arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.pathing.movement.movements.MovementFall.buildPositionsToBreak, baritone.pathing.movement.Movement.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
