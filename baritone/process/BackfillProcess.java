package baritone.process;

// Декомпилировано с демаппингом из: baritone/process/BackfillProcess.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class BackfillProcess extends baritone.utils.BaritoneProcessHelper {

    // ========== ПОЛЯ ==========
    public java.util.HashMap blocksToReplace;

    // ========== МЕТОДЫ ==========

    private boolean lambda$toFillIn$2(switch.acA arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.process.BackfillProcess.partOfCurrentMovement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void amIBreakingABlockHMMMMMMM() {
        // Байткод инструкций: 32
        // Вызовы методов: baritone.api.utils.IPlayerContext.getSelectedBlock, java.util.Optional.isPresent, baritone.Baritone.getPathingBehavior, baritone.behavior.impl.PathingBehavior.isPathing, java.util.Optional.get
        // Доступ к полям: baritone.process.BackfillProcess.ctx, baritone.process.BackfillProcess.baritone, baritone.process.BackfillProcess.blocksToReplace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.process.PathingCommand onTick(boolean arg0, boolean arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: baritone.api.process.PathingCommand.<init>, baritone.Baritone.getInputOverrideHandler, baritone.utils.InputOverrideHandler.clearAllKeys, baritone.process.BackfillProcess.toFillIn, java.util.List.iterator и другие...
        // Доступ к полям: baritone.api.process.PathingCommandType.REQUEST_PAUSE, baritone.process.BackfillProcess.baritone, baritone.process.BackfillProcess$1.$SwitchMap$baritone$pathing$movement$MovementHelper$PlaceResult, baritone.api.utils.input.Input.CLICK_RIGHT, baritone.api.process.PathingCommandType.DEFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onLostControl() {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.onLostControl, java.util.HashMap.isEmpty, java.util.HashMap.clear
        // Доступ к полям: baritone.process.BackfillProcess.blocksToReplace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isActive() {
        // Байткод инструкций: 94
        // Строковые константы: "Backfill cannot be used with a..."
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, baritone.api.utils.IPlayerContext.world, baritone.Baritone.settings, java.lang.Boolean.booleanValue, baritone.process.BackfillProcess.logDirect и другие...
        // Доступ к полям: baritone.process.BackfillProcess.ctx, baritone.api.Settings.backfill, baritone.api.Settings$Setting.value, baritone.api.Settings.allowParkour, baritone.process.BackfillProcess.blocksToReplace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean partOfCurrentMovement(switch.acA arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: baritone.Baritone.getPathingBehavior, baritone.behavior.impl.PathingBehavior.getCurrent, baritone.pathing.path.PathExecutor.finished, baritone.pathing.path.PathExecutor.failed, baritone.pathing.path.PathExecutor.getPath
        // Доступ к полям: baritone.process.BackfillProcess.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean lambda$toFillIn$1(switch.acA arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.Baritone.getBuilderProcess, switch.zC.static, baritone.process.BuilderProcess.placementPlausible
        // Доступ к полям: baritone.process.BackfillProcess.baritone, switch.wy.XQ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String displayName0() {
        // Байткод инструкций: 2
        // Строковые константы: "Backfill"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public BackfillProcess(baritone.Baritone arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.<init>, java.util.HashMap.<init>
        // Доступ к полям: baritone.process.BackfillProcess.blocksToReplace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isTemporary() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean lambda$toFillIn$0(switch.acA arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.api.utils.IPlayerContext.world, switch.afp.getBlockState, switch.sP.default
        // Доступ к полям: baritone.process.BackfillProcess.ctx, switch.wy.VU
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double priority() {
        // Байткод инструкций: 2
        // Числовые константы: 5.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.util.List toFillIn() {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.HashMap.keySet, java.util.Set.stream, java.util.stream.Stream.filter, baritone.api.utils.IPlayerContext.playerFeet, java.util.Objects.requireNonNull
        // Доступ к полям: baritone.process.BackfillProcess.blocksToReplace, baritone.process.BackfillProcess.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
