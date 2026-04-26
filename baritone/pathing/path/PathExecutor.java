package baritone.pathing.path;

// Декомпилировано с демаппингом из: baritone/pathing/path/PathExecutor.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class PathExecutor implements baritone.api.pathing.path.IPathExecutor, baritone.api.utils.Helper {

    // ========== ПОЛЯ ==========
    private boolean failed;
    private static final double MAX_MAX_DIST_FROM_PATH = 3.0;
    private java.util.HashSet toBreak;
    private boolean recalcBP;
    private java.util.HashSet toPlace;
    private java.lang.Double currentMovementOriginalCostEstimate;
    private static final double MAX_TICKS_AWAY = 200.0;
    private final baritone.api.utils.IPlayerContext ctx;
    private int pathPosition;
    private final baritone.behavior.impl.PathingBehavior behavior;
    private int ticksAway;
    private int ticksOnCurrent;
    private static final double MAX_DIST_FROM_PATH = 2.0;
    private final baritone.api.pathing.calc.IPath path;
    private java.lang.Integer costEstimateIndex;
    private java.util.HashSet toWalkInto;
    private boolean sprintNextTick;

    // ========== МЕТОДЫ ==========

    private void onChangeInPathPosition() {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.pathing.path.PathExecutor.clearKeys
        // Доступ к полям: baritone.pathing.path.PathExecutor.ticksOnCurrent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set toPlace() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSet
        // Доступ к полям: baritone.pathing.path.PathExecutor.toPlace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean finished() {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.api.pathing.calc.IPath.length
        // Доступ к полям: baritone.pathing.path.PathExecutor.pathPosition, baritone.pathing.path.PathExecutor.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean shouldSprintNextTick() {
        // Байткод инструкций: 485
        // Строковые константы: "Skipping traverse to straight ...", "Too far to the side to safely ...", "Sprinting would be unsafe" и еще 1
        // Числовые константы: 0.07
        // Вызовы методов: baritone.Baritone.getInputOverrideHandler, baritone.utils.InputOverrideHandler.isInputForcedDown, baritone.utils.InputOverrideHandler.setInputForceState, baritone.pathing.movement.CalculationContext.<init>, baritone.api.pathing.calc.IPath.movements и другие...
        // Доступ к полям: baritone.pathing.path.PathExecutor.behavior, baritone.behavior.impl.PathingBehavior.baritone, baritone.api.utils.input.Input.SPRINT, baritone.pathing.movement.CalculationContext.canSprint, baritone.pathing.path.PathExecutor.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean onTick() {
        // Байткод инструкций: 607
        // Строковые константы: "Too far away from path for too...", "too far from path", "Pausing since destination is a..." и еще 3
        // Числовые константы: 2.0, 200.0, 3.0, 1000000.0, 1000000.0
        // Вызовы методов: baritone.api.pathing.calc.IPath.length, baritone.api.pathing.calc.IPath.movements, java.util.List.get, baritone.api.utils.IPlayerContext.playerFeet, baritone.pathing.movement.Movement.getValidPositions и другие...
        // Доступ к полям: baritone.pathing.path.PathExecutor.pathPosition, baritone.pathing.path.PathExecutor.path, baritone.pathing.path.PathExecutor.ctx, baritone.pathing.path.PathExecutor.ticksAway, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private switch.CD closestPathPos(baritone.api.pathing.calc.IPath arg0) {
        // Байткод инструкций: 60
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: baritone.api.pathing.calc.IPath.movements, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, baritone.pathing.movement.Movement.getValidPositions и другие...
        // Доступ к полям: baritone.pathing.path.PathExecutor.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void cancel() {
        // Байткод инструкций: 19
        // Вызовы методов: baritone.pathing.path.PathExecutor.clearKeys, baritone.Baritone.getInputOverrideHandler, baritone.utils.InputOverrideHandler.getBlockBreakHelper, baritone.utils.BlockBreakHelper.stopBreakingBlock, baritone.api.pathing.calc.IPath.length
        // Доступ к полям: baritone.pathing.path.PathExecutor.behavior, baritone.behavior.impl.PathingBehavior.baritone, baritone.pathing.path.PathExecutor.path, baritone.pathing.path.PathExecutor.pathPosition, baritone.pathing.path.PathExecutor.failed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set toWalkInto() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSet
        // Доступ к полям: baritone.pathing.path.PathExecutor.toWalkInto
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSprinting() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.path.PathExecutor.sprintNextTick
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.api.pathing.calc.IPath getPath() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.path.PathExecutor.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean shouldPause() {
        // Байткод инструкций: 95
        // Вызовы методов: baritone.behavior.impl.PathingBehavior.getInProgress, java.util.Optional.isPresent, baritone.api.utils.IPlayerContext.player, switch.Ay.Dg, baritone.api.utils.IPlayerContext.playerFeet и другие...
        // Доступ к полям: baritone.pathing.path.PathExecutor.behavior, baritone.pathing.path.PathExecutor.ctx, baritone.pathing.path.PathExecutor.path, baritone.pathing.path.PathExecutor.pathPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public PathExecutor(baritone.behavior.impl.PathingBehavior arg0, baritone.api.pathing.calc.IPath arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>
        // Доступ к полям: baritone.pathing.path.PathExecutor.recalcBP, baritone.pathing.path.PathExecutor.toBreak, baritone.pathing.path.PathExecutor.toPlace, baritone.pathing.path.PathExecutor.toWalkInto, baritone.pathing.path.PathExecutor.behavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private baritone.pathing.path.PathExecutor lambda$trySplice$0(baritone.pathing.path.PathExecutor arg0, baritone.pathing.path.SplicedPath arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: baritone.pathing.path.SplicedPath.getDest, baritone.pathing.path.PathExecutor.getPath, baritone.api.pathing.calc.IPath.getDest, baritone.api.utils.BetterBlockPos.equals, java.lang.IllegalStateException.<init>
        // Доступ к полям: baritone.pathing.path.PathExecutor.behavior, baritone.pathing.path.PathExecutor.pathPosition, baritone.pathing.path.PathExecutor.currentMovementOriginalCostEstimate, baritone.pathing.path.PathExecutor.costEstimateIndex, baritone.pathing.path.PathExecutor.ticksOnCurrent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.pathing.path.PathExecutor trySplice(baritone.pathing.path.PathExecutor arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: baritone.pathing.path.PathExecutor.cutIfTooLong, baritone.pathing.path.SplicedPath.trySplice, java.util.Optional.map, java.util.Optional.orElseGet
        // Доступ к полям: baritone.pathing.path.PathExecutor.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set toBreak() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSet
        // Доступ к полям: baritone.pathing.path.PathExecutor.toBreak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void clearKeys() {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.Baritone.getInputOverrideHandler, baritone.utils.InputOverrideHandler.clearAllKeys
        // Доступ к полям: baritone.pathing.path.PathExecutor.behavior, baritone.behavior.impl.PathingBehavior.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean sprintableAscend(baritone.api.utils.IPlayerContext arg0, baritone.pathing.movement.movements.MovementTraverse arg1, baritone.pathing.movement.movements.MovementAscend arg2, baritone.api.pathing.movement.IMovement arg3) {
        // Байткод инструкций: 128
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, baritone.pathing.movement.movements.MovementTraverse.getDirection, baritone.pathing.movement.movements.MovementAscend.getDirection, switch.acA.down и другие...
        // Доступ к полям: baritone.api.Settings.sprintAscends, baritone.api.Settings$Setting.value, baritone.pathing.movement.movements.MovementAscend.toBreakCached
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private switch.CD overrideFall(baritone.pathing.movement.movements.MovementFall arg0) {
        // Байткод инструкций: 178
        // Числовые константы: 0.4, 0.5, 0.5
        // Вызовы методов: baritone.pathing.movement.movements.MovementFall.getDirection, switch.adv.getY, java.util.List.isEmpty, switch.adv.getX, switch.adv.getZ и другие...
        // Доступ к полям: baritone.pathing.movement.movements.MovementFall.toBreakCached, baritone.pathing.path.PathExecutor.pathPosition, baritone.pathing.path.PathExecutor.path, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPosition() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.path.PathExecutor.pathPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean failed() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.path.PathExecutor.failed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private baritone.pathing.path.PathExecutor cutIfTooLong() {
        // Байткод инструкций: 84
        // Вызовы методов: baritone.Baritone.settings, java.lang.Integer.intValue, baritone.api.pathing.calc.IPath.length, baritone.pathing.path.CutoffPath.<init>, baritone.pathing.path.CutoffPath.getDest и другие...
        // Доступ к полям: baritone.pathing.path.PathExecutor.pathPosition, baritone.api.Settings.maxPathHistoryLength, baritone.api.Settings$Setting.value, baritone.api.Settings.pathHistoryCutoffAmount, baritone.pathing.path.PathExecutor.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean canSprintFromDescendInto(baritone.api.utils.IPlayerContext arg0, baritone.api.pathing.movement.IMovement arg1, baritone.api.pathing.movement.IMovement arg2) {
        // Байткод инструкций: 51
        // Вызовы методов: baritone.api.pathing.movement.IMovement.getDirection, switch.acA.equals, baritone.api.pathing.movement.IMovement.getDest, baritone.api.utils.BetterBlockPos.add, baritone.pathing.movement.MovementHelper.canWalkOn и другие...
        // Доступ к полям: baritone.api.Settings.allowOvershootDiagonalDescend, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean possiblyOffPath(switch.CD arg0, double arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: switch.CD.volatile, java.lang.Double.doubleValue, baritone.api.pathing.calc.IPath.movements, java.util.List.get, baritone.api.pathing.calc.IPath.positions
        // Доступ к полям: baritone.pathing.path.PathExecutor.path, baritone.pathing.path.PathExecutor.pathPosition, baritone.pathing.path.PathExecutor.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean skipNow(baritone.api.utils.IPlayerContext arg0, baritone.api.pathing.movement.IMovement arg1) {
        // Байткод инструкций: 102
        // Числовые константы: 0.5, 0.5, 0.1, 0.5, 0.5 и еще 1
        // Вызовы методов: baritone.api.pathing.movement.IMovement.getDirection, switch.acA.getX, baritone.api.pathing.movement.IMovement.getSrc, baritone.api.utils.IPlayerContext.player, switch.Ay.ai и другие...
        // Доступ к полям: baritone.api.utils.BetterBlockPos.z, switch.adt.class, baritone.api.utils.BetterBlockPos.x, switch.adt.float
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean snipsnapifpossible() {
        // Байткод инструкций: 49
        // Числовые константы: -0.1
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, switch.Ay.Dg, baritone.api.utils.IPlayerContext.world, baritone.api.utils.IPlayerContext.playerFeet, switch.afp.getFluidState
        // Доступ к полям: baritone.pathing.path.PathExecutor.ctx, switch.adt.volatile, baritone.pathing.path.PathExecutor.path, baritone.pathing.path.PathExecutor.pathPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
