package baritone.api.pathing.goals;

// Декомпилировано с демаппингом из: baritone/api/pathing/goals/GoalStrictDirection.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class GoalStrictDirection implements baritone.api.pathing.goals.Goal {

    // ========== ПОЛЯ ==========
    public final int field1;
    public final int field2;
    public final int z;
    public final int y;
    public final int x;

    // ========== МЕТОДЫ ==========

    public GoalStrictDirection(switch.acA arg0, switch.FV arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.<init>, switch.acA.getX, switch.acA.getY, switch.acA.getZ, switch.FV.try
        // Доступ к полям: baritone.api.pathing.goals.GoalStrictDirection.x, baritone.api.pathing.goals.GoalStrictDirection.y, baritone.api.pathing.goals.GoalStrictDirection.z, baritone.api.pathing.goals.GoalStrictDirection.dx, baritone.api.pathing.goals.GoalStrictDirection.dz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double heuristic(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.Math.abs и другие...
        // Доступ к полям: baritone.api.pathing.goals.GoalStrictDirection.x, baritone.api.pathing.goals.GoalStrictDirection.dx, baritone.api.pathing.goals.GoalStrictDirection.z, baritone.api.pathing.goals.GoalStrictDirection.dz, baritone.api.pathing.goals.GoalStrictDirection.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 35
        // Строковые константы: "GoalStrictDirection{x=%s, y=%s..."
        // Вызовы методов: baritone.api.utils.SettingsUtil.maybeCensor, java.lang.String.format
        // Доступ к полям: baritone.api.pathing.goals.GoalStrictDirection.x, baritone.api.pathing.goals.GoalStrictDirection.y, baritone.api.pathing.goals.GoalStrictDirection.z, baritone.api.pathing.goals.GoalStrictDirection.dx, baritone.api.pathing.goals.GoalStrictDirection.dz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isInGoal(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double heuristic() {
        // Байткод инструкций: 2
        // Числовые константы: -Infinity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
