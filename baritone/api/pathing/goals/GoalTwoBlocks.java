package baritone.api.pathing.goals;

// Декомпилировано с демаппингом из: baritone/api/pathing/goals/GoalTwoBlocks.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class GoalTwoBlocks implements baritone.api.pathing.goals.Goal, baritone.api.utils.interfaces.IGoalRenderPos {

    // ========== ПОЛЯ ==========
    protected final int x;
    protected final int y;
    protected final int z;

    // ========== МЕТОДЫ ==========

    public GoalTwoBlocks(switch.acA arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: switch.acA.getX, switch.acA.getY, switch.acA.getZ, baritone.api.pathing.goals.GoalTwoBlocks.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 23
        // Строковые константы: "GoalTwoBlocks{x=%s,y=%s,z=%s}"
        // Вызовы методов: baritone.api.utils.SettingsUtil.maybeCensor, java.lang.String.format
        // Доступ к полям: baritone.api.pathing.goals.GoalTwoBlocks.x, baritone.api.pathing.goals.GoalTwoBlocks.y, baritone.api.pathing.goals.GoalTwoBlocks.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isInGoal(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 25
        // Доступ к полям: baritone.api.pathing.goals.GoalTwoBlocks.x, baritone.api.pathing.goals.GoalTwoBlocks.y, baritone.api.pathing.goals.GoalTwoBlocks.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double heuristic(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: baritone.api.pathing.goals.GoalBlock.calculate
        // Доступ к полям: baritone.api.pathing.goals.GoalTwoBlocks.x, baritone.api.pathing.goals.GoalTwoBlocks.y, baritone.api.pathing.goals.GoalTwoBlocks.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public switch.acA getGoalPos() {
        // Байткод инструкций: 10
        // Вызовы методов: switch.acA.<init>
        // Доступ к полям: baritone.api.pathing.goals.GoalTwoBlocks.x, baritone.api.pathing.goals.GoalTwoBlocks.y, baritone.api.pathing.goals.GoalTwoBlocks.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public GoalTwoBlocks(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: baritone.api.pathing.goals.GoalTwoBlocks.x, baritone.api.pathing.goals.GoalTwoBlocks.y, baritone.api.pathing.goals.GoalTwoBlocks.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
