package baritone.api.pathing.goals;

// Декомпилировано с демаппингом из: baritone/api/pathing/goals/GoalInverted.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class GoalInverted implements baritone.api.pathing.goals.Goal {

    // ========== ПОЛЯ ==========
    public final baritone.api.pathing.goals.Goal origin;

    // ========== МЕТОДЫ ==========

    public java.lang.String toString() {
        // Байткод инструкций: 11
        // Строковые константы: "GoalInverted{%s}"
        // Вызовы методов: java.lang.Object.toString, java.lang.String.format
        // Доступ к полям: baritone.api.pathing.goals.GoalInverted.origin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double heuristic() {
        // Байткод инструкций: 2
        // Числовые константы: -Infinity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean isInGoal(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double heuristic(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.api.pathing.goals.Goal.heuristic
        // Доступ к полям: baritone.api.pathing.goals.GoalInverted.origin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public GoalInverted(baritone.api.pathing.goals.Goal arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: baritone.api.pathing.goals.GoalInverted.origin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
