package com.sun.scenario.effect.impl.state;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/state/BoxBlurState.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class BoxBlurState extends com.sun.scenario.effect.impl.state.HVSeparableKernel {

    // ========== ПОЛЯ ==========
    private int hsize;
    private int vsize;
    private int blurPasses;

    // ========== МЕТОДЫ ==========

    public BoxBlurState() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.state.HVSeparableKernel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getHsize() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxBlurState.hsize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setHsize(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Blur size must be in the range..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxBlurState.hsize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getVsize() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxBlurState.vsize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setVsize(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Blur size must be in the range..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxBlurState.vsize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBlurPasses() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxBlurState.blurPasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setBlurPasses(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Number of passes must be in th..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxBlurState.blurPasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.Color4f getShadowColor() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getSpread() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.sun.scenario.effect.impl.state.LinearConvolveRenderState getRenderState(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.scenario.effect.impl.state.BoxBlurState.getSpread, com.sun.scenario.effect.impl.state.BoxBlurState.isShadow, com.sun.scenario.effect.impl.state.BoxBlurState.getShadowColor, com.sun.scenario.effect.impl.state.BoxRenderState.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxBlurState.hsize, com.sun.scenario.effect.impl.state.BoxBlurState.vsize, com.sun.scenario.effect.impl.state.BoxBlurState.blurPasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isNop() {
        // Байткод инструкций: 18
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxBlurState.blurPasses, com.sun.scenario.effect.impl.state.BoxBlurState.hsize, com.sun.scenario.effect.impl.state.BoxBlurState.vsize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getKernelSize(int arg0) {
        // Байткод инструкций: 31
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxBlurState.hsize, com.sun.scenario.effect.impl.state.BoxBlurState.vsize, com.sun.scenario.effect.impl.state.BoxBlurState.blurPasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
