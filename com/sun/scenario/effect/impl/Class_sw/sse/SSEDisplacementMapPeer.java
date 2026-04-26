package com.sun.scenario.effect.impl.sw.sse;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/sw/sse/SSEDisplacementMapPeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SSEDisplacementMapPeer extends com.sun.scenario.effect.impl.sw.sse.SSEEffectPeer {

    // ========== МЕТОДЫ ==========

    public SSEDisplacementMapPeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEEffectPeer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final com.sun.scenario.effect.DisplacementMap getEffect() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEEffectPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float[] getSampletx() {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEDisplacementMapPeer.getEffect, com.sun.scenario.effect.DisplacementMap.getOffsetX, com.sun.scenario.effect.DisplacementMap.getOffsetY, com.sun.scenario.effect.DisplacementMap.getScaleX, com.sun.scenario.effect.DisplacementMap.getScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float[] getImagetx() {
        // Байткод инструкций: 69
        // Числовые константы: 0.5
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEDisplacementMapPeer.getEffect, com.sun.scenario.effect.DisplacementMap.getWrap, com.sun.scenario.effect.impl.sw.sse.SSEDisplacementMapPeer.getInputNativeBounds, com.sun.scenario.effect.impl.sw.sse.SSEDisplacementMapPeer.getInputBounds и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getWrap() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEDisplacementMapPeer.getEffect, com.sun.scenario.effect.DisplacementMap.getWrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected java.lang.Object getSamplerData(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEDisplacementMapPeer.getEffect, com.sun.scenario.effect.DisplacementMap.getMapData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getTextureCoordinates(int arg0, float[] arg1, float arg2, float arg3, float arg4, float arg5, com.sun.javafx.geom.Rectangle arg6, com.sun.javafx.geom.transform.BaseTransform arg7) {
        // Байткод инструкций: 18
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.impl.state.RenderState arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.scenario.effect.ImageData[] arg4) {
        // Байткод инструкций: 226
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEDisplacementMapPeer.setEffect, com.sun.scenario.effect.impl.sw.sse.SSEDisplacementMapPeer.getResultBounds, com.sun.scenario.effect.impl.sw.sse.SSEDisplacementMapPeer.setDestBounds, com.sun.scenario.effect.impl.sw.sse.SSEDisplacementMapPeer.getSamplerData, com.sun.scenario.effect.FloatMap.getWidth и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native void filter(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, float arg6, float arg7, float arg8, float arg9, float[] arg10, float arg11, float arg12, float arg13, float arg14, int arg15, int arg16, int arg17, int[] arg18, float arg19, float arg20, float arg21, float arg22, int arg23, int arg24, int arg25, float arg26, float arg27, float arg28, float arg29, float arg30);

    protected com.sun.scenario.effect.Effect getEffect() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEDisplacementMapPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
