package javafx.scene.layout;

// Декомпилировано с демаппингом из: javafx/scene/layout/GridPane$CompositeSize.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class GridPane$CompositeSize implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    double[] singleSizes;
    private java.util.SortedMap multiSizes;
    private java.util.BitSet preset;
    private final double[] fixedPercent;
    private final double totalFixedPercent;
    private final double gap;

    // ========== МЕТОДЫ ==========

    public GridPane$CompositeSize(int arg0, double[] arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, java.util.Arrays.fill
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.singleSizes, javafx.scene.layout.GridPane$CompositeSize.fixedPercent, javafx.scene.layout.GridPane$CompositeSize.totalFixedPercent, javafx.scene.layout.GridPane$CompositeSize.gap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setSize(int arg0, double arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.singleSizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setPresetSize(int arg0, double arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.layout.GridPane$CompositeSize.setSize, java.util.BitSet.<init>, java.util.BitSet.set
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.preset, javafx.scene.layout.GridPane$CompositeSize.singleSizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isPreset(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.BitSet.get
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.preset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void addSize(int arg0, double arg1) {
        // Байткод инструкций: 11
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.singleSizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double getSize(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.singleSizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private void setMaxSize(int arg0, double arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Math.max
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.singleSizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setMultiSize(int arg0, int arg1, double arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.TreeMap.<init>, javafx.scene.layout.GridPane$Interval.<init>, java.lang.Double.valueOf, java.util.SortedMap.put
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.multiSizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Iterable multiSizes() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.SortedMap.entrySet
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.multiSizes, java.util.Collections.EMPTY_LIST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setMaxMultiSize(int arg0, int arg1, double arg2) {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.TreeMap.<init>, javafx.scene.layout.GridPane$Interval.<init>, java.util.SortedMap.get, java.lang.Double.valueOf, java.util.SortedMap.put
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.multiSizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double getProportionalMinOrMaxSize(int arg0, boolean arg1) {
        // Байткод инструкций: 102
        // Вызовы методов: javafx.scene.layout.GridPane$CompositeSize.isPreset, java.util.SortedMap.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.singleSizes, javafx.scene.layout.GridPane$CompositeSize.multiSizes, javafx.scene.layout.GridPane$Interval.begin, javafx.scene.layout.GridPane$Interval.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double computeTotal(int arg0, int arg1) {
        // Байткод инструкций: 28
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.gap, javafx.scene.layout.GridPane$CompositeSize.singleSizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double computeTotal() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.layout.GridPane$CompositeSize.computeTotal
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.singleSizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private boolean allPreset(int arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.BitSet.get
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.preset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private double computeTotalWithMultiSize() {
        // Байткод инструкций: 157
        // Числовые константы: 100.0, 100.0, 100.0, 100.0
        // Вызовы методов: javafx.scene.layout.GridPane$CompositeSize.computeTotal, java.util.SortedMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.multiSizes, javafx.scene.layout.GridPane$Interval.begin, javafx.scene.layout.GridPane$Interval.end, javafx.scene.layout.GridPane$CompositeSize.totalFixedPercent, javafx.scene.layout.GridPane$CompositeSize.fixedPercent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private int getLength() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.singleSizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.Object clone() {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.clone, [D.clone, java.util.TreeMap.<init>, java.lang.RuntimeException.<init>
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.singleSizes, javafx.scene.layout.GridPane$CompositeSize.multiSizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private double[] asArray() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.GridPane$CompositeSize.singleSizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
