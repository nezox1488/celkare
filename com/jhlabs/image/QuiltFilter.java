package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/QuiltFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class QuiltFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    private java.util.Random randomGenerator;
    private long seed;
    private int iterations;
    private float instance7;
    private float config6;
    private float field10;
    private float field34;
    private int k;
    private com.jhlabs.image.Colormap colormap;

    // ========== МЕТОДЫ ==========

    public QuiltFilter() {
        // Байткод инструкций: 34
        // Числовые константы: 567, -0.59, 0.2, 0.1
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>, com.jhlabs.image.LinearColormap.<init>, java.util.Random.<init>
        // Доступ к полям: com.jhlabs.image.QuiltFilter.seed, com.jhlabs.image.QuiltFilter.iterations, com.jhlabs.image.QuiltFilter.a, com.jhlabs.image.QuiltFilter.b, com.jhlabs.image.QuiltFilter.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void randomize() {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.Date.<init>, java.util.Date.getTime, java.util.Random.setSeed, java.util.Random.nextFloat, java.util.Random.nextInt
        // Доступ к полям: com.jhlabs.image.QuiltFilter.seed, com.jhlabs.image.QuiltFilter.randomGenerator, com.jhlabs.image.QuiltFilter.a, com.jhlabs.image.QuiltFilter.b, com.jhlabs.image.QuiltFilter.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setIterations(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.QuiltFilter.iterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getIterations() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.QuiltFilter.iterations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setA(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.QuiltFilter.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getA() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.QuiltFilter.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setB(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.QuiltFilter.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getB() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.QuiltFilter.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setC(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.QuiltFilter.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getC() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.QuiltFilter.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setD(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.QuiltFilter.d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getD() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.QuiltFilter.d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setK(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.QuiltFilter.k
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getK() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.QuiltFilter.k
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setColormap(com.jhlabs.image.Colormap arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.QuiltFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.Colormap getColormap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.QuiltFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 465
        // Числовые константы: 0.1, 0.3, 3.1415927, 3.1415927, 4.0 и еще 13
        // Вызовы методов: java.lang.Math.sin, java.lang.Math.cos, com.jhlabs.image.Colormap.getColor и другие...
        // Доступ к полям: com.jhlabs.image.QuiltFilter.a, com.jhlabs.image.QuiltFilter.b, com.jhlabs.image.QuiltFilter.c, com.jhlabs.image.QuiltFilter.d, com.jhlabs.image.QuiltFilter.k
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Texture/Chaotic Quilt..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
