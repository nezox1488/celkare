package baritone.process;

// Декомпилировано с демаппингом из: baritone/process/BuilderProcess.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class BuilderProcess extends baritone.utils.BaritoneProcessHelper implements baritone.api.process.IBuilderProcess {

    // ========== ПОЛЯ ==========
    private it.unimi.dsi.fastutil.longs.LongOpenHashSet observedCompleted;
    switch.adv origin;
    public static final java.util.Set orientationProps;
    private int numRepeats;
    public int stopAtHeight;
    private java.lang.String name;
    baritone.api.schematic.ISchematic schematic;
    private boolean paused;
    private int layer;
    java.util.List approxPlaceable;
    private int ticks;
    private java.util.HashSet incorrectPositions;
    private baritone.api.schematic.ISchematic realSchematic;

    // ========== МЕТОДЫ ==========

    private void recalcNearby(baritone.process.BuilderProcess$BuilderCalculationContext arg0) {
        // Байткод инструкций: 113
        // Вызовы методов: baritone.api.utils.IPlayerContext.playerFeet, baritone.Baritone.settings, java.lang.Integer.intValue, baritone.utils.BlockStateInterface.get0, baritone.process.BuilderProcess$BuilderCalculationContext.getSchematic и другие...
        // Доступ к полям: baritone.process.BuilderProcess.ctx, baritone.api.Settings.builderTickScanRadius, baritone.api.Settings$Setting.value, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isActive() {
        // Байткод инструкций: 9
        // Доступ к полям: baritone.process.BuilderProcess.schematic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.Optional searchForPlaceables(baritone.process.BuilderProcess$BuilderCalculationContext arg0, java.util.List arg1) {
        // Байткод инструкций: 120
        // Вызовы методов: baritone.api.utils.IPlayerContext.playerFeet, baritone.utils.BlockStateInterface.get0, baritone.process.BuilderProcess$BuilderCalculationContext.getSchematic, baritone.pathing.movement.MovementHelper.isReplaceable, baritone.process.BuilderProcess.valid и другие...
        // Доступ к полям: baritone.process.BuilderProcess.ctx, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z, baritone.process.BuilderProcess$BuilderCalculationContext.bsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$assemble$8(baritone.api.utils.BetterBlockPos arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "%s %s %s"
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format
        // Доступ к полям: baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$assemble$3(baritone.process.BuilderProcess$BuilderCalculationContext arg0, java.util.List arg1, java.util.List arg2, java.util.Map arg3, java.util.List arg4, java.util.List arg5, java.util.List arg6, baritone.api.utils.BetterBlockPos arg7) {
        // Байткод инструкций: 79
        // Вызовы методов: baritone.utils.BlockStateInterface.get0, switch.sP.default, baritone.process.BuilderProcess$BuilderCalculationContext.getSchematic, baritone.process.BuilderProcess.containsBlockState, java.util.List.add и другие...
        // Доступ к полям: baritone.process.BuilderProcess$BuilderCalculationContext.bsi, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.OptionalInt hasAnyItemThatWouldPlace(switch.sP arg0, switch.acC arg1, baritone.api.utils.Rotation arg2) {
        // Байткод инструкций: 129
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, switch.xT.get, switch.VB.case, switch.VB.package, java.lang.Float.floatValue и другие...
        // Доступ к полям: baritone.process.BuilderProcess.ctx, switch.qs.this, switch.Ys.class, switch.yL.continue, switch.sM.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$assemble$5(java.util.List arg0, java.util.List arg1, baritone.process.BuilderProcess$BuilderCalculationContext arg2, baritone.api.utils.BetterBlockPos arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: baritone.api.utils.BetterBlockPos.down, java.util.List.contains, baritone.process.BuilderProcess.placementGoal, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resume() {
        // Байткод инструкций: 4
        // Доступ к полям: baritone.process.BuilderProcess.paused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.Optional toBreakNearPlayer(baritone.process.BuilderProcess$BuilderCalculationContext arg0) {
        // Байткод инструкций: 142
        // Вызовы методов: baritone.api.utils.IPlayerContext.playerFeet, baritone.Baritone.getPathingBehavior, baritone.behavior.impl.PathingBehavior.pathStart, baritone.Baritone.settings, java.lang.Boolean.booleanValue и другие...
        // Доступ к полям: baritone.process.BuilderProcess.ctx, baritone.process.BuilderProcess.baritone, baritone.api.Settings.breakFromAbove, baritone.api.Settings$Setting.value, baritone.api.utils.BetterBlockPos.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.process.PathingCommand onTick(boolean arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 622
        // Строковые константы: "Процесс завершился", "Процесс завершился", "Unable to do it. Pausing. resu..."
        // Вызовы методов: baritone.api.process.PathingCommand.<init>, baritone.process.BuilderProcess.approxPlaceable, baritone.Baritone.getInputOverrideHandler, baritone.utils.InputOverrideHandler.isInputForcedDown, baritone.utils.InputOverrideHandler.clearAllKeys и другие...
        // Доступ к полям: baritone.api.process.PathingCommandType.SET_GOAL_AND_PATH, baritone.process.BuilderProcess.approxPlaceable, baritone.process.BuilderProcess.baritone, baritone.api.utils.input.Input.CLICK_LEFT, baritone.process.BuilderProcess.ticks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void buildOpenLitematic(int arg0) {
        // Байткод инструкций: 60
        // Строковые константы: "Schematic File could not be lo...", "No schematic currently loaded", "Litematica is not present"
        // Вызовы методов: baritone.utils.schematic.litematica.LitematicaHelper.isLitematicaPresent, baritone.utils.schematic.litematica.LitematicaHelper.hasLoadedSchematic, baritone.utils.schematic.litematica.LitematicaHelper.getName, baritone.utils.schematic.litematica.LitematicaHelper.getSchematicFile, java.io.File.toPath и другие...
        // Доступ к полям: baritone.process.BuilderProcess.origin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private baritone.api.pathing.goals.Goal placementGoal(switch.acA arg0, baritone.process.BuilderProcess$BuilderCalculationContext arg1) {
        // Байткод инструкций: 88
        // Вызовы методов: baritone.api.utils.IPlayerContext.world, switch.afp.getBlockState, switch.sP.default, baritone.process.BuilderProcess$GoalPlace.<init>, switch.acA.up и другие...
        // Доступ к полям: baritone.process.BuilderProcess.ctx, switch.wy.VU, baritone.pathing.movement.Movement.HORIZONTALS_BUT_ALSO_DOWN_____SO_EVERY_DIRECTION_EXCEPT_UP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void pause() {
        // Байткод инструкций: 4
        // Доступ к полям: baritone.process.BuilderProcess.paused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.List approxPlaceable(int arg0) {
        // Байткод инструкций: 106
        // Вызовы методов: java.util.ArrayList.<init>, baritone.api.utils.IPlayerContext.player, switch.xT.get, switch.VB.case, switch.VB.package и другие...
        // Доступ к полям: baritone.process.BuilderProcess.ctx, switch.qs.this, switch.Ys.class, switch.wy.VU, switch.sM.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int lambda$build$1(baritone.api.selection.ISelection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.api.selection.ISelection.max
        // Доступ к полям: baritone.api.utils.BetterBlockPos.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.util.Optional possibleToPlace(switch.sP arg0, int arg1, int arg2, int arg3, baritone.utils.BlockStateInterface arg4) {
        // Байткод инструкций: 211
        // Вызовы методов: switch.FV.values, baritone.api.utils.BetterBlockPos.<init>, baritone.api.utils.BetterBlockPos.offset, baritone.utils.BlockStateInterface.get0, baritone.pathing.movement.MovementHelper.isReplaceable и другие...
        // Доступ к полям: baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z, baritone.process.BuilderProcess.ctx, switch.acz.instanceof
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getApproxPlaceable() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.ArrayList.<init>
        // Доступ к полям: baritone.process.BuilderProcess.approxPlaceable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onLostControl() {
        // Байткод инструкций: 31
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.onLostControl, baritone.Baritone.settings, java.lang.Integer.intValue
        // Доступ к полям: baritone.process.BuilderProcess.incorrectPositions, baritone.process.BuilderProcess.name, baritone.process.BuilderProcess.schematic, baritone.process.BuilderProcess.realSchematic, baritone.api.Settings.startAtLayer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean valid(switch.sP arg0, switch.sP arg1, boolean arg2) {
        // Байткод инструкций: 106
        // Вызовы методов: switch.sP.default, baritone.Baritone.settings, java.lang.Boolean.booleanValue, java.util.List.contains, java.util.Collections.emptyList и другие...
        // Доступ к полям: baritone.api.Settings.okIfWater, baritone.api.Settings$Setting.value, baritone.api.Settings.okIfAir, baritone.api.Settings.buildIgnoreBlocks, baritone.api.Settings.buildIgnoreExisting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean build(java.lang.String arg0, java.io.File arg1, switch.adv arg2) {
        // Байткод инструкций: 41
        // Вызовы методов: baritone.utils.schematic.SchematicSystem.getByFile, java.util.Optional.isPresent, java.util.Optional.get, java.io.FileInputStream.<init>, baritone.api.schematic.format.ISchematicFormat.parse
        // Доступ к полям: baritone.utils.schematic.SchematicSystem.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean placementPlausible(switch.acA arg0, switch.sP arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: baritone.api.utils.IPlayerContext.world, switch.sP.catch, switch.adf.transient, switch.acA.getX, switch.acA.getY
        // Доступ к полям: baritone.process.BuilderProcess.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.sun.javafx.geom.Vec3d[] aabbSideMultipliers(switch.FV arg0) {
        // Байткод инструкций: 160
        // Числовые константы: 0.5, 0.5, 0.1, 0.5, 0.9 и еще 21
        // Вызовы методов: switch.FV.ordinal, com.sun.javafx.geom.Vec3d.<init>, switch.FV.try, switch.FV.instanceof, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: baritone.process.BuilderProcess$5.$SwitchMap$net$minecraft$util$Direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean containsBlockState(java.util.Collection arg0, switch.sP arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, baritone.process.BuilderProcess.sameBlockstate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void lambda$assemble$4(java.util.List arg0, baritone.process.BuilderProcess$BuilderCalculationContext arg1, baritone.api.utils.BetterBlockPos arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.process.BuilderProcess.breakGoal, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int lambda$build$0(baritone.api.selection.ISelection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.api.selection.ISelection.min
        // Доступ к полям: baritone.api.utils.BetterBlockPos.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void build(java.lang.String arg0, baritone.api.schematic.ISchematic arg1, switch.adv arg2) {
        // Байткод инструкций: 271
        // Строковые константы: "Poor little kitten forgot to s...", "Schematic starts at y=%s with ...", "Selection starts at y=%s and e..." и еще 1
        // Вызовы методов: baritone.Baritone.settings, java.util.Map.isEmpty, baritone.api.schematic.SubstituteSchematic.<init>, switch.adv.getX, switch.adv.getY и другие...
        // Доступ к полям: baritone.process.BuilderProcess.name, baritone.process.BuilderProcess.schematic, baritone.process.BuilderProcess.realSchematic, baritone.api.Settings.buildSubstitutes, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean recalc(baritone.process.BuilderProcess$BuilderCalculationContext arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.HashSet.<init>, baritone.process.BuilderProcess.fullRecalc, java.util.HashSet.isEmpty, baritone.process.BuilderProcess.recalcNearby
        // Доступ к полям: baritone.process.BuilderProcess.incorrectPositions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void fullRecalc(baritone.process.BuilderProcess$BuilderCalculationContext arg0) {
        // Байткод инструкций: 183
        // Вызовы методов: java.util.HashSet.<init>, baritone.api.schematic.ISchematic.heightY, baritone.api.schematic.ISchematic.lengthZ, baritone.api.schematic.ISchematic.widthX, switch.adv.getX и другие...
        // Доступ к полям: baritone.process.BuilderProcess.incorrectPositions, baritone.process.BuilderProcess.schematic, baritone.process.BuilderProcess.origin, baritone.process.BuilderProcess$BuilderCalculationContext.bsi, baritone.process.BuilderProcess.approxPlaceable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static baritone.Baritone access$000(baritone.process.BuilderProcess arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.process.BuilderProcess.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private baritone.api.pathing.goals.Goal assemble(baritone.process.BuilderProcess$BuilderCalculationContext arg0, java.util.List arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.process.BuilderProcess.assemble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void trim() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.HashSet.<init>, java.util.HashSet.removeIf, java.util.HashSet.isEmpty
        // Доступ к полям: baritone.process.BuilderProcess.incorrectPositions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private baritone.api.schematic.ISchematic applyMapArtAndSelection(switch.adv arg0, baritone.api.schematic.IStaticSchematic arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, baritone.utils.schematic.MapArtSchematic.<init>, baritone.Baritone.getSelectionManager, baritone.selection.SelectionManager.getSelections
        // Доступ к полям: baritone.api.Settings.mapArtMode, baritone.api.Settings$Setting.value, baritone.api.Settings.buildOnlySelection, baritone.process.BuilderProcess.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public switch.sP placeAt(int arg0, int arg1, int arg2, switch.sP arg3) {
        // Байткод инструкций: 60
        // Вызовы методов: baritone.process.BuilderProcess.isActive, switch.adv.getX, switch.adv.getY, switch.adv.getZ, baritone.api.schematic.ISchematic.inSchematic и другие...
        // Доступ к полям: baritone.process.BuilderProcess.schematic, baritone.process.BuilderProcess.origin, baritone.process.BuilderProcess.approxPlaceable, switch.wy.VU
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private baritone.api.pathing.goals.Goal breakGoal(switch.acA arg0, baritone.process.BuilderProcess$BuilderCalculationContext arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, switch.acA.up, baritone.utils.BlockStateInterface.get0, switch.sP.default
        // Доступ к полям: baritone.api.Settings.goalBreakFromAbove, baritone.api.Settings$Setting.value, baritone.process.BuilderProcess$BuilderCalculationContext.bsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$assemble$6(java.util.List arg0, baritone.api.utils.BetterBlockPos arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.api.utils.BetterBlockPos.up, baritone.api.pathing.goals.GoalBlock.<init>, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPaused() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.process.BuilderProcess.paused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String lambda$assemble$7(java.util.Map$Entry arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "%sx %s"
        // Вызовы методов: java.util.Map$Entry.getValue, java.util.Map$Entry.getKey, java.lang.String.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean sameBlockstate(switch.sP arg0, switch.sP arg1) {
        // Байткод инструкций: 73
        // Вызовы методов: switch.sP.default, baritone.Baritone.settings, java.lang.Boolean.booleanValue, java.util.List.isEmpty, java.lang.Object.equals и другие...
        // Доступ к полям: baritone.api.Settings.buildIgnoreDirection, baritone.api.Settings$Setting.value, baritone.api.Settings.buildIgnoreProperties, baritone.process.BuilderProcess.orientationProps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private baritone.api.pathing.goals.Goal assemble(baritone.process.BuilderProcess$BuilderCalculationContext arg0, java.util.List arg1, boolean arg2) {
        // Байткод инструкций: 135
        // Строковые константы: "Missing materials for at least...", "\n", "Unreplaceable liquids at at le..." и еще 1
        // Вызовы методов: java.util.ArrayList.<init>, java.util.HashMap.<init>, java.util.HashSet.forEach, java.util.List.forEach, java.util.List.isEmpty и другие...
        // Доступ к полям: baritone.process.BuilderProcess.incorrectPositions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void buildOpenSchematic() {
        // Байткод инструкций: 74
        // Строковые константы: "No schematic currently open", "Schematica is not present"
        // Вызовы методов: baritone.utils.schematic.schematica.SchematicaHelper.isSchematicaPresent, baritone.utils.schematic.schematica.SchematicaHelper.getOpenSchematic, java.util.Optional.isPresent, java.util.Optional.get, switch.CD.volatile и другие...
        // Доступ к полям: baritone.api.Settings.mapArtMode, baritone.api.Settings$Setting.value, baritone.api.Settings.buildOnlySelection, baritone.process.BuilderProcess.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearArea(switch.acA arg0, switch.acA arg1) {
        // Байткод инструкций: 59
        // Строковые константы: "clear area"
        // Вызовы методов: switch.acA.getX, java.lang.Math.min, switch.acA.getY, switch.acA.getZ, switch.acA.<init> и другие...
        // Доступ к полям: switch.wy.VU
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.process.PathingCommand onTick(boolean arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.process.BuilderProcess.onTick
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean lambda$trim$2(baritone.api.utils.BetterBlockPos arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 200.0
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, switch.Ay.Jp, switch.Ay.oz, switch.Ay.vk, baritone.api.utils.BetterBlockPos.distanceSq
        // Доступ к полям: baritone.process.BuilderProcess.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public BuilderProcess(baritone.Baritone arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.<init>
        // Доступ к полям: baritone.process.BuilderProcess.stopAtHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String displayName0() {
        // Байткод инструкций: 11
        // Строковые константы: "Builder Paused"
        // Доступ к полям: baritone.process.BuilderProcess.paused, baritone.process.BuilderProcess.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
