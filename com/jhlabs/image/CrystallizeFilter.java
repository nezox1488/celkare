package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/CrystallizeFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CrystallizeFilter extends com.jhlabs.image.CellularFilter {

    // ========== ПОЛЯ ==========
    private float edgeThickness;
    private boolean fadeEdges;
    private int edgeColor;

    // ========== МЕТОДЫ ==========

    public CrystallizeFilter() {
        // Байткод инструкций: 18
        // Числовые константы: 0.4, -16777216, 16.0
        // Вызовы методов: com.jhlabs.image.CellularFilter.<init>, com.jhlabs.image.CrystallizeFilter.setScale, com.jhlabs.image.CrystallizeFilter.setRandomness
        // Доступ к полям: com.jhlabs.image.CrystallizeFilter.edgeThickness, com.jhlabs.image.CrystallizeFilter.fadeEdges, com.jhlabs.image.CrystallizeFilter.edgeColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEdgeThickness(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CrystallizeFilter.edgeThickness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getEdgeThickness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CrystallizeFilter.edgeThickness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setFadeEdges(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CrystallizeFilter.fadeEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getFadeEdges() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CrystallizeFilter.fadeEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEdgeColor(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CrystallizeFilter.edgeColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getEdgeColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CrystallizeFilter.edgeColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPixel(int arg0, int arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 183
        // Числовые константы: 1000.0, 1000.0, 1000.0, 1000.0, 1000.0 и еще 2
        // Вызовы методов: com.jhlabs.image.CrystallizeFilter.evaluate, com.jhlabs.image.ImageMath.clamp, com.jhlabs.image.ImageMath.smoothStep, com.jhlabs.image.ImageMath.mixColors и другие...
        // Доступ к полям: com.jhlabs.image.CrystallizeFilter.m00, com.jhlabs.image.CrystallizeFilter.m01, com.jhlabs.image.CrystallizeFilter.m10, com.jhlabs.image.CrystallizeFilter.m11, com.jhlabs.image.CrystallizeFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Pixellate/Crystallize..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
