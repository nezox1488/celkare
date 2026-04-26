package baritone.pathing.calc;

// Декомпилировано с демаппингом из: baritone/pathing/calc/Path.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

class Path extends baritone.utils.pathing.PathBase {

    // ========== ПОЛЯ ==========
    private final baritone.api.pathing.goals.Goal goal;
    private final java.util.List path;
    private final baritone.pathing.movement.CalculationContext context;
    private volatile boolean verified;
    private final java.util.List nodes;
    private final int numNodes;
    private final java.util.List movements;
    private final baritone.api.utils.BetterBlockPos start;
    private final baritone.api.utils.BetterBlockPos end;

    // ========== МЕТОДЫ ==========

    public baritone.api.pathing.calc.IPath postProcess() {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.IllegalStateException.<init>, baritone.pathing.calc.Path.assembleMovements, java.util.List.forEach, baritone.pathing.calc.Path.movements, java.util.List.size
        // Доступ к полям: baritone.pathing.calc.Path.verified, baritone.pathing.calc.Path.movements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.pathing.goals.Goal getGoal() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.calc.Path.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean assembleMovements() {
        // Байткод инструкций: 71
        // Вызовы методов: java.util.List.isEmpty, java.lang.IllegalStateException.<init>, java.util.List.size, java.util.List.get, baritone.pathing.calc.Path.runBackwards и другие...
        // Доступ к полям: baritone.pathing.calc.Path.path, baritone.pathing.calc.Path.movements, baritone.pathing.calc.Path.nodes, baritone.pathing.calc.PathNode.cost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List movements() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.util.Collections.unmodifiableList
        // Доступ к полям: baritone.pathing.calc.Path.verified, baritone.pathing.calc.Path.movements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List positions() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: baritone.pathing.calc.Path.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.utils.BetterBlockPos getSrc() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.calc.Path.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.utils.BetterBlockPos getDest() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.calc.Path.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getNumNodesConsidered() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.calc.Path.numNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Path(baritone.pathing.calc.PathNode arg0, baritone.pathing.calc.PathNode arg1, int arg2, baritone.api.pathing.goals.Goal arg3, baritone.pathing.movement.CalculationContext arg4) {
        // Байткод инструкций: 83
        // Вызовы методов: baritone.utils.pathing.PathBase.<init>, baritone.api.utils.BetterBlockPos.<init>, java.util.ArrayList.<init>, java.util.LinkedList.<init>, java.util.LinkedList.addFirst и другие...
        // Доступ к полям: baritone.pathing.calc.PathNode.x, baritone.pathing.calc.PathNode.y, baritone.pathing.calc.PathNode.z, baritone.pathing.calc.Path.start, baritone.pathing.calc.Path.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private baritone.pathing.movement.Movement runBackwards(baritone.api.utils.BetterBlockPos arg0, baritone.api.utils.BetterBlockPos arg1, double arg2) {
        // Байткод инструкций: 50
        // Вызовы методов: baritone.pathing.movement.Moves.values, baritone.pathing.movement.Moves.apply0, baritone.pathing.movement.Movement.getDest, baritone.api.utils.BetterBlockPos.equals, baritone.pathing.movement.Movement.calculateCost
        // Доступ к полям: baritone.pathing.calc.Path.context, baritone.api.utils.Helper.HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$postProcess$0(baritone.pathing.movement.Movement arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.pathing.movement.Movement.checkLoadedChunk
        // Доступ к полям: baritone.pathing.calc.Path.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
