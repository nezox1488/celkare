package baritone.api.pathing.goals;

// Декомпилировано с демаппингом из: baritone/api/pathing/goals/GoalYLevel.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class GoalYLevel implements baritone.api.pathing.goals.Goal, baritone.api.pathing.movement.ActionCosts {

    // ========== ПОЛЯ ==========
    public final int level;

    // ========== МЕТОДЫ ==========

    public GoalYLevel(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: baritone.api.pathing.goals.GoalYLevel.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double heuristic(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.pathing.goals.GoalYLevel.calculate
        // Доступ к полям: baritone.api.pathing.goals.GoalYLevel.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double calculate(int arg0, int arg1) {
        // Байткод инструкций: 28
        // Числовые константы: 2.0
        // Доступ к полям: baritone.api.pathing.goals.GoalYLevel.FALL_N_BLOCKS_COST, baritone.api.pathing.goals.GoalYLevel.JUMP_ONE_BLOCK_COST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean isInGoal(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 10
        // Доступ к полям: baritone.api.pathing.goals.GoalYLevel.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 11
        // Строковые константы: "GoalYLevel{y=%s}"
        // Вызовы методов: baritone.api.utils.SettingsUtil.maybeCensor, java.lang.String.format
        // Доступ к полям: baritone.api.pathing.goals.GoalYLevel.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
