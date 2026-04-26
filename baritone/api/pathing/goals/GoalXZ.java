package baritone.api.pathing.goals;

// Декомпилировано с демаппингом из: baritone/api/pathing/goals/GoalXZ.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class GoalXZ implements baritone.api.pathing.goals.Goal {

    // ========== ПОЛЯ ==========
    private static final double SQRT_2;
    private final int z;
    private final int x;

    // ========== МЕТОДЫ ==========

    public GoalXZ(baritone.api.utils.BetterBlockPos arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: baritone.api.utils.BetterBlockPos.x, baritone.api.pathing.goals.GoalXZ.x, baritone.api.utils.BetterBlockPos.z, baritone.api.pathing.goals.GoalXZ.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GoalXZ(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: baritone.api.pathing.goals.GoalXZ.x, baritone.api.pathing.goals.GoalXZ.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isInGoal(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Доступ к полям: baritone.api.pathing.goals.GoalXZ.x, baritone.api.pathing.goals.GoalXZ.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getZ() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.api.pathing.goals.GoalXZ.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getX() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.api.pathing.goals.GoalXZ.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static double calculate(double arg0, double arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.Math.abs, baritone.api.BaritoneAPI.getSettings, java.lang.Double.doubleValue
        // Доступ к полям: baritone.api.pathing.goals.GoalXZ.SQRT_2, baritone.api.Settings.costHeuristic, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double heuristic(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: baritone.api.pathing.goals.GoalXZ.calculate
        // Доступ к полям: baritone.api.pathing.goals.GoalXZ.x, baritone.api.pathing.goals.GoalXZ.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "GoalXZ{x=%s,z=%s}"
        // Вызовы методов: baritone.api.utils.SettingsUtil.maybeCensor, java.lang.String.format
        // Доступ к полям: baritone.api.pathing.goals.GoalXZ.x, baritone.api.pathing.goals.GoalXZ.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.pathing.goals.GoalXZ fromDirection(switch.adt arg0, float arg1, double arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Math.toRadians, switch.acK.class, switch.acK.instanceof, baritone.api.pathing.goals.GoalXZ.<init>
        // Доступ к полям: switch.adt.float, switch.adt.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
