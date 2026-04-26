package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/SmearFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SmearFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    public static final int CROSSES = 0;
    public static final int LINES = 1;
    public static final int CIRCLES = 2;
    public static final int SQUARES = 3;
    private com.jhlabs.image.Colormap colormap;
    private float angle;
    private float density;
    private float scatter;
    private int distance;
    private java.util.Random randomGenerator;
    private long seed;
    private int shape;
    private float mix;
    private int fadeout;
    private boolean background;

    // ========== МЕТОДЫ ==========

    public SmearFilter() {
        // Байткод инструкций: 40
        // Числовые константы: 0.5, 567, 0.5
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>, com.jhlabs.image.LinearColormap.<init>, java.util.Random.<init>
        // Доступ к полям: com.jhlabs.image.SmearFilter.colormap, com.jhlabs.image.SmearFilter.angle, com.jhlabs.image.SmearFilter.density, com.jhlabs.image.SmearFilter.scatter, com.jhlabs.image.SmearFilter.distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setShape(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SmearFilter.shape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getShape() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SmearFilter.shape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDistance(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SmearFilter.distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDistance() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SmearFilter.distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDensity(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SmearFilter.density
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getDensity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SmearFilter.density
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setScatter(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SmearFilter.scatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getScatter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SmearFilter.scatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SmearFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SmearFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setMix(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SmearFilter.mix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getMix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SmearFilter.mix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setFadeout(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SmearFilter.fadeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getFadeout() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SmearFilter.fadeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setBackground(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SmearFilter.background
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getBackground() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SmearFilter.background
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void randomize() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Date.<init>, java.util.Date.getTime
        // Доступ к полям: com.jhlabs.image.SmearFilter.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private float random(float arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Random.nextFloat
        // Доступ к полям: com.jhlabs.image.SmearFilter.randomGenerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 704
        // Числовые константы: 2147483647, 2147483647, 2147483647, 2147483647, 2147483647 и еще 2
        // Вызовы методов: java.util.Random.setSeed, java.lang.Math.sin, java.lang.Math.cos, java.util.Random.nextInt, com.jhlabs.image.ImageMath.mixColors и другие...
        // Доступ к полям: com.jhlabs.image.SmearFilter.randomGenerator, com.jhlabs.image.SmearFilter.seed, com.jhlabs.image.SmearFilter.angle, com.jhlabs.image.SmearFilter.background, com.jhlabs.image.SmearFilter.shape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Effects/Smear..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
