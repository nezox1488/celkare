package baritone.pathing.calc.openset;

// Декомпилировано с демаппингом из: baritone/pathing/calc/openset/BinaryHeapOpenSet.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class BinaryHeapOpenSet implements baritone.pathing.calc.openset.IOpenSet {

    // ========== ПОЛЯ ==========
    private static final int INITIAL_CAPACITY = 1024;
    private int size;
    private baritone.pathing.calc.PathNode[] array;

    // ========== МЕТОДЫ ==========

    public final baritone.pathing.calc.PathNode removeLowest() {
        // Байткод инструкций: 124
        // Вызовы методов: java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: baritone.pathing.calc.openset.BinaryHeapOpenSet.size, baritone.pathing.calc.openset.BinaryHeapOpenSet.array, baritone.pathing.calc.PathNode.heapPosition, baritone.pathing.calc.PathNode.combinedCost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: baritone.pathing.calc.openset.BinaryHeapOpenSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void update(baritone.pathing.calc.PathNode arg0) {
        // Байткод инструкций: 54
        // Доступ к полям: baritone.pathing.calc.PathNode.heapPosition, baritone.pathing.calc.PathNode.combinedCost, baritone.pathing.calc.openset.BinaryHeapOpenSet.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void insert(baritone.pathing.calc.PathNode arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.Arrays.copyOf, baritone.pathing.calc.openset.BinaryHeapOpenSet.update
        // Доступ к полям: baritone.pathing.calc.openset.BinaryHeapOpenSet.size, baritone.pathing.calc.openset.BinaryHeapOpenSet.array, baritone.pathing.calc.PathNode.heapPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BinaryHeapOpenSet() {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.pathing.calc.openset.BinaryHeapOpenSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.pathing.calc.openset.BinaryHeapOpenSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public BinaryHeapOpenSet(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: baritone.pathing.calc.openset.BinaryHeapOpenSet.size, baritone.pathing.calc.openset.BinaryHeapOpenSet.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
