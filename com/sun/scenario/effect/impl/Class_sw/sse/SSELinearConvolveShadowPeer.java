package com.sun.scenario.effect.impl.sw.sse;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/sw/sse/SSELinearConvolveShadowPeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SSELinearConvolveShadowPeer extends com.sun.scenario.effect.impl.sw.sse.SSELinearConvolvePeer {

    // ========== МЕТОДЫ ==========

    public SSELinearConvolveShadowPeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSELinearConvolvePeer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private float[] getShadowColor() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSELinearConvolveShadowPeer.getRenderState, com.sun.scenario.effect.impl.state.LinearConvolveRenderState.getPassShadowColorComponents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native void filterVector(int[] arg0, int arg1, int arg2, int arg3, int[] arg4, int arg5, int arg6, int arg7, float[] arg8, int arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float[] arg16, float arg17, float arg18, float arg19, float arg20);

    void filterVector(int[] arg0, int arg1, int arg2, int arg3, int[] arg4, int arg5, int arg6, int arg7, float[] arg8, int arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16, float arg17, float arg18, float arg19) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSELinearConvolveShadowPeer.getShadowColor, com.sun.scenario.effect.impl.sw.sse.SSELinearConvolveShadowPeer.filterVector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native void filterHV(int[] arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5, int arg6, int arg7, int arg8, int arg9, float[] arg10, float[] arg11);

    void filterHV(int[] arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5, int arg6, int arg7, int arg8, int arg9, float[] arg10) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSELinearConvolveShadowPeer.getShadowColor, com.sun.scenario.effect.impl.sw.sse.SSELinearConvolveShadowPeer.filterHV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
