package baritone.pathing.path;

// Декомпилировано с демаппингом из: baritone/pathing/path/SplicedPath.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class SplicedPath extends baritone.utils.pathing.PathBase {

    // ========== ПОЛЯ ==========
    private final baritone.api.pathing.goals.Goal goal;
    private final int numNodes;
    private final java.util.List path;
    private final java.util.List movements;

    // ========== МЕТОДЫ ==========

    public static java.util.Optional trySplice(baritone.api.pathing.calc.IPath arg0, baritone.api.pathing.calc.IPath arg1, boolean arg2) {
        // Байткод инструкций: 141
        // Вызовы методов: java.util.Optional.empty, baritone.api.pathing.calc.IPath.getDest, baritone.api.pathing.calc.IPath.getSrc, baritone.api.utils.BetterBlockPos.equals, baritone.api.pathing.calc.IPath.positions и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int length() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: baritone.pathing.path.SplicedPath.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List positions() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: baritone.pathing.path.SplicedPath.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private SplicedPath(java.util.List arg0, java.util.List arg1, int arg2, baritone.api.pathing.goals.Goal arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: baritone.utils.pathing.PathBase.<init>, baritone.pathing.path.SplicedPath.sanityCheck
        // Доступ к полям: baritone.pathing.path.SplicedPath.path, baritone.pathing.path.SplicedPath.movements, baritone.pathing.path.SplicedPath.numNodes, baritone.pathing.path.SplicedPath.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.pathing.goals.Goal getGoal() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.path.SplicedPath.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List movements() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: baritone.pathing.path.SplicedPath.movements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getNumNodesConsidered() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.path.SplicedPath.numNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
