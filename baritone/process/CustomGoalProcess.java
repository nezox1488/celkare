package baritone.process;

// Декомпилировано с демаппингом из: baritone/process/CustomGoalProcess.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class CustomGoalProcess extends baritone.utils.BaritoneProcessHelper implements baritone.api.process.ICustomGoalProcess {

    // ========== ПОЛЯ ==========
    private baritone.api.pathing.goals.Goal goal;
    private baritone.process.CustomGoalProcess$State state;

    // ========== МЕТОДЫ ==========

    public baritone.api.pathing.goals.Goal getGoal() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.process.CustomGoalProcess.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setGoal(baritone.api.pathing.goals.Goal arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: baritone.process.CustomGoalProcess.goal, baritone.process.CustomGoalProcess.state, baritone.process.CustomGoalProcess$State.NONE, baritone.process.CustomGoalProcess$State.GOAL_SET, baritone.process.CustomGoalProcess$State.EXECUTING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isActive() {
        // Байткод инструкций: 10
        // Доступ к полям: baritone.process.CustomGoalProcess.state, baritone.process.CustomGoalProcess$State.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.api.process.PathingCommand onTick(boolean arg0, boolean arg1) {
        // Байткод инструкций: 103
        // Строковые константы: "Pathing complete"
        // Вызовы методов: baritone.process.CustomGoalProcess$State.ordinal, baritone.api.process.PathingCommand.<init>, baritone.process.CustomGoalProcess.onLostControl, baritone.api.utils.IPlayerContext.playerFeet, baritone.api.pathing.goals.Goal.isInGoal и другие...
        // Доступ к полям: baritone.process.CustomGoalProcess$1.$SwitchMap$baritone$process$CustomGoalProcess$State, baritone.process.CustomGoalProcess.state, baritone.process.CustomGoalProcess.goal, baritone.api.process.PathingCommandType.CANCEL_AND_SET_GOAL, baritone.api.process.PathingCommandType.FORCE_REVALIDATE_GOAL_AND_PATH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public CustomGoalProcess(baritone.Baritone arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String displayName0() {
        // Байткод инструкций: 4
        // Доступ к полям: baritone.process.CustomGoalProcess.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void path() {
        // Байткод инструкций: 4
        // Доступ к полям: baritone.process.CustomGoalProcess$State.PATH_REQUESTED, baritone.process.CustomGoalProcess.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onLostControl() {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.onLostControl
        // Доступ к полям: baritone.process.CustomGoalProcess$State.NONE, baritone.process.CustomGoalProcess.state, baritone.process.CustomGoalProcess.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
