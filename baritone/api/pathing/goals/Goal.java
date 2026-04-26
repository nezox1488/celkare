package baritone.api.pathing.goals;

// Декомпилировано с демаппингом из: baritone/api/pathing/goals/Goal.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface Goal {

    // ========== МЕТОДЫ ==========

    public double heuristic(switch.acA arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: switch.acA.getX, switch.acA.getY, switch.acA.getZ, baritone.api.pathing.goals.Goal.heuristic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double heuristic() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public abstract double heuristic(int arg0, int arg1, int arg2);

    public abstract boolean isInGoal(int arg0, int arg1, int arg2);

    public boolean isInGoal(switch.acA arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: switch.acA.getX, switch.acA.getY, switch.acA.getZ, baritone.api.pathing.goals.Goal.isInGoal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
