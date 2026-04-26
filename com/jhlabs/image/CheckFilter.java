package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/CheckFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CheckFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    private int xScale;
    private int yScale;
    private int foreground;
    private int background;
    private int fuzziness;
    private float angle;
    private float m00;
    private float m01;
    private float m10;
    private float m11;

    // ========== МЕТОДЫ ==========

    public CheckFilter() {
        // Байткод инструкций: 33
        // Числовые константы: -16777216
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>
        // Доступ к полям: com.jhlabs.image.CheckFilter.xScale, com.jhlabs.image.CheckFilter.yScale, com.jhlabs.image.CheckFilter.foreground, com.jhlabs.image.CheckFilter.background, com.jhlabs.image.CheckFilter.fuzziness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setForeground(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CheckFilter.foreground
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getForeground() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CheckFilter.foreground
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setBackground(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CheckFilter.background
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBackground() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CheckFilter.background
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setXScale(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CheckFilter.xScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getXScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CheckFilter.xScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setYScale(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CheckFilter.yScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getYScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CheckFilter.yScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setFuzziness(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CheckFilter.fuzziness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getFuzziness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CheckFilter.fuzziness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Math.cos, java.lang.Math.sin
        // Доступ к полям: com.jhlabs.image.CheckFilter.angle, com.jhlabs.image.CheckFilter.m00, com.jhlabs.image.CheckFilter.m01, com.jhlabs.image.CheckFilter.m10, com.jhlabs.image.CheckFilter.m11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CheckFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 96
        // Числовые константы: 100000.0, 100000.0, 100.0
        // Вызовы методов: com.jhlabs.image.ImageMath.mod, com.jhlabs.image.ImageMath.smoothPulse, com.jhlabs.image.ImageMath.mixColors и другие...
        // Доступ к полям: com.jhlabs.image.CheckFilter.m00, com.jhlabs.image.CheckFilter.m01, com.jhlabs.image.CheckFilter.xScale, com.jhlabs.image.CheckFilter.m10, com.jhlabs.image.CheckFilter.m11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Texture/Checkerboard..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
