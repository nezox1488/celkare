package com.sun.scenario.effect.impl.state;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/state/LinearConvolveRenderState.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class LinearConvolveRenderState implements com.sun.scenario.effect.impl.state.RenderState {

    // ========== ПОЛЯ ==========
    public static final int MAX_COMPILED_KERNEL_SIZE = 128;
    public static final int MAX_KERNEL_SIZE;
    static final float MIN_EFFECT_RADIUS = 0.00390625;
    static final float[] BLACK_COMPONENTS;

    // ========== МЕТОДЫ ==========

    public LinearConvolveRenderState() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int getPeerSize(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.state.LinearConvolveRenderState.MAX_KERNEL_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean nearZero(float arg0, int arg1) {
        // Байткод инструкций: 15
        // Числовые константы: 0.001953125
        // Вызовы методов: java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean nearOne(float arg0, int arg1) {
        // Байткод инструкций: 18
        // Числовые константы: 0.001953125
        // Вызовы методов: java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean isShadow();

    public abstract com.sun.scenario.effect.Color4f getShadowColor();

    public abstract int getInputKernelSize(int arg0);

    public abstract boolean isNop();

    public abstract com.sun.scenario.effect.ImageData validatePassInput(com.sun.scenario.effect.ImageData arg0, int arg1);

    public abstract boolean isPassNop();

    public com.sun.scenario.effect.impl.EffectPeer getPassPeer(com.sun.scenario.effect.impl.Renderer arg0, com.sun.scenario.effect.FilterContext arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "LinearConvolveShadow", "LinearConvolve"
        // Вызовы методов: com.sun.scenario.effect.impl.state.LinearConvolveRenderState.isPassNop, com.sun.scenario.effect.impl.state.LinearConvolveRenderState.getPassKernelSize, com.sun.scenario.effect.impl.state.LinearConvolveRenderState.getPeerSize, com.sun.scenario.effect.impl.state.LinearConvolveRenderState.isShadow, com.sun.scenario.effect.impl.Renderer.getPeerInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.sun.javafx.geom.Rectangle getPassResultBounds(com.sun.javafx.geom.Rectangle arg0, com.sun.javafx.geom.Rectangle arg1);

    public com.sun.scenario.effect.impl.state.LinearConvolveRenderState$PassType getPassType() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.scenario.effect.impl.state.LinearConvolveRenderState$PassType.GENERAL_VECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.nio.FloatBuffer getPassWeights();

    public abstract int getPassWeightsArrayLength();

    public abstract float[] getPassVector();

    public abstract float[] getPassShadowColorComponents();

    public abstract int getPassKernelSize();

    private static java.lang.Integer lambda$static$0(int arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "decora.maxLinearConvolveKernel..."
        // Вызовы методов: java.lang.Integer.getInteger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
