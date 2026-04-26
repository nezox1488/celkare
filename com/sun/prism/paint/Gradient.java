package com.sun.prism.paint;

// Декомпилировано с демаппингом из: com/sun/prism/paint/Gradient.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Gradient extends com.sun.prism.paint.Paint {

    // ========== ПОЛЯ ==========
    public static final int PAD = 0;
    public static final int REFLECT = 1;
    public static final int REPEAT = 2;
    private final int numStops;
    private final java.util.List stops;
    private final com.sun.javafx.geom.transform.BaseTransform gradientTransform;
    private final int spreadMethod;
    private long cacheOffset;

    // ========== МЕТОДЫ ==========

    protected Gradient(com.sun.prism.paint.Paint$Type arg0, com.sun.javafx.geom.transform.BaseTransform arg1, boolean arg2, int arg3, java.util.List arg4) {
        // Байткод инструкций: 31
        // Числовые константы: -1
        // Вызовы методов: com.sun.prism.paint.Paint.<init>, com.sun.javafx.geom.transform.BaseTransform.copy, java.util.List.size
        // Доступ к полям: com.sun.prism.paint.Gradient.cacheOffset, com.sun.prism.paint.Gradient.gradientTransform, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.prism.paint.Gradient.spreadMethod, com.sun.prism.paint.Gradient.numStops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSpreadMethod() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.paint.Gradient.spreadMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.geom.transform.BaseTransform getGradientTransformNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.paint.Gradient.gradientTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getNumStops() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.paint.Gradient.numStops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List getStops() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.paint.Gradient.stops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setGradientOffset(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.paint.Gradient.cacheOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getGradientOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.paint.Gradient.cacheOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isOpaque() {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.List.get, com.sun.prism.paint.Stop.getColor, com.sun.prism.paint.Color.isOpaque
        // Доступ к полям: com.sun.prism.paint.Gradient.numStops, com.sun.prism.paint.Gradient.stops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
