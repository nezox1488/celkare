package com.sun.scenario.effect.impl.sw.sse;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/sw/sse/SSEBoxBlurPeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SSEBoxBlurPeer extends com.sun.scenario.effect.impl.sw.sse.SSEEffectPeer {

    // ========== МЕТОДЫ ==========

    public SSEBoxBlurPeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEEffectPeer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.impl.state.BoxRenderState arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.scenario.effect.ImageData[] arg4) {
        // Байткод инструкций: 218
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEBoxBlurPeer.setRenderState, com.sun.scenario.effect.impl.sw.sse.SSEBoxBlurPeer.getPass, com.sun.scenario.effect.impl.state.BoxRenderState.getBoxPixelSize, com.sun.scenario.effect.impl.state.BoxRenderState.getBlurPasses, com.sun.scenario.effect.ImageData.addref и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native void filterHorizontal(int[] arg0, int arg1, int arg2, int arg3, int[] arg4, int arg5, int arg6, int arg7);

    private static native void filterVertical(int[] arg0, int arg1, int arg2, int arg3, int[] arg4, int arg5, int arg6, int arg7);

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.impl.state.RenderState arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.scenario.effect.ImageData[] arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEBoxBlurPeer.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
