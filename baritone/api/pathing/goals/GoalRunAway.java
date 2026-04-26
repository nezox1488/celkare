package baritone.api.pathing.goals;

// Декомпилировано с демаппингом из: baritone/api/pathing/goals/GoalRunAway.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class GoalRunAway implements baritone.api.pathing.goals.Goal {

    // ========== ПОЛЯ ==========
    private final switch.acA[] from;
    private final int distanceSq;
    private final java.lang.Integer maintainY;

    // ========== МЕТОДЫ ==========

    public GoalRunAway(double arg0, java.lang.Integer arg1, switch.acA[] arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: baritone.api.pathing.goals.GoalRunAway.from, baritone.api.pathing.goals.GoalRunAway.distanceSq, baritone.api.pathing.goals.GoalRunAway.maintainY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double heuristic() {
        // Байткод инструкций: 165
        // Числовые константы: 2147483647, 2147483647, 2147483647, -2147483648, -2147483648 и еще 3
        // Вызовы методов: java.lang.Math.sqrt, java.lang.Math.ceil, switch.acA.getX, java.lang.Math.min, switch.acA.getY и другие...
        // Доступ к полям: baritone.api.pathing.goals.GoalRunAway.distanceSq, baritone.api.pathing.goals.GoalRunAway.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double heuristic(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 61
        // Числовые константы: 1.7976931348623157E308, 0.6, 1.5
        // Вызовы методов: switch.acA.getX, switch.acA.getZ, baritone.api.pathing.goals.GoalXZ.calculate, java.lang.Integer.intValue, baritone.api.pathing.goals.GoalYLevel.calculate и другие...
        // Доступ к полям: baritone.api.pathing.goals.GoalRunAway.from, baritone.api.pathing.goals.GoalRunAway.maintainY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 27
        // Строковые константы: "GoalRunAwayFromMaintainY y=%s,..."
        // Вызовы методов: java.lang.Integer.intValue, baritone.api.utils.SettingsUtil.maybeCensor, java.util.Arrays.asList, java.lang.String.format
        // Доступ к полям: baritone.api.pathing.goals.GoalRunAway.maintainY, baritone.api.pathing.goals.GoalRunAway.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isInGoal(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.lang.Integer.intValue, switch.acA.getX, switch.acA.getZ и другие...
        // Доступ к полям: baritone.api.pathing.goals.GoalRunAway.maintainY, baritone.api.pathing.goals.GoalRunAway.from, baritone.api.pathing.goals.GoalRunAway.distanceSq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public GoalRunAway(double arg0, switch.acA[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.api.pathing.goals.GoalRunAway.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
