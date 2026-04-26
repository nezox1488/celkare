package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/TransformedShape.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class TransformedShape extends com.sun.javafx.geom.Shape {

    // ========== ПОЛЯ ==========
    protected final com.sun.javafx.geom.Shape delegate;
    private com.sun.javafx.geom.Shape cachedTransformedShape;

    // ========== МЕТОДЫ ==========

    public static com.sun.javafx.geom.TransformedShape transformedShape(com.sun.javafx.geom.Shape arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt, com.sun.javafx.geom.TransformedShape.translatedShape, com.sun.javafx.geom.transform.BaseTransform.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.geom.TransformedShape translatedShape(com.sun.javafx.geom.Shape arg0, double arg1, double arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.geom.TransformedShape$Translate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected TransformedShape(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.Shape.<init>
        // Доступ к полям: com.sun.javafx.geom.TransformedShape.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Shape getDelegateNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.TransformedShape.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.sun.javafx.geom.transform.BaseTransform getTransformNoClone();

    public abstract com.sun.javafx.geom.transform.BaseTransform adjust(com.sun.javafx.geom.transform.BaseTransform arg0);

    protected com.sun.javafx.geom.Point2D untransform(float arg0, float arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init>, com.sun.javafx.geom.TransformedShape.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.inverseTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.javafx.geom.BaseBounds untransformedBounds(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.geom.TransformedShape.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.inverseTransform, com.sun.javafx.geom.RectBounds.makeEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.RectBounds getBounds() {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.geom.TransformedShape.getTransformNoClone, com.sun.javafx.geom.Shape.accumulate, com.sun.javafx.geom.RectBounds.<init>
        // Доступ к полям: com.sun.javafx.geom.TransformedShape.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(float arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.TransformedShape.untransform, com.sun.javafx.geom.Shape.contains
        // Доступ к полям: com.sun.javafx.geom.TransformedShape.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.sun.javafx.geom.Shape getCachedTransformedShape() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.TransformedShape.copy
        // Доступ к полям: com.sun.javafx.geom.TransformedShape.cachedTransformedShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean intersects(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.TransformedShape.getCachedTransformedShape, com.sun.javafx.geom.Shape.intersects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.TransformedShape.getCachedTransformedShape, com.sun.javafx.geom.Shape.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.TransformedShape.adjust, com.sun.javafx.geom.Shape.getPathIterator
        // Доступ к полям: com.sun.javafx.geom.TransformedShape.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.TransformedShape.adjust, com.sun.javafx.geom.Shape.getPathIterator
        // Доступ к полям: com.sun.javafx.geom.TransformedShape.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Shape copy() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.TransformedShape.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.createTransformedShape
        // Доступ к полям: com.sun.javafx.geom.TransformedShape.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
