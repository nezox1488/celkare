package baritone.api.pathing.goals;

// Декомпилировано с демаппингом из: baritone/api/pathing/goals/GoalNear.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class GoalNear implements baritone.api.pathing.goals.Goal, baritone.api.utils.interfaces.IGoalRenderPos {

    // ========== ПОЛЯ ==========
    private final int x;
    private final int y;
    private final int z;
    private final int rangeSq;

    // ========== МЕТОДЫ ==========

    public GoalNear(switch.acA arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, switch.acA.getX, switch.acA.getY, switch.acA.getZ
        // Доступ к полям: baritone.api.pathing.goals.GoalNear.x, baritone.api.pathing.goals.GoalNear.y, baritone.api.pathing.goals.GoalNear.z, baritone.api.pathing.goals.GoalNear.rangeSq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public switch.acA getGoalPos() {
        // Байткод инструкций: 10
        // Вызовы методов: switch.acA.<init>
        // Доступ к полям: baritone.api.pathing.goals.GoalNear.x, baritone.api.pathing.goals.GoalNear.y, baritone.api.pathing.goals.GoalNear.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 29
        // Строковые константы: "GoalNear{x=%s, y=%s, z=%s, ran..."
        // Вызовы методов: baritone.api.utils.SettingsUtil.maybeCensor, java.lang.Integer.valueOf, java.lang.String.format
        // Доступ к полям: baritone.api.pathing.goals.GoalNear.x, baritone.api.pathing.goals.GoalNear.y, baritone.api.pathing.goals.GoalNear.z, baritone.api.pathing.goals.GoalNear.rangeSq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double heuristic() {
        // Байткод инструкций: 113
        // Числовые константы: Infinity, -Infinity
        // Вызовы методов: java.lang.Math.sqrt, java.lang.Math.ceil, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet.<init>, baritone.api.pathing.goals.GoalNear.heuristic, baritone.api.pathing.goals.GoalNear.isInGoal и другие...
        // Доступ к полям: baritone.api.pathing.goals.GoalNear.rangeSq, baritone.api.pathing.goals.GoalNear.x, baritone.api.pathing.goals.GoalNear.y, baritone.api.pathing.goals.GoalNear.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double heuristic(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: baritone.api.pathing.goals.GoalBlock.calculate
        // Доступ к полям: baritone.api.pathing.goals.GoalNear.x, baritone.api.pathing.goals.GoalNear.y, baritone.api.pathing.goals.GoalNear.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean isInGoal(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 35
        // Доступ к полям: baritone.api.pathing.goals.GoalNear.x, baritone.api.pathing.goals.GoalNear.y, baritone.api.pathing.goals.GoalNear.z, baritone.api.pathing.goals.GoalNear.rangeSq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
