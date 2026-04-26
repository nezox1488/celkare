package baritone.api.pathing.goals;

// Декомпилировано с демаппингом из: baritone/api/pathing/goals/GoalAxis.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class GoalAxis implements baritone.api.pathing.goals.Goal {

    // ========== ПОЛЯ ==========
    private static final double SQRT_2_OVER_2;

    // ========== МЕТОДЫ ==========

    public GoalAxis() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isInGoal(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: baritone.api.BaritoneAPI.getSettings, java.lang.Integer.intValue, java.lang.Math.abs
        // Доступ к полям: baritone.api.Settings.axisHeight, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "GoalAxis"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double heuristic(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.min, java.lang.Math.max, baritone.api.BaritoneAPI.getSettings, java.lang.Double.doubleValue
        // Доступ к полям: baritone.api.pathing.goals.GoalAxis.SQRT_2_OVER_2, baritone.api.Settings.costHeuristic, baritone.api.Settings$Setting.value, baritone.api.Settings.axisHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
