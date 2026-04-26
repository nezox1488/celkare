package baritone.pathing.movement;

// Декомпилировано с демаппингом из: baritone/pathing/movement/Movement.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract class Movement implements baritone.api.pathing.movement.IMovement, baritone.pathing.movement.MovementHelper {

    // ========== ПОЛЯ ==========
    public static final switch.FV[] HORIZONTALS_BUT_ALSO_DOWN_____SO_EVERY_DIRECTION_EXCEPT_UP;
    protected final baritone.api.utils.BetterBlockPos[] positionsToBreak;
    protected final baritone.api.utils.BetterBlockPos src;
    protected final baritone.api.IBaritone baritone;
    private java.lang.Double cost;
    public java.util.List toPlaceCached;
    protected final baritone.api.utils.BetterBlockPos dest;
    protected final baritone.api.utils.BetterBlockPos positionToPlace;
    public java.util.List toBreakCached;
    private baritone.pathing.movement.MovementState currentState;
    private java.lang.Boolean calculatedWhileLoaded;
    public java.util.List toWalkIntoCached;
    private java.util.Set validPositionsCached;
    protected final baritone.api.utils.IPlayerContext ctx;

    // ========== МЕТОДЫ ==========

    public Movement(baritone.api.IBaritone arg0, baritone.api.utils.BetterBlockPos arg1, baritone.api.utils.BetterBlockPos arg2, baritone.api.utils.BetterBlockPos[] arg3, baritone.api.utils.BetterBlockPos arg4) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.<init>, baritone.pathing.movement.MovementState.<init>, baritone.pathing.movement.MovementState.setStatus, baritone.api.IBaritone.getPlayerContext
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.PREPPING, baritone.pathing.movement.Movement.currentState, baritone.pathing.movement.Movement.toBreakCached, baritone.pathing.movement.Movement.toPlaceCached, baritone.pathing.movement.Movement.toWalkIntoCached
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean safeToCancel() {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.pathing.movement.Movement.safeToCancel
        // Доступ к полям: baritone.pathing.movement.Movement.currentState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.pathing.movement.MovementState updateState(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: baritone.pathing.movement.Movement.prepared, baritone.pathing.movement.MovementState.setStatus, baritone.pathing.movement.MovementState.getStatus
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.PREPPING, baritone.api.pathing.movement.MovementStatus.WAITING, baritone.api.pathing.movement.MovementStatus.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getCost(baritone.pathing.movement.CalculationContext arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.pathing.movement.Movement.calculateCost, java.lang.Double.valueOf, java.lang.Double.doubleValue
        // Доступ к полям: baritone.pathing.movement.Movement.cost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.util.List toWalkInto(baritone.utils.BlockStateInterface arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.ArrayList.<init>
        // Доступ к полям: baritone.pathing.movement.Movement.toWalkIntoCached
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List toBreak(baritone.utils.BlockStateInterface arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.ArrayList.<init>, baritone.pathing.movement.MovementHelper.canWalkThrough, java.util.List.add
        // Доступ к полям: baritone.pathing.movement.Movement.toBreakCached, baritone.pathing.movement.Movement.positionsToBreak, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double recalculateCost(baritone.pathing.movement.CalculationContext arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.pathing.movement.Movement.getCost
        // Доступ к полям: baritone.pathing.movement.Movement.cost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public abstract double calculateCost(baritone.pathing.movement.CalculationContext arg0);

    public baritone.api.utils.BetterBlockPos getDest() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.movement.Movement.dest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List toPlace(baritone.utils.BlockStateInterface arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.ArrayList.<init>, baritone.pathing.movement.MovementHelper.canWalkOn, java.util.List.add
        // Доступ к полям: baritone.pathing.movement.Movement.toPlaceCached, baritone.pathing.movement.Movement.positionToPlace, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void reset() {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.pathing.movement.MovementState.<init>, baritone.pathing.movement.MovementState.setStatus
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.PREPPING, baritone.pathing.movement.Movement.currentState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean prepared(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 155
        // Числовые константы: 1.1
        // Вызовы методов: baritone.pathing.movement.MovementState.getStatus, baritone.api.utils.IPlayerContext.world, switch.acz.<init>, switch.acz.class, switch.afp.volatile и другие...
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.WAITING, baritone.pathing.movement.Movement.positionsToBreak, baritone.pathing.movement.Movement.ctx, baritone.api.Settings.pauseMiningForFallingBlocks, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean safeToCancel(baritone.pathing.movement.MovementState arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void override(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Double.valueOf
        // Доступ к полям: baritone.pathing.movement.Movement.cost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public switch.acA[] toBreakAll() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.movement.Movement.positionsToBreak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean calculatedWhileLoaded() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Boolean.booleanValue
        // Доступ к полям: baritone.pathing.movement.Movement.calculatedWhileLoaded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public Movement(baritone.api.IBaritone arg0, baritone.api.utils.BetterBlockPos arg1, baritone.api.utils.BetterBlockPos arg2, baritone.api.utils.BetterBlockPos[] arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.pathing.movement.Movement.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$update$1(baritone.api.utils.Rotation arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.api.IBaritone.getLookBehavior, baritone.pathing.movement.MovementState.getTarget, baritone.pathing.movement.MovementState$MovementTarget.hasToForceRotations, baritone.api.behavior.ILookBehavior.updateTarget
        // Доступ к полям: baritone.pathing.movement.Movement.baritone, baritone.pathing.movement.Movement.currentState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$update$0(switch.acA arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.utils.BlockStateInterface.get, baritone.pathing.movement.MovementHelper.switchToBestToolFor
        // Доступ к полям: baritone.pathing.movement.Movement.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public switch.acA getDirection() {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.pathing.movement.Movement.getDest, baritone.pathing.movement.Movement.getSrc, baritone.api.utils.BetterBlockPos.subtract
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getCost() throws java.lang.NullPointerException {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Double.doubleValue
        // Доступ к полям: baritone.pathing.movement.Movement.cost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public baritone.api.pathing.movement.MovementStatus update() {
        // Байткод инструкций: 82
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, baritone.pathing.movement.Movement.updateState, baritone.api.utils.IPlayerContext.playerFeet, baritone.pathing.movement.MovementHelper.isLiquid, baritone.pathing.movement.MovementState.setInput и другие...
        // Доступ к полям: baritone.pathing.movement.Movement.ctx, switch.qs.this, switch.le.instanceof, baritone.pathing.movement.Movement.currentState, baritone.api.utils.input.Input.JUMP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.utils.BetterBlockPos getSrc() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.movement.Movement.src
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract java.util.Set calculateValidPositions();

    private void lambda$update$2(baritone.api.utils.input.Input arg0, java.lang.Boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.api.IBaritone.getInputOverrideHandler, java.lang.Boolean.booleanValue, baritone.api.utils.IInputOverrideHandler.setInputForceState
        // Доступ к полям: baritone.pathing.movement.Movement.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resetBlockCache() {
        // Байткод инструкций: 10
        // Доступ к полям: baritone.pathing.movement.Movement.toBreakCached, baritone.pathing.movement.Movement.toPlaceCached, baritone.pathing.movement.Movement.toWalkIntoCached
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean playerInValidPosition() {
        // Байткод инструкций: 23
        // Вызовы методов: baritone.pathing.movement.Movement.getValidPositions, baritone.api.utils.IPlayerContext.playerFeet, java.util.Set.contains, baritone.api.IBaritone.getPathingBehavior, baritone.behavior.impl.PathingBehavior.pathStart
        // Доступ к полям: baritone.pathing.movement.Movement.ctx, baritone.pathing.movement.Movement.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void checkLoadedChunk(baritone.pathing.movement.CalculationContext arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: baritone.utils.BlockStateInterface.worldContainsLoadedChunk, java.lang.Boolean.valueOf
        // Доступ к полям: baritone.pathing.movement.CalculationContext.bsi, baritone.pathing.movement.Movement.dest, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.z, baritone.pathing.movement.Movement.calculatedWhileLoaded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set getValidPositions() {
        // Байткод инструкций: 15
        // Вызовы методов: baritone.pathing.movement.Movement.calculateValidPositions, java.util.Objects.requireNonNull
        // Доступ к полям: baritone.pathing.movement.Movement.validPositionsCached
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
