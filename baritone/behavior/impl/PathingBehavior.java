package baritone.behavior.impl;

// Декомпилировано с демаппингом из: baritone/behavior/impl/PathingBehavior.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class PathingBehavior extends baritone.behavior.Behavior implements baritone.api.behavior.IPathingBehavior, baritone.api.utils.Helper {

    // ========== ПОЛЯ ==========
    private final java.lang.Object pathCalcLock;
    private int ticksElapsedSoFar;
    private volatile baritone.pathing.calc.AbstractNodeCostSearch inProgress;
    private boolean pauseRequestedLastTick;
    private boolean calcFailedLastTick;
    private boolean pausedThisTick;
    private final java.util.concurrent.LinkedBlockingQueue toDispatch;
    private boolean lastAutoJump;
    private final java.lang.Object pathPlanLock;
    private baritone.pathing.movement.CalculationContext context;
    private boolean unpausedLastTick;
    private boolean cancelRequested;
    private boolean safeToCancel;
    private baritone.pathing.path.PathExecutor next;
    private baritone.pathing.path.PathExecutor current;
    private baritone.api.utils.BetterBlockPos startPosition;
    private baritone.api.utils.BetterBlockPos expectedSegmentStart;
    private baritone.api.pathing.goals.Goal goal;

    // ========== МЕТОДЫ ==========

    private void tickPath() {
        // Байткод инструкций: 460
        // Строковые константы: "Discarding next path as it doe...", "Continuing on to planned next ...", "Splicing into planned next pat..." и еще 1
        // Вызовы методов: baritone.Baritone.getInputOverrideHandler, baritone.utils.InputOverrideHandler.clearAllKeys, baritone.utils.InputOverrideHandler.getBlockBreakHelper, baritone.utils.BlockBreakHelper.stopBreakingBlock, baritone.pathing.calc.AbstractNodeCostSearch.getStart и другие...
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.pausedThisTick, baritone.behavior.impl.PathingBehavior.pauseRequestedLastTick, baritone.behavior.impl.PathingBehavior.safeToCancel, baritone.behavior.impl.PathingBehavior.unpausedLastTick, baritone.behavior.impl.PathingBehavior.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSafeToCancel() {
        // Байткод инструкций: 13
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.current, baritone.behavior.impl.PathingBehavior.safeToCancel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.pathing.path.PathExecutor getCurrent() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onTick(baritone.api.event.events.TickEvent arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: baritone.behavior.impl.PathingBehavior.dispatchEvents, baritone.api.event.events.TickEvent.getType, baritone.behavior.impl.PathingBehavior.secretInternalSegmentCancel, baritone.Baritone.getPathingControlManager, baritone.utils.PathingControlManager.cancelEverything
        // Доступ к полям: baritone.api.event.events.TickEvent$Type.OUT, baritone.behavior.impl.PathingBehavior.baritone, baritone.behavior.impl.PathingBehavior.expectedSegmentStart, baritone.behavior.impl.PathingBehavior.ticksElapsedSoFar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPathing() {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.behavior.impl.PathingBehavior.hasPath
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.pausedThisTick
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void findPathInNewThread(switch.acA arg0, boolean arg1, baritone.pathing.movement.CalculationContext arg2) {
        // Байткод инструкций: 108
        // Строковые константы: "Must be called with synchroniz...", "Already doing it", "Improper context thread safety..." и еще 1
        // Вызовы методов: java.lang.Thread.holdsLock, java.lang.IllegalStateException.<init>, baritone.behavior.impl.PathingBehavior.logDebug, baritone.Baritone.settings, java.lang.Long.longValue и другие...
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.pathCalcLock, baritone.behavior.impl.PathingBehavior.inProgress, baritone.pathing.movement.CalculationContext.safeForThreadedUse, baritone.behavior.impl.PathingBehavior.goal, baritone.behavior.impl.PathingBehavior.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.pathing.path.IPathExecutor getCurrent() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.behavior.impl.PathingBehavior.getCurrent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.pathing.path.PathExecutor getNext() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void resetEstimatedTicksToGoal(switch.acA arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.api.utils.BetterBlockPos.<init>, baritone.behavior.impl.PathingBehavior.resetEstimatedTicksToGoal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static double lambda$pathStart$0(double arg0, double arg1, baritone.api.utils.BetterBlockPos arg2) {
        // Байткод инструкций: 32
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Доступ к полям: baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void requestPause() {
        // Байткод инструкций: 4
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.pauseRequestedLastTick
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forceCancel() {
        // Байткод инструкций: 27
        // Вызовы методов: baritone.behavior.impl.PathingBehavior.cancelEverything, baritone.behavior.impl.PathingBehavior.secretInternalSegmentCancel
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.pathCalcLock, baritone.behavior.impl.PathingBehavior.inProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.pathing.goals.Goal getGoal() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean secretInternalSetGoalAndPath(baritone.api.process.PathingCommand arg0) {
        // Байткод инструкций: 111
        // Вызовы методов: baritone.behavior.impl.PathingBehavior.secretInternalSetGoal, baritone.pathing.movement.CalculationContext.<init>, baritone.api.utils.IPlayerContext.playerFeet, baritone.api.pathing.goals.Goal.isInGoal, baritone.behavior.impl.PathingBehavior.queuePathEvent и другие...
        // Доступ к полям: baritone.api.process.PathingCommand.goal, baritone.utils.PathingCommandContext.desiredCalcContext, baritone.behavior.impl.PathingBehavior.context, baritone.behavior.impl.PathingBehavior.baritone, baritone.behavior.impl.PathingBehavior.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void secretInternalSegmentCancel() {
        // Байткод инструкций: 45
        // Вызовы методов: baritone.behavior.impl.PathingBehavior.queuePathEvent, baritone.behavior.impl.PathingBehavior.getInProgress, java.util.Optional.ifPresent, baritone.Baritone.getInputOverrideHandler, baritone.utils.InputOverrideHandler.clearAllKeys
        // Доступ к полям: baritone.api.event.events.PathEvent.CANCELED, baritone.behavior.impl.PathingBehavior.pathPlanLock, baritone.behavior.impl.PathingBehavior.current, baritone.behavior.impl.PathingBehavior.next, baritone.behavior.impl.PathingBehavior.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static baritone.pathing.calc.AbstractNodeCostSearch createPathfinder(switch.acA arg0, baritone.api.pathing.goals.Goal arg1, baritone.api.pathing.calc.IPath arg2, baritone.pathing.movement.CalculationContext arg3) {
        // Байткод инструкций: 54
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, baritone.api.utils.interfaces.IGoalRenderPos.getGoalPos, switch.acA.getX, switch.acA.getZ и другие...
        // Доступ к полям: baritone.api.Settings.simplifyUnloadedYCoord, baritone.api.Settings$Setting.value, baritone.pathing.movement.CalculationContext.bsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$findPathInNewThread$2(boolean arg0, switch.acA arg1, baritone.api.pathing.goals.Goal arg2, baritone.pathing.calc.AbstractNodeCostSearch arg3, long arg4, long arg5) {
        // Байткод инструкций: 183
        // Строковые константы: "Warning: discarding orphan pat...", "Warning: discarding orphan nex...", "Warning: PathingBehaivor illeg..."
        // Вызовы методов: baritone.behavior.impl.PathingBehavior.logDebug, baritone.pathing.calc.AbstractNodeCostSearch.calculate, baritone.api.utils.PathCalculationResult.getPath, java.util.Optional.map, java.util.Optional.isPresent и другие...
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.pathPlanLock, baritone.behavior.impl.PathingBehavior.current, baritone.behavior.impl.PathingBehavior.expectedSegmentStart, baritone.api.event.events.PathEvent.CALC_FINISHED_NOW_EXECUTING, baritone.api.utils.PathCalculationResult$Type.CANCELLATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onRenderPass(baritone.api.event.events.RenderEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.utils.PathRenderer.render
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPlayerUpdate(baritone.api.event.events.PlayerUpdateEvent arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: baritone.api.event.events.PlayerUpdateEvent.getState, baritone.api.event.events.type.EventState.ordinal
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.current, baritone.behavior.impl.PathingBehavior$1.$SwitchMap$baritone$api$event$events$type$EventState, baritone.behavior.impl.PathingBehavior.mc, switch.vm.volatile, switch.v.ZH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean calcFailedLastTick() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.calcFailedLastTick
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void softCancelIfSafe() {
        // Байткод инструкций: 40
        // Вызовы методов: baritone.behavior.impl.PathingBehavior.getInProgress, java.util.Optional.ifPresent, baritone.behavior.impl.PathingBehavior.isSafeToCancel
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.pathPlanLock, baritone.behavior.impl.PathingBehavior.current, baritone.behavior.impl.PathingBehavior.next, baritone.behavior.impl.PathingBehavior.cancelRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private baritone.pathing.path.PathExecutor lambda$findPathInNewThread$1(baritone.api.pathing.calc.IPath arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.pathing.path.PathExecutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onPlayerSprintState(baritone.api.event.events.SprintStateEvent arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.behavior.impl.PathingBehavior.isPathing, baritone.pathing.path.PathExecutor.isSprinting, java.lang.Boolean.valueOf, baritone.api.event.events.SprintStateEvent.setState
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void dispatchEvents() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.ArrayList.<init>, java.util.concurrent.LinkedBlockingQueue.drainTo, java.util.ArrayList.contains, java.util.ArrayList.iterator, java.util.Iterator.hasNext
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.toDispatch, baritone.api.event.events.PathEvent.CALC_FAILED, baritone.behavior.impl.PathingBehavior.calcFailedLastTick, baritone.behavior.impl.PathingBehavior.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancelEverything() {
        // Байткод инструкций: 18
        // Вызовы методов: baritone.behavior.impl.PathingBehavior.isSafeToCancel, baritone.behavior.impl.PathingBehavior.secretInternalSegmentCancel, baritone.Baritone.getPathingControlManager, baritone.utils.PathingControlManager.cancelEverything, baritone.Baritone.getGameEventHandler
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Optional getInProgress() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Optional.ofNullable
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.inProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.pathing.movement.CalculationContext secretInternalGetCalculationContext() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void queuePathEvent(baritone.api.event.events.PathEvent arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.LinkedBlockingQueue.add
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.toDispatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancelSegmentIfSafe() {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.behavior.impl.PathingBehavior.isSafeToCancel, baritone.behavior.impl.PathingBehavior.secretInternalSegmentCancel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.api.pathing.path.IPathExecutor getNext() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.behavior.impl.PathingBehavior.getNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public PathingBehavior(baritone.Baritone arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: baritone.behavior.Behavior.<init>, java.lang.Object.<init>, java.util.concurrent.LinkedBlockingQueue.<init>
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.pathCalcLock, baritone.behavior.impl.PathingBehavior.pathPlanLock, baritone.behavior.impl.PathingBehavior.toDispatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Optional estimatedTicksToGoal() {
        // Байткод инструкций: 86
        // Вызовы методов: baritone.api.utils.IPlayerContext.playerFeet, java.util.Optional.empty, baritone.api.pathing.goals.Goal.isInGoal, baritone.behavior.impl.PathingBehavior.resetEstimatedTicksToGoal, java.lang.Double.valueOf и другие...
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.ctx, baritone.behavior.impl.PathingBehavior.goal, baritone.behavior.impl.PathingBehavior.startPosition, baritone.behavior.impl.PathingBehavior.ticksElapsedSoFar, baritone.api.utils.BetterBlockPos.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void resetEstimatedTicksToGoal() {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.behavior.impl.PathingBehavior.resetEstimatedTicksToGoal
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.expectedSegmentStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void secretInternalSetGoal(baritone.api.pathing.goals.Goal arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetEstimatedTicksToGoal(baritone.api.utils.BetterBlockPos arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.ticksElapsedSoFar, baritone.behavior.impl.PathingBehavior.startPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.utils.BetterBlockPos pathStart() {
        // Байткод инструкций: 148
        // Числовые константы: 0.5, 0.5, 0.8, 0.8
        // Вызовы методов: baritone.api.utils.IPlayerContext.playerFeet, baritone.api.utils.BetterBlockPos.down, baritone.pathing.movement.MovementHelper.canWalkOn, baritone.api.utils.IPlayerContext.player, switch.Ay.Dg и другие...
        // Доступ к полям: baritone.behavior.impl.PathingBehavior.ctx, switch.adt.float, switch.adt.class, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
