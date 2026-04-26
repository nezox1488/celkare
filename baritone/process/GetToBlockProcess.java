package baritone.process;

// Декомпилировано с демаппингом из: baritone/process/GetToBlockProcess.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class GetToBlockProcess extends baritone.utils.BaritoneProcessHelper implements baritone.api.process.IGetToBlockProcess {

    // ========== ПОЛЯ ==========
    private switch.acA start;
    private int arrivalTickCount;
    private int tickCount;
    private java.util.List blacklist;
    private baritone.api.utils.BlockOptionalMeta gettingTo;
    private java.util.List knownLocations;

    // ========== МЕТОДЫ ==========

    private boolean walkIntoInsteadOfAdjacent(switch.zC arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue
        // Доступ к полям: baritone.api.Settings.enterPortal, baritone.api.Settings$Setting.value, switch.wy.while
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 9
        // Доступ к полям: baritone.process.GetToBlockProcess.gettingTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void getToBlock(baritone.api.utils.BlockOptionalMeta arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: baritone.process.GetToBlockProcess.onLostControl, baritone.api.utils.IPlayerContext.playerFeet, java.util.ArrayList.<init>, baritone.process.GetToBlockProcess$GetToBlockCalculationContext.<init>, baritone.process.GetToBlockProcess.rescan
        // Доступ к полям: baritone.process.GetToBlockProcess.gettingTo, baritone.process.GetToBlockProcess.ctx, baritone.process.GetToBlockProcess.start, baritone.process.GetToBlockProcess.blacklist, baritone.process.GetToBlockProcess.arrivalTickCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean rightClick() {
        // Байткод инструкций: 94
        // Строковые константы: "Right click timed out", "Arrived but failed to right cl..."
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, baritone.api.utils.IPlayerContext.player, baritone.api.utils.IPlayerContext.playerController и другие...
        // Доступ к полям: baritone.process.GetToBlockProcess.knownLocations, baritone.process.GetToBlockProcess.ctx, baritone.process.GetToBlockProcess.baritone, baritone.api.utils.input.Input.CLICK_RIGHT, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static baritone.Baritone access$001(baritone.process.GetToBlockProcess arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.utils.BaritoneProcessHelper.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public GetToBlockProcess(baritone.Baritone arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.<init>
        // Доступ к полям: baritone.process.GetToBlockProcess.tickCount, baritone.process.GetToBlockProcess.arrivalTickCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean areAdjacent(switch.acA arg0, switch.acA arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: switch.acA.getX, java.lang.Math.abs, switch.acA.getY, switch.acA.getZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private baritone.api.pathing.goals.Goal createGoal(switch.acA arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: baritone.api.utils.BlockOptionalMeta.getBlock, baritone.process.GetToBlockProcess.walkIntoInsteadOfAdjacent, baritone.api.pathing.goals.GoalTwoBlocks.<init>, baritone.process.GetToBlockProcess.blockOnTopMustBeRemoved, switch.acA.up
        // Доступ к полям: baritone.process.GetToBlockProcess.gettingTo, baritone.process.GetToBlockProcess.baritone, baritone.Baritone.bsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized void rescan(java.util.List arg0, baritone.pathing.movement.CalculationContext arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: baritone.api.utils.BlockOptionalMetaLookup.<init>, java.util.Collections.emptyList, baritone.process.MineProcess.searchWorld, java.util.Objects.requireNonNull, java.util.List.removeIf
        // Доступ к полям: baritone.process.GetToBlockProcess.gettingTo, baritone.process.GetToBlockProcess.blacklist, baritone.process.GetToBlockProcess.knownLocations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean blockOnTopMustBeRemoved(switch.zC arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: baritone.process.GetToBlockProcess.rightClickOnArrival
        // Доступ к полям: switch.wy.Go, switch.wy.fP, switch.wy.Bv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void lambda$onTick$1(java.util.List arg0, baritone.pathing.movement.CalculationContext arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.process.GetToBlockProcess.rescan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean blacklistClosest() {
        // Байткод инструкций: 90
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.stream, baritone.api.utils.IPlayerContext.playerFeet, java.util.Objects.requireNonNull, java.util.Comparator.comparingDouble и другие...
        // Доступ к полям: baritone.process.GetToBlockProcess.knownLocations, baritone.process.GetToBlockProcess.ctx, baritone.process.GetToBlockProcess.blacklist
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static baritone.api.pathing.goals.Goal[] lambda$onTick$0(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean rightClickOnArrival(switch.zC arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue
        // Доступ к полям: baritone.api.Settings.rightClickContainerOnArrival, baritone.api.Settings$Setting.value, switch.wy.cI, switch.wy.Pd, switch.wy.Go
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String displayName0() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.List.isEmpty, java.util.List.size
        // Доступ к полям: baritone.process.GetToBlockProcess.knownLocations, baritone.process.GetToBlockProcess.gettingTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized baritone.api.process.PathingCommand onTick(boolean arg0, boolean arg1) {
        // Байткод инструкций: 198
        // Вызовы методов: java.util.ArrayList.<init>, baritone.process.GetToBlockProcess$GetToBlockCalculationContext.<init>, baritone.process.GetToBlockProcess.rescan, java.util.List.isEmpty, baritone.Baritone.settings и другие...
        // Доступ к полям: baritone.process.GetToBlockProcess.knownLocations, baritone.api.Settings.exploreForBlocks, baritone.api.Settings$Setting.value, baritone.process.GetToBlockProcess.start, baritone.api.process.PathingCommandType.FORCE_REVALIDATE_GOAL_AND_PATH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void onLostControl() {
        // Байткод инструкций: 19
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.onLostControl, baritone.Baritone.getInputOverrideHandler, baritone.utils.InputOverrideHandler.clearAllKeys
        // Доступ к полям: baritone.process.GetToBlockProcess.gettingTo, baritone.process.GetToBlockProcess.knownLocations, baritone.process.GetToBlockProcess.start, baritone.process.GetToBlockProcess.blacklist, baritone.process.GetToBlockProcess.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
