package com.sun.scenario.effect.impl.sw.java;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/sw/java/JSWLinearConvolvePeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class JSWLinearConvolvePeer extends com.sun.scenario.effect.impl.sw.java.JSWEffectPeer {

    // ========== ПОЛЯ ==========
    private static final float cmin = 1.0;
    private static final float cmax = 254.9375;

    // ========== МЕТОДЫ ==========

    public JSWLinearConvolvePeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.sw.java.JSWEffectPeer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.geom.Rectangle getResultBounds(com.sun.scenario.effect.impl.state.LinearConvolveRenderState arg0, com.sun.javafx.geom.Rectangle arg1, com.sun.scenario.effect.ImageData[] arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.scenario.effect.ImageData.getTransformedBounds, com.sun.scenario.effect.impl.state.LinearConvolveRenderState.getPassResultBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.impl.state.LinearConvolveRenderState arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.scenario.effect.ImageData[] arg4) {
        // Байткод инструкций: 404
        // Вызовы методов: com.sun.scenario.effect.impl.sw.java.JSWLinearConvolvePeer.setRenderState, com.sun.scenario.effect.impl.sw.java.JSWLinearConvolvePeer.getResultBounds, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.Rectangle.intersectWith, com.sun.scenario.effect.impl.sw.java.JSWLinearConvolvePeer.setDestBounds и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.scenario.effect.impl.state.LinearConvolveRenderState$PassType.GENERAL_VECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void filterVector(int[] arg0, int arg1, int arg2, int arg3, int[] arg4, int arg5, int arg6, int arg7, float[] arg8, int arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16, float arg17, float arg18, float arg19) {
        // Байткод инструкций: 223
        // Числовые константы: 0.5, 0.5, 254.9375, 254.9375, 254.9375 и еще 1
        // Вызовы методов: com.sun.scenario.effect.impl.sw.java.JSWLinearConvolvePeer.laccumsample и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void filterHV(int[] arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5, int arg6, int arg7, int arg8, int arg9, float[] arg10) {
        // Байткод инструкций: 280
        // Числовые константы: 254.9375, 254.9375, 254.9375, 254.9375
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.impl.state.RenderState arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.scenario.effect.ImageData[] arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.sw.java.JSWLinearConvolvePeer.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
