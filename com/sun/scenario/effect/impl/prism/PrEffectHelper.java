package com.sun.scenario.effect.impl.prism;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/PrEffectHelper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PrEffectHelper {

    // ========== МЕТОДЫ ==========

    public PrEffectHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void render(com.sun.scenario.effect.Effect arg0, com.sun.prism.Graphics arg1, float arg2, float arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 304
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrEffectHelper.getGraphicsClipNoClone, com.sun.prism.Graphics.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.copy, com.sun.javafx.geom.transform.BaseTransform.is2D, com.sun.javafx.geom.transform.BaseTransform.isIdentity и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.javafx.geom.Point2D project(float arg0, float arg1, double arg2, double arg3, com.sun.javafx.sg.prism.NGCamera arg4, com.sun.javafx.geom.transform.BaseTransform arg5, com.sun.javafx.geom.PickRay arg6, com.sun.javafx.geom.Vec3d arg7, com.sun.javafx.geom.Point2D arg8) {
        // Байткод инструкций: 46
        // Вызовы методов: com.sun.javafx.sg.prism.NGCamera.getViewWidth, com.sun.javafx.sg.prism.NGCamera.getViewHeight, com.sun.javafx.sg.prism.NGCamera.computePickRay, com.sun.javafx.geom.PickRay.getOriginNoClone, com.sun.scenario.effect.impl.prism.PrEffectHelper.unscale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void unscale(com.sun.javafx.geom.Vec3d arg0, double arg1, double arg2) {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.javafx.geom.Rectangle clipbounds(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1, com.sun.javafx.geom.Point2D arg2, com.sun.javafx.geom.Point2D arg3) {
        // Байткод инструкций: 191
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, java.lang.Math.floor, java.lang.Math.ceil, com.sun.javafx.geom.Rectangle.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.geom.Rectangle getGraphicsClipNoClone(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.prism.Graphics.getClipRectNoClone, com.sun.prism.Graphics.getRenderTarget, com.sun.prism.RenderTarget.getContentWidth, com.sun.prism.RenderTarget.getContentHeight, com.sun.javafx.geom.Rectangle.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void renderImageData(com.sun.prism.Graphics arg0, com.sun.scenario.effect.ImageData arg1, com.sun.javafx.geom.Rectangle arg2) {
        // Байткод инструкций: 164
        // Вызовы методов: com.sun.scenario.effect.ImageData.getUntransformedImage, com.sun.scenario.effect.ImageData.getTransform, com.sun.scenario.effect.ImageData.getUntransformedBounds, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.BaseTransform.getMxt и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
