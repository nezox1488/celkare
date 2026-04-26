package baritone.api.behavior;

// Декомпилировано с демаппингом из: baritone/api/behavior/IPathingBehavior.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IPathingBehavior implements baritone.api.behavior.IBehavior {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Optional estimatedTicksToGoal();

    public abstract boolean cancelEverything();

    public abstract baritone.api.pathing.path.IPathExecutor getNext();

    public abstract boolean isPathing();

    public java.util.Optional ticksRemainingInSegment() {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.api.behavior.IPathingBehavior.ticksRemainingInSegment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasPath() {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.api.behavior.IPathingBehavior.getCurrent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Optional ticksRemainingInSegment(boolean arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: baritone.api.behavior.IPathingBehavior.getCurrent, java.util.Optional.empty, baritone.api.pathing.path.IPathExecutor.getPosition, baritone.api.pathing.path.IPathExecutor.getPath, baritone.api.pathing.calc.IPath.ticksRemainingFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract baritone.api.pathing.goals.Goal getGoal();

    public abstract void forceCancel();

    public java.util.Optional getPath() {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.api.behavior.IPathingBehavior.getCurrent, java.util.Optional.ofNullable, java.util.Optional.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.util.Optional getInProgress();

    public abstract baritone.api.pathing.path.IPathExecutor getCurrent();

}
