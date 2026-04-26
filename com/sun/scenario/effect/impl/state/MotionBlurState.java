package com.sun.scenario.effect.impl.state;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/state/MotionBlurState.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class MotionBlurState extends com.sun.scenario.effect.impl.state.LinearConvolveKernel {

    // ========== ПОЛЯ ==========
    private float radius;
    private float angle;

    // ========== МЕТОДЫ ==========

    public MotionBlurState() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.state.LinearConvolveKernel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.MotionBlurState.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Radius must be in the range [0..."
        // Числовые константы: 63.0
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.state.MotionBlurState.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.MotionBlurState.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.scenario.effect.impl.state.MotionBlurState.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getHPad() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Math.cos, java.lang.Math.abs, java.lang.Math.ceil
        // Доступ к полям: com.sun.scenario.effect.impl.state.MotionBlurState.angle, com.sun.scenario.effect.impl.state.MotionBlurState.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getVPad() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Math.sin, java.lang.Math.abs, java.lang.Math.ceil
        // Доступ к полям: com.sun.scenario.effect.impl.state.MotionBlurState.angle, com.sun.scenario.effect.impl.state.MotionBlurState.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.scenario.effect.impl.state.LinearConvolveRenderState getRenderState(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Math.cos, java.lang.Math.sin, com.sun.scenario.effect.impl.state.GaussianRenderState.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.state.MotionBlurState.angle, com.sun.scenario.effect.impl.state.MotionBlurState.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isNop() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.scenario.effect.impl.state.MotionBlurState.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getKernelSize(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Math.ceil
        // Доступ к полям: com.sun.scenario.effect.impl.state.MotionBlurState.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final com.sun.javafx.geom.Rectangle getResultBounds(com.sun.javafx.geom.Rectangle arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.Rectangle.<init>, com.sun.scenario.effect.impl.state.MotionBlurState.getHPad, com.sun.scenario.effect.impl.state.MotionBlurState.getVPad, com.sun.javafx.geom.Rectangle.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
