package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGCanvas$1.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class NGCanvas$1 extends com.sun.javafx.geom.Shape {

    // ========== ПОЛЯ ==========
    final com.sun.javafx.sg.prism.NGCanvas this$0;

    // ========== МЕТОДЫ ==========

    NGCanvas$1(com.sun.javafx.sg.prism.NGCanvas arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.Shape.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.RectBounds getBounds() {
        // Байткод инструкций: 158
        // Числовые константы: Infinity, Infinity, -Infinity, -Infinity
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.isTranslateOrIdentity, com.sun.javafx.geom.Path2D.getBounds, com.sun.javafx.geom.transform.Affine2D.isIdentity, com.sun.javafx.geom.transform.Affine2D.getMxt, com.sun.javafx.geom.transform.Affine2D.getMyt и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$1.this$0, com.sun.javafx.sg.prism.NGCanvas.transform, com.sun.javafx.sg.prism.NGCanvas.path, com.sun.javafx.sg.prism.NGCanvas.numCoords, com.sun.javafx.sg.prism.NGCanvas.TEMP_COORDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(float arg0, float arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.transform, com.sun.javafx.geom.Path2D.contains
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.TEMP_COORDS, com.sun.javafx.sg.prism.NGCanvas$1.this$0, com.sun.javafx.sg.prism.NGCanvas.transform, com.sun.javafx.sg.prism.NGCanvas.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean intersects(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 60
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.isTranslateOrIdentity, com.sun.javafx.geom.transform.Affine2D.getMxt, com.sun.javafx.geom.transform.Affine2D.getMyt, com.sun.javafx.geom.Path2D.intersects, com.sun.javafx.sg.prism.NGCanvas.getInverseTransform и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$1.this$0, com.sun.javafx.sg.prism.NGCanvas.transform, com.sun.javafx.sg.prism.NGCanvas.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 63
        // Числовые константы: -2147483648
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.isTranslateOrIdentity, com.sun.javafx.geom.transform.Affine2D.getMxt, com.sun.javafx.geom.transform.Affine2D.getMyt, com.sun.javafx.geom.Path2D.contains, com.sun.javafx.sg.prism.NGCanvas.getInverseTransform и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$1.this$0, com.sun.javafx.sg.prism.NGCanvas.transform, com.sun.javafx.sg.prism.NGCanvas.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.transform.BaseTransform getCombinedTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.isIdentity, com.sun.javafx.geom.transform.Affine2D.equals, com.sun.javafx.sg.prism.NGCanvas.getInverseTransform, com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.transform.Affine2D.setTransform
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$1.this$0, com.sun.javafx.sg.prism.NGCanvas.transform, com.sun.javafx.sg.prism.NGCanvas.TEMP_PATH_TX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.sg.prism.NGCanvas$1.getCombinedTransform, com.sun.javafx.geom.Path2D.getPathIterator
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$1.this$0, com.sun.javafx.sg.prism.NGCanvas.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.PathIterator getPathIterator(com.sun.javafx.geom.transform.BaseTransform arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.sg.prism.NGCanvas$1.getCombinedTransform, com.sun.javafx.geom.Path2D.getPathIterator
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$1.this$0, com.sun.javafx.sg.prism.NGCanvas.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Shape copy() {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
