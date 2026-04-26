package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/PointillizeFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class PointillizeFilter extends com.jhlabs.image.CellularFilter {

    // ========== ПОЛЯ ==========
    private float edgeThickness;
    private boolean fadeEdges;
    private int edgeColor;
    private float fuzziness;

    // ========== МЕТОДЫ ==========

    public PointillizeFilter() {
        // Байткод инструкций: 21
        // Числовые константы: 0.4, -16777216, 0.1, 16.0
        // Вызовы методов: com.jhlabs.image.CellularFilter.<init>, com.jhlabs.image.PointillizeFilter.setScale, com.jhlabs.image.PointillizeFilter.setRandomness
        // Доступ к полям: com.jhlabs.image.PointillizeFilter.edgeThickness, com.jhlabs.image.PointillizeFilter.fadeEdges, com.jhlabs.image.PointillizeFilter.edgeColor, com.jhlabs.image.PointillizeFilter.fuzziness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEdgeThickness(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.PointillizeFilter.edgeThickness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getEdgeThickness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.PointillizeFilter.edgeThickness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setFadeEdges(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.PointillizeFilter.fadeEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getFadeEdges() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.PointillizeFilter.fadeEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEdgeColor(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.PointillizeFilter.edgeColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getEdgeColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.PointillizeFilter.edgeColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setFuzziness(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.PointillizeFilter.fuzziness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getFuzziness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.PointillizeFilter.fuzziness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getPixel(int arg0, int arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 181
        // Числовые константы: 1000.0, 1000.0, 1000.0, 1000.0, 1000.0 и еще 2
        // Вызовы методов: com.jhlabs.image.PointillizeFilter.evaluate, com.jhlabs.image.ImageMath.clamp, com.jhlabs.image.ImageMath.mixColors, com.jhlabs.image.ImageMath.smoothStep и другие...
        // Доступ к полям: com.jhlabs.image.PointillizeFilter.m00, com.jhlabs.image.PointillizeFilter.m01, com.jhlabs.image.PointillizeFilter.m10, com.jhlabs.image.PointillizeFilter.m11, com.jhlabs.image.PointillizeFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Pixellate/Pointillize..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
