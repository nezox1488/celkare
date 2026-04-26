package baritone.process;

// Декомпилировано с демаппингом из: baritone/process/FollowProcess.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class FollowProcess extends baritone.utils.BaritoneProcessHelper implements baritone.api.process.IFollowProcess {

    // ========== ПОЛЯ ==========
    private java.util.function.Predicate filter;
    private java.util.List cache;

    // ========== МЕТОДЫ ==========

    public void follow(java.util.function.Predicate arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: baritone.process.FollowProcess.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean followable(switch.yL arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: switch.yL.lD, baritone.api.utils.IPlayerContext.player, switch.yL.equals, baritone.api.utils.IPlayerContext.entitiesStream, java.util.Objects.requireNonNull
        // Доступ к полям: baritone.process.FollowProcess.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public FollowProcess(baritone.Baritone arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String displayName0() {
        // Байткод инструкций: 4
        // Доступ к полям: baritone.process.FollowProcess.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.function.Predicate currentFilter() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.process.FollowProcess.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onLostControl() {
        // Байткод инструкций: 7
        // Доступ к полям: baritone.process.FollowProcess.filter, baritone.process.FollowProcess.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scanWorld() {
        // Байткод инструкций: 16
        // Вызовы методов: baritone.api.utils.IPlayerContext.entitiesStream, java.util.stream.Stream.filter, java.util.stream.Stream.distinct, java.util.stream.Collectors.toList, java.util.stream.Stream.collect
        // Доступ к полям: baritone.process.FollowProcess.ctx, baritone.process.FollowProcess.filter, baritone.process.FollowProcess.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isActive() {
        // Байткод инструкций: 18
        // Вызовы методов: baritone.process.FollowProcess.scanWorld, java.util.List.isEmpty
        // Доступ к полям: baritone.process.FollowProcess.filter, baritone.process.FollowProcess.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List following() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.process.FollowProcess.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static baritone.api.pathing.goals.Goal[] lambda$onTick$0(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private baritone.api.pathing.goals.Goal towards(switch.yL arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: baritone.Baritone.settings, java.lang.Double.doubleValue, switch.yL.FR, switch.yL.ai, java.lang.Float.floatValue и другие...
        // Доступ к полям: baritone.api.Settings.followOffsetDistance, baritone.api.Settings$Setting.value, baritone.api.Settings.followOffsetDirection, switch.adt.volatile, baritone.api.Settings.followRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.process.PathingCommand onTick(boolean arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: baritone.process.FollowProcess.scanWorld, java.util.List.stream, java.util.stream.Stream.map, java.util.stream.Stream.toArray, baritone.api.pathing.goals.GoalComposite.<init>
        // Доступ к полям: baritone.process.FollowProcess.cache, baritone.api.process.PathingCommandType.REVALIDATE_GOAL_AND_PATH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
