package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/DirtyRegionContainer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class DirtyRegionContainer {

    // ========== ПОЛЯ ==========
    public static final int DTR_OK = 1;
    public static final int DTR_CONTAINS_CLIP = 0;
    private com.sun.javafx.geom.RectBounds[] dirtyRegions;
    private int emptyIndex;
    private int[][] heap;
    private int heapSize;
    private long invalidMask;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public DirtyRegionContainer(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.DirtyRegionContainer.initDirtyRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionContainer.size, com.sun.javafx.geom.DirtyRegionContainer.getDirtyRegion, com.sun.javafx.geom.RectBounds.equals
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.emptyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Arrays.deepHashCode
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.emptyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.geom.DirtyRegionContainer deriveWithNewRegion(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.RectBounds.deriveWithNewBounds
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.emptyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.DirtyRegionContainer deriveWithNewRegions(com.sun.javafx.geom.RectBounds[] arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionContainer.maxSpace, com.sun.javafx.geom.DirtyRegionContainer.initDirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.regioncopy
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.emptyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.DirtyRegionContainer deriveWithNewContainer(com.sun.javafx.geom.DirtyRegionContainer arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionContainer.maxSpace, com.sun.javafx.geom.DirtyRegionContainer.initDirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.regioncopy
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.emptyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initDirtyRegions(int arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.geom.RectBounds.<init>
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.emptyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.DirtyRegionContainer copy() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionContainer.maxSpace, com.sun.javafx.geom.DirtyRegionContainer.<init>, com.sun.javafx.geom.DirtyRegionContainer.regioncopy
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.emptyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int maxSpace() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.geom.RectBounds getDirtyRegion(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDirtyRegion(int arg0, com.sun.javafx.geom.RectBounds arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addDirtyRegion(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 106
        // Вызовы методов: com.sun.javafx.geom.RectBounds.isEmpty, com.sun.javafx.geom.RectBounds.intersects, com.sun.javafx.geom.RectBounds.unionWith, com.sun.javafx.geom.DirtyRegionContainer.hasSpace, com.sun.javafx.geom.RectBounds.deriveWithNewBounds и другие...
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.emptyIndex, com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void merge(com.sun.javafx.geom.DirtyRegionContainer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionContainer.size, com.sun.javafx.geom.DirtyRegionContainer.getDirtyRegion, com.sun.javafx.geom.DirtyRegionContainer.addDirtyRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.emptyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void reset() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.emptyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.geom.RectBounds compress(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionContainer.compress_heap, com.sun.javafx.geom.DirtyRegionContainer.addDirtyRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean hasSpace() {
        // Байткод инструкций: 12
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.emptyIndex, com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void regioncopy(com.sun.javafx.geom.RectBounds[] arg0, int arg1, com.sun.javafx.geom.RectBounds[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.geom.RectBounds.makeEmpty, com.sun.javafx.geom.RectBounds.deriveWithNewBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean checkAndClearRegion(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.javafx.geom.RectBounds.isEmpty, java.lang.System.arraycopy
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.emptyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void grow(int arg0, int arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionContainer.getDirtyRegion, com.sun.javafx.geom.RectBounds.grow
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.emptyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void roundOut() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.geom.RectBounds.roundOut
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.emptyIndex, com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.emptyIndex, com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void heapCompress() {
        // Байткод инструкций: 166
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionContainer.takeMinWithMap, com.sun.javafx.geom.DirtyRegionContainer.resolveMap, com.sun.javafx.geom.RectBounds.deriveWithUnion и другие...
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.invalidMask, com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.emptyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void heapify() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionContainer.siftDown
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.heapSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void siftDown(int arg0) {
        // Байткод инструкций: 81
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.heapSize, com.sun.javafx.geom.DirtyRegionContainer.heap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int[] takeMinWithMap(int[] arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionContainer.resolveMap, com.sun.javafx.geom.DirtyRegionContainer.unifiedRegionArea, com.sun.javafx.geom.DirtyRegionContainer.siftDown и другие...
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.heap, com.sun.javafx.geom.DirtyRegionContainer.invalidMask, com.sun.javafx.geom.DirtyRegionContainer.heapSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int[] takeMin() {
        // Байткод инструкций: 35
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionContainer.siftDown
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.heap, com.sun.javafx.geom.DirtyRegionContainer.heapSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int resolveMap(int[] arg0, int arg1) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int unifiedRegionArea(int arg0, int arg1) {
        // Байткод инструкций: 75
        // Вызовы методов: com.sun.javafx.geom.RectBounds.getMinX, com.sun.javafx.geom.RectBounds.getMinY, com.sun.javafx.geom.RectBounds.getMaxX, com.sun.javafx.geom.RectBounds.getMaxY и другие...
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void compress_heap() {
        // Байткод инструкций: 95
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.javafx.geom.DirtyRegionContainer.unifiedRegionArea, com.sun.javafx.geom.DirtyRegionContainer.heapify, com.sun.javafx.geom.DirtyRegionContainer.heapCompress и другие...
        // Доступ к полям: com.sun.javafx.geom.DirtyRegionContainer.$assertionsDisabled, com.sun.javafx.geom.DirtyRegionContainer.dirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.emptyIndex, com.sun.javafx.geom.DirtyRegionContainer.heap, com.sun.javafx.geom.DirtyRegionContainer.heapSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
