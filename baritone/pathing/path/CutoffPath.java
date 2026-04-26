package baritone.pathing.path;

// Декомпилировано с демаппингом из: baritone/pathing/path/CutoffPath.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class CutoffPath extends baritone.utils.pathing.PathBase {

    // ========== ПОЛЯ ==========
    private final java.util.List movements;
    private final java.util.List path;
    private final baritone.api.pathing.goals.Goal goal;
    private final int numNodes;

    // ========== МЕТОДЫ ==========

    public CutoffPath(baritone.api.pathing.calc.IPath arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.pathing.path.CutoffPath.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getNumNodesConsidered() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.path.CutoffPath.numNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public baritone.api.pathing.goals.Goal getGoal() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.path.CutoffPath.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List positions() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: baritone.pathing.path.CutoffPath.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public CutoffPath(baritone.api.pathing.calc.IPath arg0, int arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: baritone.utils.pathing.PathBase.<init>, baritone.api.pathing.calc.IPath.positions, java.util.List.subList, baritone.api.pathing.calc.IPath.movements, baritone.api.pathing.calc.IPath.getNumNodesConsidered
        // Доступ к полям: baritone.pathing.path.CutoffPath.path, baritone.pathing.path.CutoffPath.movements, baritone.pathing.path.CutoffPath.numNodes, baritone.pathing.path.CutoffPath.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List movements() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: baritone.pathing.path.CutoffPath.movements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
