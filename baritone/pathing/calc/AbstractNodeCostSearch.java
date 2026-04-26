package baritone.pathing.calc;

// Декомпилировано с демаппингом из: baritone/pathing/calc/AbstractNodeCostSearch.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract class AbstractNodeCostSearch implements baritone.api.pathing.calc.IPathFinder, baritone.api.utils.Helper {

    // ========== ПОЛЯ ==========
    protected final int startX;
    private volatile boolean isFinished;
    private final it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap map;
    protected static final double[] COEFFICIENTS;
    protected baritone.pathing.calc.PathNode mostRecentConsidered;
    protected final int startY;
    protected baritone.pathing.calc.PathNode startNode;
    protected static final double MIN_DIST_PATH = 5.0;
    private final baritone.pathing.movement.CalculationContext context;
    protected boolean cancelRequested;
    protected final baritone.api.pathing.goals.Goal goal;
    protected final baritone.pathing.calc.PathNode[] bestSoFar;
    protected final int startZ;
    protected static final double MIN_IMPROVEMENT = 0.01;

    // ========== МЕТОДЫ ==========

    public baritone.api.utils.BetterBlockPos getStart() {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.api.utils.BetterBlockPos.<init>
        // Доступ к полям: baritone.pathing.calc.AbstractNodeCostSearch.startX, baritone.pathing.calc.AbstractNodeCostSearch.startY, baritone.pathing.calc.AbstractNodeCostSearch.startZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final baritone.api.pathing.goals.Goal getGoal() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.calc.AbstractNodeCostSearch.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isFinished() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.calc.AbstractNodeCostSearch.isFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private baritone.api.pathing.calc.IPath lambda$pathToMostRecentNodeConsidered$0(baritone.pathing.calc.PathNode arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.pathing.calc.Path.<init>
        // Доступ к полям: baritone.pathing.calc.AbstractNodeCostSearch.startNode, baritone.pathing.calc.AbstractNodeCostSearch.goal, baritone.pathing.calc.AbstractNodeCostSearch.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional pathToMostRecentNodeConsidered() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Optional.ofNullable, java.util.Optional.map
        // Доступ к полям: baritone.pathing.calc.AbstractNodeCostSearch.mostRecentConsidered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected double getDistFromStartSq(baritone.pathing.calc.PathNode arg0) {
        // Байткод инструкций: 31
        // Доступ к полям: baritone.pathing.calc.PathNode.x, baritone.pathing.calc.AbstractNodeCostSearch.startX, baritone.pathing.calc.PathNode.y, baritone.pathing.calc.AbstractNodeCostSearch.startY, baritone.pathing.calc.PathNode.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected java.util.Optional bestSoFar(boolean arg0, int arg1) {
        // Байткод инструкций: 113
        // Строковые константы: "Warning: cost coefficient is g...", "the path I found is pretty ter...", "But I'm going to do it anyway,..." и еще 2
        // Числовые константы: 25.0, 3.0
        // Вызовы методов: java.util.Optional.empty, baritone.pathing.calc.AbstractNodeCostSearch.getDistFromStartSq, java.io.PrintStream.println, java.lang.Math.sqrt, baritone.pathing.calc.AbstractNodeCostSearch.logDebug и другие...
        // Доступ к полям: baritone.pathing.calc.AbstractNodeCostSearch.startNode, baritone.pathing.calc.AbstractNodeCostSearch.COEFFICIENTS, baritone.pathing.calc.AbstractNodeCostSearch.bestSoFar, java.lang.System.out, baritone.pathing.calc.AbstractNodeCostSearch.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void cancel() {
        // Байткод инструкций: 4
        // Доступ к полям: baritone.pathing.calc.AbstractNodeCostSearch.cancelRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractNodeCostSearch(int arg0, int arg1, int arg2, baritone.api.pathing.goals.Goal arg3, baritone.pathing.movement.CalculationContext arg4) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.<init>, baritone.Baritone.settings, java.lang.Integer.intValue, java.lang.Float.floatValue, it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap.<init>
        // Доступ к полям: baritone.pathing.calc.AbstractNodeCostSearch.COEFFICIENTS, baritone.pathing.calc.AbstractNodeCostSearch.bestSoFar, baritone.pathing.calc.AbstractNodeCostSearch.startX, baritone.pathing.calc.AbstractNodeCostSearch.startY, baritone.pathing.calc.AbstractNodeCostSearch.startZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Optional bestPathSoFar() {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.pathing.calc.AbstractNodeCostSearch.bestSoFar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected baritone.pathing.calc.PathNode getNodeAtPosition(int arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap.get, baritone.pathing.calc.PathNode.<init>, it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap.put
        // Доступ к полям: baritone.pathing.calc.AbstractNodeCostSearch.map, baritone.pathing.calc.AbstractNodeCostSearch.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int mapSize() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap.size
        // Доступ к полям: baritone.pathing.calc.AbstractNodeCostSearch.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract java.util.Optional calculate0(long arg0, long arg1);

    public synchronized baritone.api.utils.PathCalculationResult calculate(long arg0, long arg1) {
        // Байткод инструкций: 158
        // Строковые константы: "Path finder cannot be reused!", "Cutting off path at edge of lo...", "Path ends within loaded chunks"
        // Вызовы методов: java.lang.IllegalStateException.<init>, baritone.pathing.calc.AbstractNodeCostSearch.calculate0, java.util.Optional.map, java.util.Optional.orElse, baritone.api.utils.PathCalculationResult.<init> и другие...
        // Доступ к полям: baritone.pathing.calc.AbstractNodeCostSearch.isFinished, baritone.pathing.calc.AbstractNodeCostSearch.cancelRequested, baritone.api.utils.PathCalculationResult$Type.CANCELLATION, baritone.api.utils.PathCalculationResult$Type.FAILURE, baritone.pathing.calc.AbstractNodeCostSearch.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
