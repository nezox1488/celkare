package com.sun.prism.impl.shape;

// Декомпилировано с демаппингом из: com/sun/prism/impl/shape/BasicRoundRectRep.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class BasicRoundRectRep extends com.sun.prism.impl.shape.BasicShapeRep {

    // ========== ПОЛЯ ==========
    private static final float[] TMP_ARR;

    // ========== МЕТОДЫ ==========

    public BasicRoundRectRep() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.impl.shape.BasicShapeRep.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fill(com.sun.prism.Graphics arg0, com.sun.javafx.geom.Shape arg1, com.sun.javafx.geom.BaseBounds arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.impl.shape.BasicRoundRectRep.fillRoundRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void fillRoundRect(com.sun.prism.Graphics arg0, com.sun.javafx.geom.RoundRectangle2D arg1) {
        // Байткод инструкций: 75
        // Вызовы методов: com.sun.prism.Graphics.fillRoundRect, com.sun.prism.impl.shape.BasicRoundRectRep.isAARequiredForFill, com.sun.prism.Graphics.fillRect, com.sun.prism.Graphics.fillQuad и другие...
        // Доступ к полям: com.sun.javafx.geom.RoundRectangle2D.width, com.sun.javafx.geom.RoundRectangle2D.height, com.sun.javafx.geom.RoundRectangle2D.arcWidth, com.sun.javafx.geom.RoundRectangle2D.arcHeight, com.sun.javafx.geom.RoundRectangle2D.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void draw(com.sun.prism.Graphics arg0, com.sun.javafx.geom.Shape arg1, com.sun.javafx.geom.BaseBounds arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.impl.shape.BasicRoundRectRep.drawRoundRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void drawRoundRect(com.sun.prism.Graphics arg0, com.sun.javafx.geom.RoundRectangle2D arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.prism.Graphics.drawRoundRect, com.sun.prism.Graphics.drawRect
        // Доступ к полям: com.sun.javafx.geom.RoundRectangle2D.arcWidth, com.sun.javafx.geom.RoundRectangle2D.arcHeight, com.sun.javafx.geom.RoundRectangle2D.x, com.sun.javafx.geom.RoundRectangle2D.y, com.sun.javafx.geom.RoundRectangle2D.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean notIntEnough(float arg0) {
        // Байткод инструкций: 16
        // Числовые константы: 0.06
        // Вызовы методов: java.lang.Math.round, java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean notOnIntGrid(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.prism.impl.shape.BasicRoundRectRep.notIntEnough
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected static boolean isAARequiredForFill(com.sun.prism.Graphics arg0, com.sun.javafx.geom.RoundRectangle2D arg1) {
        // Байткод инструкций: 94
        // Числовые константы: -16
        // Вызовы методов: com.sun.prism.Graphics.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.getType, com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.prism.impl.shape.BasicRoundRectRep.notOnIntGrid, com.sun.javafx.geom.transform.BaseTransform.transform и другие...
        // Доступ к полям: com.sun.javafx.geom.RoundRectangle2D.x, com.sun.javafx.geom.RoundRectangle2D.y, com.sun.javafx.geom.RoundRectangle2D.width, com.sun.javafx.geom.RoundRectangle2D.height, com.sun.prism.impl.shape.BasicRoundRectRep.TMP_ARR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
