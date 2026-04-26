package baritone.api.process;

// Декомпилировано с демаппингом из: baritone/api/process/ICustomGoalProcess.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface ICustomGoalProcess implements baritone.api.process.IBaritoneProcess {

    // ========== МЕТОДЫ ==========

    public abstract void setGoal(baritone.api.pathing.goals.Goal arg0);

    public abstract void path();

    public void setGoalAndPath(baritone.api.pathing.goals.Goal arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.api.process.ICustomGoalProcess.setGoal, baritone.api.process.ICustomGoalProcess.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract baritone.api.pathing.goals.Goal getGoal();

}
