package com.sun.scenario.effect.impl.sw.sse;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/sw/sse/SSELinearConvolvePeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SSELinearConvolvePeer extends com.sun.scenario.effect.impl.sw.sse.SSEEffectPeer {

    // ========== МЕТОДЫ ==========

    public SSELinearConvolvePeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEEffectPeer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.impl.state.LinearConvolveRenderState arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.scenario.effect.ImageData[] arg4) {
        // Байткод инструкций: 401
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSELinearConvolvePeer.setRenderState, com.sun.scenario.effect.ImageData.getTransformedBounds, com.sun.scenario.effect.impl.state.LinearConvolveRenderState.getPassResultBounds, com.sun.scenario.effect.impl.sw.sse.SSELinearConvolvePeer.setDestBounds, com.sun.scenario.effect.ImageData.getUntransformedImage и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.scenario.effect.impl.state.LinearConvolveRenderState$PassType.GENERAL_VECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    native void filterVector(int[] arg0, int arg1, int arg2, int arg3, int[] arg4, int arg5, int arg6, int arg7, float[] arg8, int arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16, float arg17, float arg18, float arg19);

    native void filterHV(int[] arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5, int arg6, int arg7, int arg8, int arg9, float[] arg10);

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.impl.state.RenderState arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.scenario.effect.ImageData[] arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSELinearConvolvePeer.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
