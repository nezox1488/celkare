package baritone.api.pathing.calc;

// Декомпилировано с демаппингом из: baritone/api/pathing/calc/IPath.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IPath {

    // ========== МЕТОДЫ ==========

    public abstract int getNumNodesConsidered();

    public baritone.api.pathing.calc.IPath cutoffAtLoadedChunks(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.utils.BetterBlockPos getSrc() {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.api.pathing.calc.IPath.positions, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract baritone.api.pathing.goals.Goal getGoal();

    public abstract java.util.List movements();

    public abstract java.util.List positions();

    public baritone.api.pathing.calc.IPath postProcess() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sanityCheck() {
        // Байткод инструкций: 118
        // Строковые константы: "Start node does not equal firs...", "End node does not equal last p...", "Size of path array is unexpect..." и еще 3
        // Вызовы методов: baritone.api.pathing.calc.IPath.positions, baritone.api.pathing.calc.IPath.movements, baritone.api.pathing.calc.IPath.getSrc, java.util.List.get, baritone.api.utils.BetterBlockPos.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double ticksRemainingFrom(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: baritone.api.pathing.calc.IPath.movements, java.util.List.size, java.util.List.get, baritone.api.pathing.movement.IMovement.getCost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int length() {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.api.pathing.calc.IPath.positions, java.util.List.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public baritone.api.utils.BetterBlockPos getDest() {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.pathing.calc.IPath.positions, java.util.List.size, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.pathing.calc.IPath staticCutoff(baritone.api.pathing.goals.Goal arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
