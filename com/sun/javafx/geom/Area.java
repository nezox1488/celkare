package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/Area.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Area extends com.sun.javafx.geom.Shape {

    // ========== ПОЛЯ ==========
    private static final java.util.Vector EmptyCurves;
    private java.util.Vector curves;
    private com.sun.javafx.geom.RectBounds cachedBounds;

    // ========== МЕТОДЫ ==========

    public Area() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.Shape.<init>
        // Доступ к полям: com.sun.javafx.geom.Area.EmptyCurves, com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Area(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.geom.Shape.<init>, com.sun.javafx.geom.Shape.getPathIterator, com.sun.javafx.geom.Area.pathToCurves
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Area(com.sun.javafx.geom.PathIterator arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.Shape.<init>, com.sun.javafx.geom.Area.pathToCurves
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.Vector pathToCurves(com.sun.javafx.geom.PathIterator arg0) {
        // Байткод инструкций: 199
        // Вызовы методов: java.util.Vector.<init>, com.sun.javafx.geom.PathIterator.getWindingRule, com.sun.javafx.geom.PathIterator.isDone, com.sun.javafx.geom.PathIterator.currentSegment, com.sun.javafx.geom.Curve.insertLine и другие...
        // Доступ к полям: com.sun.javafx.geom.Area.EmptyCurves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(com.sun.javafx.geom.Area arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.AreaOp$AddOp.<init>, com.sun.javafx.geom.AreaOp$AddOp.calculate, com.sun.javafx.geom.Area.invalidateBounds
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void subtract(com.sun.javafx.geom.Area arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.AreaOp$SubOp.<init>, com.sun.javafx.geom.AreaOp$SubOp.calculate, com.sun.javafx.geom.Area.invalidateBounds
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void intersect(com.sun.javafx.geom.Area arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.AreaOp$IntOp.<init>, com.sun.javafx.geom.AreaOp$IntOp.calculate, com.sun.javafx.geom.Area.invalidateBounds
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exclusiveOr(com.sun.javafx.geom.Area arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.AreaOp$XorOp.<init>, com.sun.javafx.geom.AreaOp$XorOp.calculate, com.sun.javafx.geom.Area.invalidateBounds
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Vector.<init>, com.sun.javafx.geom.Area.invalidateBounds
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Vector.size
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isPolygonal() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Vector.elements, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement, com.sun.javafx.geom.Curve.getOrder
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isRectangular() {
        // Байткод инструкций: 73
        // Вызовы методов: java.util.Vector.size, java.util.Vector.get, com.sun.javafx.geom.Curve.getOrder, com.sun.javafx.geom.Curve.getXTop, com.sun.javafx.geom.Curve.getXBot и другие...
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSingular() {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Vector.size, java.util.Vector.elements, java.util.Enumeration.nextElement, java.util.Enumeration.hasMoreElements, com.sun.javafx.geom.Curve.getOrder
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void invalidateBounds() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.Area.cachedBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.geom.RectBounds getCachedBounds() {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.javafx.geom.RectBounds.<init>, java.util.Vector.size, java.util.Vector.get, com.sun.javafx.geom.Curve.getX0, com.sun.javafx.geom.Curve.getY0 и другие...
        // Доступ к полям: com.sun.javafx.geom.Area.cachedBounds, com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.RectBounds getBounds() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.Area.getCachedBounds, com.sun.javafx.geom.RectBounds.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEquivalent(com.sun.javafx.geom.Area arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.geom.AreaOp$XorOp.<init>, com.sun.javafx.geom.AreaOp$XorOp.calculate, java.util.Vector.isEmpty
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void transform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "transform must not be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, com.sun.javafx.geom.Area.getPathIterator, com.sun.javafx.geom.Area.pathToCurves, com.sun.javafx.geom.Area.invalidateBounds
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Area createTransformedArea(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.geom.Area.<init>, com.sun.javafx.geom.Area.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(float arg0, float arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: com.sun.javafx.geom.Area.getCachedBounds, com.sun.javafx.geom.RectBounds.contains, java.util.Vector.elements, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.Area.contains
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 65
        // Вызовы методов: com.sun.javafx.geom.Area.getCachedBounds, com.sun.javafx.geom.RectBounds.contains, com.sun.javafx.geom.Crossings.findCrossings, com.sun.javafx.geom.Crossings.covers и другие...
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean intersects(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.javafx.geom.Area.getCachedBounds, com.sun.javafx.geom.RectBounds.intersects, com.sun.javafx.geom.Crossings.findCrossings, com.sun.javafx.geom.Crossings.isEmpty и другие...
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.AreaIterator.<init>
        // Доступ к полям: com.sun.javafx.geom.Area.curves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.Area.getPathIterator, com.sun.javafx.geom.FlatteningPathIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Area copy() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.Area.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Shape copy() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.Area.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
