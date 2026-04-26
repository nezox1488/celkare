package com.sun.scenario.effect.impl.sw.sse;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/sw/sse/SSEPhongLighting_SPOTPeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SSEPhongLighting_SPOTPeer extends com.sun.scenario.effect.impl.sw.sse.SSEEffectPeer {

    // ========== ПОЛЯ ==========
    private java.nio.FloatBuffer kvals;

    // ========== МЕТОДЫ ==========

    public SSEPhongLighting_SPOTPeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEEffectPeer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final com.sun.scenario.effect.PhongLighting getEffect() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEEffectPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getSurfaceScale() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getSurfaceScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float getDiffuseConstant() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getDiffuseConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float getSpecularConstant() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getSpecularConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float getSpecularExponent() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getSpecularExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float[] getNormalizedLightPosition() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getLight, com.sun.scenario.effect.light.Light.getNormalizedLightPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float[] getLightPosition() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getLight, com.sun.scenario.effect.light.PointLight.getX, com.sun.scenario.effect.light.PointLight.getY, com.sun.scenario.effect.light.PointLight.getZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float[] getLightColor() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getLight, com.sun.scenario.effect.light.Light.getColor, com.sun.scenario.effect.Color4f.getPremultipliedRGBComponents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getLightSpecularExponent() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getLight, com.sun.scenario.effect.light.SpotLight.getSpecularExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float[] getNormalizedLightDirection() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getLight, com.sun.scenario.effect.light.SpotLight.getNormalizedLightDirection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.nio.FloatBuffer getKvals() {
        // Байткод инструкций: 180
        // Числовые константы: -1.0, -2.0, -1.0, -1.0, -2.0 и еще 2
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.getInputNativeBounds, com.sun.scenario.effect.impl.BufferUtil.newFloatBuffer, java.nio.FloatBuffer.clear, com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.getSurfaceScale, java.nio.FloatBuffer.put и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.kvals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getKvalsArrayLength() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.impl.state.RenderState arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.scenario.effect.ImageData[] arg4) {
        // Байткод инструкций: 296
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.setEffect, com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.getResultBounds, com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.setDestBounds, com.sun.scenario.effect.ImageData.getTransformedImage, com.sun.scenario.effect.impl.HeapImage.getPhysicalWidth и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native void filter(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int[] arg6, float arg7, float arg8, float arg9, float arg10, int arg11, int arg12, int arg13, float arg14, float[] arg15, float arg16, float arg17, float arg18, float arg19, float arg20, float arg21, float arg22, float arg23, float arg24, float arg25, int[] arg26, float arg27, float arg28, float arg29, float arg30, int arg31, int arg32, int arg33, float arg34, float arg35, float arg36);

    protected com.sun.scenario.effect.Effect getEffect() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.sw.sse.SSEPhongLighting_SPOTPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
