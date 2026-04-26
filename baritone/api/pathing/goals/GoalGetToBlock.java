package baritone.api.pathing.goals;

// Декомпилировано с демаппингом из: baritone/api/pathing/goals/GoalGetToBlock.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class GoalGetToBlock implements baritone.api.pathing.goals.Goal, baritone.api.utils.interfaces.IGoalRenderPos {

    // ========== ПОЛЯ ==========
    public final int x;
    public final int y;
    public final int z;

    // ========== МЕТОДЫ ==========

    public GoalGetToBlock(switch.acA arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, switch.acA.getX, switch.acA.getY, switch.acA.getZ
        // Доступ к полям: baritone.api.pathing.goals.GoalGetToBlock.x, baritone.api.pathing.goals.GoalGetToBlock.y, baritone.api.pathing.goals.GoalGetToBlock.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public switch.acA getGoalPos() {
        // Байткод инструкций: 10
        // Вызовы методов: switch.acA.<init>
        // Доступ к полям: baritone.api.pathing.goals.GoalGetToBlock.x, baritone.api.pathing.goals.GoalGetToBlock.y, baritone.api.pathing.goals.GoalGetToBlock.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 23
        // Строковые константы: "GoalGetToBlock{x=%s,y=%s,z=%s}"
        // Вызовы методов: baritone.api.utils.SettingsUtil.maybeCensor, java.lang.String.format
        // Доступ к полям: baritone.api.pathing.goals.GoalGetToBlock.x, baritone.api.pathing.goals.GoalGetToBlock.y, baritone.api.pathing.goals.GoalGetToBlock.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double heuristic(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: baritone.api.pathing.goals.GoalBlock.calculate
        // Доступ к полям: baritone.api.pathing.goals.GoalGetToBlock.x, baritone.api.pathing.goals.GoalGetToBlock.y, baritone.api.pathing.goals.GoalGetToBlock.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean isInGoal(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.Math.abs
        // Доступ к полям: baritone.api.pathing.goals.GoalGetToBlock.x, baritone.api.pathing.goals.GoalGetToBlock.y, baritone.api.pathing.goals.GoalGetToBlock.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
