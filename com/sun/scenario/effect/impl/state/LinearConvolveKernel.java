package com.sun.scenario.effect.impl.state;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/state/LinearConvolveKernel.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class LinearConvolveKernel {

    // ========== МЕТОДЫ ==========

    public LinearConvolveKernel() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isShadow() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNop() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract com.sun.javafx.geom.Rectangle getResultBounds(com.sun.javafx.geom.Rectangle arg0, int arg1);

    public abstract int getKernelSize(int arg0);

    public abstract com.sun.scenario.effect.impl.state.LinearConvolveRenderState getRenderState(com.sun.javafx.geom.transform.BaseTransform arg0);

}
