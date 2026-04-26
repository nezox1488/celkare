package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/MapFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MapFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private com.jhlabs.math.Function2D xMapFunction;
    private com.jhlabs.math.Function2D yMapFunction;

    // ========== МЕТОДЫ ==========

    public MapFilter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setXMapFunction(com.jhlabs.math.Function2D arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MapFilter.xMapFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.math.Function2D getXMapFunction() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MapFilter.xMapFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setYMapFunction(com.jhlabs.math.Function2D arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.MapFilter.yMapFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.math.Function2D getYMapFunction() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.MapFilter.yMapFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: com.jhlabs.math.Function2D.evaluate
        // Доступ к полям: com.jhlabs.image.MapFilter.xMapFunction, com.jhlabs.image.MapFilter.yMapFunction, com.jhlabs.image.MapFilter.transformedSpace, java.awt.Rectangle.width, java.awt.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Map Coordinates..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
