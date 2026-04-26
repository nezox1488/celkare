package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/EffectUtil.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class EffectUtil {

    // ========== ПОЛЯ ==========
    private static final int TEX_SIZE = 256;
    private static com.sun.prism.Texture itex;
    private static com.sun.prism.Texture dtex;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    static boolean renderEffectForRectangularNode(com.sun.javafx.sg.prism.NGNode arg0, com.sun.prism.Graphics arg1, com.sun.scenario.effect.Effect arg2, float arg3, boolean arg4, float arg5, float arg6, float arg7, float arg8) {
        // Байткод инструкций: 119
        // Вызовы методов: com.sun.prism.Graphics.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.is2D, com.sun.prism.Graphics.isDepthBuffer, com.sun.prism.Graphics.isDepthTest, com.sun.scenario.effect.InnerShadow.getRadius и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void renderRectInnerShadow(com.sun.prism.Graphics arg0, com.sun.scenario.effect.InnerShadow arg1, float arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 373
        // Числовые константы: 65536, 128.0, 0.5, 0.5
        // Вызовы методов: com.sun.prism.Texture.isSurfaceLost, com.sun.scenario.effect.InnerShadow.getChoke, com.sun.javafx.sg.prism.EffectUtil.fillGaussian, com.sun.prism.Image.fromByteAlphaData, com.sun.prism.Graphics.getResourceFactory и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.EffectUtil.itex, com.sun.prism.Texture$Usage.STATIC, com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE, com.sun.javafx.sg.prism.EffectUtil.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void drawClippedTexture(com.sun.prism.Graphics arg0, com.sun.prism.Texture arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13) {
        // Байткод инструкций: 137
        // Вызовы методов: com.sun.prism.Graphics.drawTextureRaw и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void renderRectDropShadow(com.sun.prism.Graphics arg0, com.sun.scenario.effect.DropShadow arg1, float arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 272
        // Числовые константы: 65536, 128.0, 0.5, 0.5
        // Вызовы методов: com.sun.prism.Texture.isSurfaceLost, com.sun.scenario.effect.DropShadow.getSpread, com.sun.javafx.sg.prism.EffectUtil.fillGaussian, com.sun.prism.Image.fromByteAlphaData, com.sun.prism.Graphics.getResourceFactory и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.EffectUtil.dtex, com.sun.prism.Texture$Usage.STATIC, com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE, com.sun.javafx.sg.prism.EffectUtil.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void fillGaussian(byte[] arg0, int arg1, float arg2, float arg3, boolean arg4) {
        // Байткод инструкций: 136
        // Числовые константы: 3.0, 1.4E-45, 1.4E-45, 255.0
        // Вызовы методов: java.lang.Math.exp и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.sun.prism.paint.Color toPrismColor(com.sun.scenario.effect.Color4f arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.scenario.effect.Color4f.getRed, com.sun.scenario.effect.Color4f.getGreen, com.sun.scenario.effect.Color4f.getBlue, com.sun.scenario.effect.Color4f.getAlpha, com.sun.prism.paint.Color.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private EffectUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
