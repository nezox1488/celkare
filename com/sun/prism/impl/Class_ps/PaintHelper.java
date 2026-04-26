package com.sun.prism.impl.ps;

// Декомпилировано с демаппингом из: com/sun/prism/impl/ps/PaintHelper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class PaintHelper {

    // ========== ПОЛЯ ==========
    static final int MULTI_MAX_FRACTIONS = 12;
    private static final int MULTI_TEXTURE_SIZE = 16;
    private static final int MULTI_CACHE_SIZE = 256;
    private static final int GTEX_CLR_TABLE_SIZE = 101;
    private static final int GTEX_CLR_TABLE_MIRRORED_SIZE = 201;
    private static final float FULL_TEXEL_Y = 0.00390625;
    private static final float HALF_TEXEL_Y = 0.001953125;
    private static final java.nio.FloatBuffer stopVals;
    private static final java.nio.ByteBuffer bgraColors;
    private static final com.sun.prism.Image colorsImg;
    private static final int[] previousColors;
    private static final byte[] gtexColors;
    private static final com.sun.prism.Image gtexImg;
    private static long cacheOffset;
    private static com.sun.prism.Texture gradientCacheTexture;
    private static com.sun.prism.Texture gtexCacheTexture;
    private static final java.util.WeakHashMap gradientMap;
    private static final com.sun.javafx.geom.transform.Affine2D scratchXform2D;
    private static final com.sun.javafx.geom.transform.Affine3D scratchXform3D;
    private static com.sun.prism.paint.Color PINK;

    // ========== МЕТОДЫ ==========

    PaintHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static float len(float arg0, float arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static void initGradientTextures(com.sun.prism.ps.ShaderGraphics arg0) {
        // Байткод инструкций: 37
        // Числовые константы: -1
        // Вызовы методов: java.util.WeakHashMap.clear, com.sun.prism.ps.ShaderGraphics.getResourceFactory, com.sun.prism.ResourceFactory.createTexture, com.sun.prism.Texture.setLinearFiltering, com.sun.prism.Texture.contentsUseful
        // Доступ к полям: com.sun.prism.impl.ps.PaintHelper.cacheOffset, com.sun.prism.impl.ps.PaintHelper.gradientMap, com.sun.prism.PixelFormat.BYTE_BGRA_PRE, com.sun.prism.Texture$Usage.DEFAULT, com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.prism.Texture getGradientTexture(com.sun.prism.ps.ShaderGraphics arg0, com.sun.prism.paint.Gradient arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.Texture.isSurfaceLost, com.sun.prism.impl.ps.PaintHelper.initGradientTextures, com.sun.prism.Texture.lock
        // Доступ к полям: com.sun.prism.impl.ps.PaintHelper.gradientCacheTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.prism.Texture getWrapGradientTexture(com.sun.prism.ps.ShaderGraphics arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.Texture.isSurfaceLost, com.sun.prism.impl.ps.PaintHelper.initGradientTextures, com.sun.prism.Texture.lock
        // Доступ к полям: com.sun.prism.impl.ps.PaintHelper.gtexCacheTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void stopsToImage(java.util.List arg0, int arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.RuntimeException.<init>, java.nio.ByteBuffer.clear, java.util.List.get, com.sun.prism.paint.Stop.getColor, com.sun.prism.paint.Color.putBgraPreBytes и другие...
        // Доступ к полям: com.sun.prism.impl.ps.PaintHelper.bgraColors, com.sun.prism.impl.ps.PaintHelper.previousColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void insertInterpColor(byte[] arg0, int arg1, com.sun.prism.paint.Color arg2, com.sun.prism.paint.Color arg3, float arg4) {
        // Байткод инструкций: 85
        // Числовые константы: 255.0, 255.0, 0.5, 0.5, 0.5 и еще 1
        // Вызовы методов: com.sun.prism.paint.Color.getBluePremult, com.sun.prism.paint.Color.getGreenPremult, com.sun.prism.paint.Color.getRedPremult, com.sun.prism.paint.Color.getAlpha и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void stopsToGtexImage(java.util.List arg0, int arg1) {
        // Байткод инструкций: 159
        // Числовые константы: 100.0, 0.5, 100.0, 0.5, 0.5
        // Вызовы методов: java.util.List.get, com.sun.prism.paint.Stop.getColor, com.sun.prism.paint.Stop.getOffset, com.sun.prism.impl.ps.PaintHelper.insertInterpColor и другие...
        // Доступ к полям: com.sun.prism.impl.ps.PaintHelper.gtexColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int initGradient(com.sun.prism.paint.Gradient arg0) {
        // Байткод инструкций: 66
        // Числовые константы: 256, 256, 256
        // Вызовы методов: com.sun.prism.paint.Gradient.getGradientOffset, java.util.WeakHashMap.containsKey, com.sun.prism.paint.Gradient.getStops, com.sun.prism.paint.Gradient.getNumStops, com.sun.prism.impl.ps.PaintHelper.stopsToImage и другие...
        // Доступ к полям: com.sun.prism.impl.ps.PaintHelper.gradientMap, com.sun.prism.impl.ps.PaintHelper.cacheOffset, com.sun.prism.impl.ps.PaintHelper.gradientCacheTexture, com.sun.prism.impl.ps.PaintHelper.colorsImg, com.sun.prism.impl.ps.PaintHelper.gtexCacheTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void setMultiGradient(com.sun.prism.ps.Shader arg0, com.sun.prism.paint.Gradient arg1) {
        // Байткод инструкций: 90
        // Строковые константы: "fractions", "offset"
        // Числовые константы: 256.0, 0.001953125
        // Вызовы методов: com.sun.prism.paint.Gradient.getStops, com.sun.prism.paint.Gradient.getNumStops, java.nio.FloatBuffer.clear, java.util.List.get, com.sun.prism.paint.Stop.getOffset и другие...
        // Доступ к полям: com.sun.prism.impl.ps.PaintHelper.stopVals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void setTextureGradient(com.sun.prism.ps.Shader arg0, com.sun.prism.paint.Gradient arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "content"
        // Числовые константы: 0.5, 0.5, 100.0, 100.0, 200.0
        // Вызовы методов: com.sun.prism.impl.ps.PaintHelper.initGradient, com.sun.prism.paint.Gradient.getSpreadMethod, com.sun.prism.Texture.getPhysicalWidth, com.sun.prism.Texture.getPhysicalHeight, com.sun.prism.ps.Shader.setConstant и другие...
        // Доступ к полям: com.sun.prism.impl.ps.PaintHelper.gtexCacheTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setLinearGradient(com.sun.prism.ps.ShaderGraphics arg0, com.sun.prism.ps.Shader arg1, com.sun.prism.paint.LinearGradient arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 266
        // Строковые константы: "gradParams", "perspVec", "gradParams" и еще 1
        // Вызовы методов: com.sun.prism.paint.LinearGradient.getGradientTransformNoClone, com.sun.prism.ps.ShaderGraphics.getPaintShaderTransform, com.sun.javafx.geom.transform.Affine3D.concatenate, com.sun.prism.paint.LinearGradient.getX1, com.sun.prism.paint.LinearGradient.getY1 и другие...
        // Доступ к полям: com.sun.prism.impl.ps.PaintHelper.scratchXform3D, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.javafx.geom.transform.AffineBase getLinearGradientTx(com.sun.prism.paint.LinearGradient arg0, com.sun.prism.ps.Shader arg1, com.sun.javafx.geom.transform.BaseTransform arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 140
        // Вызовы методов: com.sun.prism.paint.LinearGradient.getX1, com.sun.prism.paint.LinearGradient.getY1, com.sun.prism.paint.LinearGradient.getX2, com.sun.prism.paint.LinearGradient.getY2, com.sun.prism.paint.LinearGradient.isProportional и другие...
        // Доступ к полям: com.sun.prism.impl.ps.PaintHelper.scratchXform2D, com.sun.prism.impl.ps.PaintHelper.scratchXform3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void setRadialGradient(com.sun.prism.ps.ShaderGraphics arg0, com.sun.prism.ps.Shader arg1, com.sun.prism.paint.RadialGradient arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 401
        // Строковые константы: "perspVec", "m0", "m1" и еще 4
        // Числовые константы: 180.0, 0.5, 0.5, 0.99
        // Вызовы методов: com.sun.prism.ps.ShaderGraphics.getPaintShaderTransform, com.sun.prism.paint.RadialGradient.getRadius, com.sun.prism.paint.RadialGradient.getCenterX, com.sun.prism.paint.RadialGradient.getCenterY, com.sun.prism.paint.RadialGradient.getFocusAngle и другие...
        // Доступ к полям: com.sun.prism.impl.ps.PaintHelper.scratchXform3D, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.javafx.geom.transform.AffineBase getRadialGradientTx(com.sun.prism.paint.RadialGradient arg0, com.sun.prism.ps.Shader arg1, com.sun.javafx.geom.transform.BaseTransform arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 186
        // Строковые константы: "precalc"
        // Числовые константы: 180.0, 0.5, 0.5, 0.99
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.setTransform, com.sun.prism.paint.RadialGradient.getRadius, com.sun.prism.paint.RadialGradient.getCenterX, com.sun.prism.paint.RadialGradient.getCenterY, com.sun.prism.paint.RadialGradient.getFocusAngle и другие...
        // Доступ к полям: com.sun.prism.impl.ps.PaintHelper.scratchXform3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void setImagePattern(com.sun.prism.ps.ShaderGraphics arg0, com.sun.prism.ps.Shader arg1, com.sun.prism.paint.ImagePattern arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 388
        // Строковые константы: "perspVec", "xParams", "yParams" и еще 4
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: com.sun.prism.paint.ImagePattern.getX, com.sun.prism.paint.ImagePattern.getY, com.sun.prism.paint.ImagePattern.getWidth, com.sun.prism.paint.ImagePattern.getHeight, com.sun.prism.ps.ShaderGraphics.getResourceFactory и другие...
        // Доступ к полям: com.sun.prism.Texture$WrapMode.REPEAT, com.sun.prism.impl.ps.PaintHelper.scratchXform3D, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.javafx.geom.transform.AffineBase getImagePatternTx(com.sun.prism.ps.ShaderGraphics arg0, com.sun.prism.paint.ImagePattern arg1, com.sun.prism.ps.Shader arg2, com.sun.javafx.geom.transform.BaseTransform arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 193
        // Строковые константы: "content"
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: com.sun.prism.paint.ImagePattern.getX, com.sun.prism.paint.ImagePattern.getY, com.sun.prism.paint.ImagePattern.getWidth, com.sun.prism.paint.ImagePattern.getHeight, com.sun.prism.paint.ImagePattern.isProportional и другие...
        // Доступ к полям: com.sun.prism.Texture$WrapMode.REPEAT, com.sun.prism.impl.ps.PaintHelper.scratchXform2D, com.sun.prism.impl.ps.PaintHelper.scratchXform3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.javafx.geom.PickRay project(float arg0, float arg1, com.sun.javafx.sg.prism.NGCamera arg2, com.sun.javafx.geom.transform.BaseTransform arg3, com.sun.javafx.geom.PickRay arg4, com.sun.javafx.geom.Vec3d arg5, com.sun.javafx.geom.Point2D arg6) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.sg.prism.NGCamera.computePickRay, com.sun.javafx.geom.PickRay.project
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
