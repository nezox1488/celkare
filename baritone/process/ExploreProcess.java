package baritone.process;

// Декомпилировано с демаппингом из: baritone/process/ExploreProcess.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class ExploreProcess extends baritone.utils.BaritoneProcessHelper implements baritone.api.process.IExploreProcess {

    // ========== ПОЛЯ ==========
    private int distanceCompleted;
    private switch.acA explorationOrigin;
    private baritone.process.ExploreProcess$IChunkFilter filter;

    // ========== МЕТОДЫ ==========

    public boolean isActive() {
        // Байткод инструкций: 9
        // Доступ к полям: baritone.process.ExploreProcess.explorationOrigin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private baritone.api.pathing.goals.Goal[] closestUncachedChunks(switch.acA arg0, baritone.process.ExploreProcess$IChunkFilter arg1) {
        // Байткод инструкций: 193
        // Вызовы методов: switch.acA.getX, switch.acA.getZ, baritone.process.ExploreProcess$IChunkFilter.countRemain, baritone.Baritone.settings, java.lang.Integer.intValue и другие...
        // Доступ к полям: baritone.api.Settings.exploreChunkSetMinimumSize, baritone.api.Settings$Setting.value, baritone.api.Settings.worldExploringChunkOffset, baritone.process.ExploreProcess.distanceCompleted, baritone.process.ExploreProcess$2.$SwitchMap$baritone$process$ExploreProcess$Status
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static baritone.api.pathing.goals.Goal createGoal(int arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: baritone.Baritone.settings, java.lang.Integer.intValue, baritone.api.pathing.goals.GoalXZ.<init>, baritone.process.ExploreProcess$1.<init>
        // Доступ к полям: baritone.api.Settings.exploreMaintainY, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void applyJsonFilter(java.nio.file.Path arg0, boolean arg1) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.process.ExploreProcess$JsonChunkFilter.<init>
        // Доступ к полям: baritone.process.ExploreProcess.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String displayName0() {
        // Байткод инструкций: 15
        // Вызовы методов: baritone.process.ExploreProcess.calcFilter, baritone.process.ExploreProcess.closestUncachedChunks, baritone.api.pathing.goals.GoalComposite.<init>
        // Доступ к полям: baritone.process.ExploreProcess.explorationOrigin, baritone.process.ExploreProcess.distanceCompleted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onLostControl() {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.onLostControl
        // Доступ к полям: baritone.process.ExploreProcess.explorationOrigin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.process.ExploreProcess$IChunkFilter calcFilter() {
        // Байткод инструкций: 24
        // Вызовы методов: baritone.process.ExploreProcess$BaritoneChunkCache.<init>, baritone.process.ExploreProcess$EitherChunk.<init>
        // Доступ к полям: baritone.process.ExploreProcess.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static baritone.Baritone access$000(baritone.process.ExploreProcess arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.process.ExploreProcess.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void explore(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: switch.acA.<init>
        // Доступ к полям: baritone.process.ExploreProcess.explorationOrigin, baritone.process.ExploreProcess.distanceCompleted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static baritone.api.pathing.goals.Goal[] lambda$closestUncachedChunks$1(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ExploreProcess(baritone.Baritone arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.process.PathingCommand onTick(boolean arg0, boolean arg1) {
        // Байткод инструкций: 79
        // Строковые константы: "Failed", "Exploration failed", "Explored all chunks" и еще 2
        // Вызовы методов: baritone.process.ExploreProcess.logDirect, baritone.Baritone.settings, java.lang.Boolean.booleanValue, baritone.process.ExploreProcess.logNotification, baritone.process.ExploreProcess.onLostControl и другие...
        // Доступ к полям: baritone.api.Settings.notificationOnExploreFinished, baritone.api.Settings$Setting.value, baritone.api.Settings.disableCompletionCheck, baritone.process.ExploreProcess.explorationOrigin, baritone.api.process.PathingCommandType.REQUEST_PAUSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static baritone.api.pathing.goals.Goal lambda$closestUncachedChunks$0(switch.acA arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: switch.acA.getX, switch.acA.getZ, baritone.process.ExploreProcess.createGoal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
