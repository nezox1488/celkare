package baritone.process;

// Декомпилировано с демаппингом из: baritone/process/MineProcess.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class MineProcess extends baritone.utils.BaritoneProcessHelper implements baritone.api.process.IMineProcess {

    // ========== ПОЛЯ ==========
    private java.util.Map anticipatedDrops;
    private int desiredQuantity;
    private java.util.List blacklist;
    private int tickCount;
    private baritone.api.utils.BlockOptionalMetaLookup filter;
    private java.util.List knownOreLocations;
    private baritone.api.pathing.goals.GoalRunAway branchPointRunaway;
    private static final int ORE_LOCATIONS_COUNT = 64;
    private switch.acA branchPoint;

    // ========== МЕТОДЫ ==========

    private boolean lambda$onTick$2(switch.acA arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: switch.acA.getX, baritone.api.utils.IPlayerContext.playerFeet, baritone.api.utils.BetterBlockPos.getX, switch.acA.getZ, baritone.api.utils.BetterBlockPos.getZ
        // Доступ к полям: baritone.process.MineProcess.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.util.List searchWorld(baritone.pathing.movement.CalculationContext arg0, baritone.api.utils.BlockOptionalMetaLookup arg1, int arg2, java.util.List arg3, java.util.List arg4, java.util.List arg5) {
        // Байткод инструкций: 108
        // Вызовы методов: java.util.ArrayList.<init>, baritone.api.utils.BlockOptionalMetaLookup.blocks, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: baritone.cache.CachedChunk.BLOCKS_TO_KEEP_TRACK_OF, baritone.pathing.movement.CalculationContext.baritone, baritone.pathing.movement.CalculationContext.worldData, baritone.api.Settings.maxCachedWorldScanCount, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$updateLoucaSystem$5(java.util.Map arg0, switch.acA arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.contains, java.lang.System.currentTimeMillis, baritone.Baritone.settings, java.lang.Long.longValue, java.lang.Long.valueOf
        // Доступ к полям: baritone.process.MineProcess.knownOreLocations, baritone.api.Settings.mineDropLoiterDurationMSThanksLouca, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private baritone.api.utils.BlockOptionalMetaLookup filterFilter() {
        // Байткод инструкций: 41
        // Строковые константы: "Unable to mine when allowBreak..."
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, baritone.api.utils.BlockOptionalMetaLookup.blocks, java.util.List.stream, java.util.stream.Stream.filter
        // Доступ к полям: baritone.process.MineProcess.filter, baritone.api.Settings.allowBreak, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$filterFilter$16(baritone.api.utils.BlockOptionalMeta arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.Baritone.settings, baritone.api.utils.BlockOptionalMeta.getBlock, java.util.List.contains
        // Доступ к полям: baritone.api.Settings.allowBreakAnyway, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$prune$9(java.util.List arg0, baritone.api.utils.BlockOptionalMetaLookup arg1, baritone.pathing.movement.CalculationContext arg2, switch.acA arg3) {
        // Байткод инструкций: 39
        // Числовые константы: 9.0
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, switch.acA.distanceSq, switch.acA.getX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean plausibleToBreak(baritone.pathing.movement.CalculationContext arg0, switch.acA arg1) {
        // Байткод инструкций: 42
        // Числовые константы: 1000000.0
        // Вызовы методов: switch.acA.getX, switch.acA.getY, switch.acA.getZ, baritone.utils.BlockStateInterface.get0, baritone.pathing.movement.MovementHelper.getMiningDurationTicks
        // Доступ к полям: baritone.pathing.movement.CalculationContext.bsi, switch.wy.jj
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$prune$12(baritone.pathing.movement.CalculationContext arg0, switch.acA arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, baritone.process.MineProcess.isNextToAir
        // Доступ к полям: baritone.api.Settings.allowOnlyExposedOres, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$prune$10(baritone.pathing.movement.CalculationContext arg0, baritone.api.utils.BlockOptionalMetaLookup arg1, java.util.List arg2, switch.acA arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: switch.acA.getX, switch.acA.getZ, baritone.utils.BlockStateInterface.worldContainsLoadedChunk, switch.acA.getY, baritone.pathing.movement.CalculationContext.get
        // Доступ к полям: baritone.pathing.movement.CalculationContext.bsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void mineByName(int arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.api.utils.BlockOptionalMetaLookup.<init>, baritone.process.MineProcess.mine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateLoucaSystem() {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.HashMap.<init>, baritone.api.utils.IPlayerContext.getSelectedBlock, java.util.Optional.ifPresent, java.util.Map.keySet, java.util.Set.iterator
        // Доступ к полям: baritone.process.MineProcess.anticipatedDrops, baritone.process.MineProcess.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean lambda$prune$15(java.util.List arg0, switch.acA arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$addNearby$8(switch.acA arg0, switch.acA arg1) {
        // Байткод инструкций: 12
        // Числовые константы: 2.0
        // Вызовы методов: switch.acA.distanceSq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isNextToAir(baritone.pathing.movement.CalculationContext arg0, switch.acA arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: baritone.Baritone.settings, java.lang.Integer.intValue, java.lang.Math.abs, switch.acA.getX, switch.acA.getY и другие...
        // Доступ к полям: baritone.api.Settings.allowOnlyExposedOresDistance, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean lambda$onTick$3(switch.acA arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: switch.acA.getY, baritone.api.utils.IPlayerContext.playerFeet, baritone.api.utils.BetterBlockPos.getY
        // Доступ к полям: baritone.process.MineProcess.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$prune$14(switch.acA arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: switch.acA.getY, baritone.Baritone.settings, java.lang.Integer.intValue
        // Доступ к полям: baritone.api.Settings.maxYLevelWhileMining, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean lambda$onTick$0(switch.VB arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.utils.BlockOptionalMetaLookup.has
        // Доступ к полям: baritone.process.MineProcess.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$prune$11(baritone.pathing.movement.CalculationContext arg0, switch.acA arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.process.MineProcess.plausibleToBreak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private baritone.api.pathing.goals.Goal coalesce(switch.acA arg0, java.util.List arg1, baritone.pathing.movement.CalculationContext arg2) {
        // Байткод инструкций: 101
        // Вызовы методов: switch.acA.up, baritone.utils.BlockStateInterface.get0, switch.sP.default, baritone.Baritone.settings, java.lang.Boolean.booleanValue и другие...
        // Доступ к полям: baritone.process.MineProcess.baritone, baritone.Baritone.bsi, baritone.api.Settings.forceInternalMining, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private baritone.api.process.PathingCommand updateGoal() {
        // Байткод инструкций: 122
        // Вызовы методов: baritone.process.MineProcess.filterFilter, baritone.Baritone.settings, java.lang.Boolean.booleanValue, java.util.List.isEmpty, baritone.pathing.movement.CalculationContext.<init> и другие...
        // Доступ к полям: baritone.api.Settings.legitMine, baritone.api.Settings$Setting.value, baritone.process.MineProcess.knownOreLocations, baritone.process.MineProcess.baritone, baritone.process.MineProcess.blacklist
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public MineProcess(baritone.Baritone arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$onTick$1(java.util.List arg0, baritone.pathing.movement.CalculationContext arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.process.MineProcess.rescan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.process.PathingCommand onTick(boolean arg0, boolean arg1) {
        // Байткод инструкций: 298
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, switch.xT.stream, java.util.stream.Stream.filter, java.util.stream.Stream.mapToInt, java.util.stream.IntStream.sum и другие...
        // Доступ к полям: baritone.process.MineProcess.desiredQuantity, baritone.process.MineProcess.ctx, switch.qs.this, switch.Ys.class, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private baritone.api.pathing.goals.Goal lambda$updateGoal$6(java.util.List arg0, baritone.pathing.movement.CalculationContext arg1, switch.acA arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.process.MineProcess.coalesce
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean addNearby() {
        // Байткод инструкций: 135
        // Числовые константы: 20.0
        // Вызовы методов: baritone.process.MineProcess.droppedItemsScan, java.util.List.addAll, baritone.api.utils.IPlayerContext.playerFeet, baritone.utils.BlockStateInterface.<init>, baritone.process.MineProcess.filterFilter и другие...
        // Доступ к полям: baritone.process.MineProcess.knownOreLocations, baritone.process.MineProcess.ctx, baritone.api.Settings.legitMineIncludeDiagonals, baritone.api.Settings$Setting.value, baritone.process.MineProcess.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List droppedItemsScan() {
        // Байткод инструкций: 60
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, java.util.Collections.emptyList, java.util.ArrayList.<init>, baritone.api.utils.IPlayerContext.world и другие...
        // Доступ к полям: baritone.api.Settings.mineScanDroppedItems, baritone.api.Settings$Setting.value, baritone.process.MineProcess.ctx, baritone.process.MineProcess.filter, baritone.process.MineProcess.anticipatedDrops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$prune$13(switch.acA arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: switch.acA.getY, baritone.Baritone.settings, java.lang.Integer.intValue
        // Доступ к полям: baritone.api.Settings.minYLevelWhileMining, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean internalMiningGoal(switch.acA arg0, baritone.pathing.movement.CalculationContext arg1, java.util.List arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.List.contains, baritone.utils.BlockStateInterface.get0, baritone.Baritone.settings, java.lang.Boolean.booleanValue, switch.sP.default
        // Доступ к полям: baritone.pathing.movement.CalculationContext.bsi, baritone.api.Settings.internalMiningAirException, baritone.api.Settings$Setting.value, baritone.process.MineProcess.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 9
        // Доступ к полям: baritone.process.MineProcess.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static baritone.api.pathing.goals.Goal[] lambda$updateGoal$7(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void rescan(java.util.List arg0, baritone.pathing.movement.CalculationContext arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: baritone.process.MineProcess.filterFilter, baritone.Baritone.settings, java.lang.Boolean.booleanValue, baritone.process.MineProcess.droppedItemsScan, baritone.process.MineProcess.searchWorld и другие...
        // Доступ к полям: baritone.api.Settings.legitMine, baritone.api.Settings$Setting.value, baritone.process.MineProcess.blacklist, baritone.api.Settings.exploreForBlocks, baritone.api.Settings.notificationOnMineFail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.List prune(baritone.pathing.movement.CalculationContext arg0, java.util.List arg1, baritone.api.utils.BlockOptionalMetaLookup arg2, int arg3, java.util.List arg4, java.util.List arg5) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.List.removeIf, java.util.List.stream, java.util.stream.Stream.distinct, java.util.stream.Stream.filter, baritone.pathing.movement.CalculationContext.getBaritone и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onLostControl() {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.onLostControl, baritone.process.MineProcess.mine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String displayName0() {
        // Байткод инструкций: 4
        // Доступ к полям: baritone.process.MineProcess.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean lambda$onTick$4(switch.acA arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: baritone.utils.BlockStateInterface.get, switch.sP.default
        // Доступ к полям: baritone.process.MineProcess.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static baritone.api.utils.BlockOptionalMeta[] lambda$filterFilter$17(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void mine(int arg0, baritone.api.utils.BlockOptionalMetaLookup arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: baritone.process.MineProcess.filterFilter, java.util.ArrayList.<init>, java.util.HashMap.<init>, baritone.pathing.movement.CalculationContext.<init>, baritone.process.MineProcess.rescan
        // Доступ к полям: baritone.process.MineProcess.filter, baritone.process.MineProcess.desiredQuantity, baritone.process.MineProcess.knownOreLocations, baritone.process.MineProcess.blacklist, baritone.process.MineProcess.branchPoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
