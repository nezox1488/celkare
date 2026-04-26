package baritone.pathing.calc;

// Декомпилировано с демаппингом из: baritone/pathing/calc/PathNode.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class PathNode {

    // ========== ПОЛЯ ==========
    public final double estimatedCostToGoal;
    public final int z;
    public baritone.pathing.calc.PathNode previous;
    public double cost;
    public double combinedCost;
    public int heapPosition;
    public final int x;
    public final int y;

    // ========== МЕТОДЫ ==========

    public int hashCode() {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.api.utils.BetterBlockPos.longHash
        // Доступ к полям: baritone.pathing.calc.PathNode.x, baritone.pathing.calc.PathNode.y, baritone.pathing.calc.PathNode.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public PathNode(int arg0, int arg1, int arg2, baritone.api.pathing.goals.Goal arg3) {
        // Байткод инструкций: 39
        // Числовые константы: 1000000.0
        // Вызовы методов: java.lang.Object.<init>, baritone.api.pathing.goals.Goal.heuristic, java.lang.Double.isNaN, java.lang.IllegalStateException.<init>
        // Доступ к полям: baritone.pathing.calc.PathNode.previous, baritone.pathing.calc.PathNode.cost, baritone.pathing.calc.PathNode.estimatedCostToGoal, baritone.pathing.calc.PathNode.heapPosition, baritone.pathing.calc.PathNode.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Доступ к полям: baritone.pathing.calc.PathNode.x, baritone.pathing.calc.PathNode.y, baritone.pathing.calc.PathNode.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isOpen() {
        // Байткод инструкций: 10
        // Доступ к полям: baritone.pathing.calc.PathNode.heapPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
