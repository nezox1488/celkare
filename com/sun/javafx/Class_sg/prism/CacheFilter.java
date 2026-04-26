package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/CacheFilter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class CacheFilter {

    // ========== ПОЛЯ ==========
    private static final com.sun.javafx.geom.Rectangle TEMP_RECT;
    private static final com.sun.javafx.geom.DirtyRegionContainer TEMP_CONTAINER;
    private static final com.sun.javafx.geom.transform.Affine3D TEMP_CACHEFILTER_TRANSFORM;
    private static final com.sun.javafx.geom.RectBounds TEMP_BOUNDS;
    private static final double EPSILON = 1.0E-7;
    private com.sun.prism.RTTexture tempTexture;
    private double lastXDelta;
    private double lastYDelta;
    private com.sun.javafx.sg.prism.CacheFilter$ScrollCacheState scrollCacheState;
    private com.sun.scenario.effect.ImageData cachedImageData;
    private com.sun.javafx.geom.Rectangle cacheBounds;
    private final com.sun.javafx.geom.transform.Affine2D cachedXform;
    private double cachedScaleX;
    private double cachedScaleY;
    private double cachedRotate;
    private double cachedX;
    private double cachedY;
    private com.sun.javafx.sg.prism.NGNode node;
    private final com.sun.javafx.geom.transform.Affine2D screenXform;
    private boolean scaleHint;
    private boolean rotateHint;
    private javafx.scene.CacheHint cacheHint;
    private boolean wasUnsupported;

    // ========== МЕТОДЫ ==========

    private com.sun.javafx.geom.Rectangle computeDirtyRegionForTranslate() {
        // Байткод инструкций: 78
        // Вызовы методов: com.sun.javafx.geom.Rectangle.setBounds и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.lastXDelta, com.sun.javafx.sg.prism.CacheFilter.TEMP_RECT, com.sun.javafx.sg.prism.CacheFilter.cacheBounds, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.geom.Rectangle.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected CacheFilter(com.sun.javafx.sg.prism.NGNode arg0, javafx.scene.CacheHint arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.transform.Affine2D.<init>, com.sun.javafx.sg.prism.CacheFilter.setHint
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter$ScrollCacheState.CHECKING_PRECONDITIONS, com.sun.javafx.sg.prism.CacheFilter.scrollCacheState, com.sun.javafx.sg.prism.CacheFilter.cacheBounds, com.sun.javafx.sg.prism.CacheFilter.cachedXform, com.sun.javafx.sg.prism.CacheFilter.screenXform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHint(javafx.scene.CacheHint arg0) {
        // Байткод инструкций: 38
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.cacheHint, javafx.scene.CacheHint.SPEED, javafx.scene.CacheHint.SCALE, javafx.scene.CacheHint.SCALE_AND_ROTATE, com.sun.javafx.sg.prism.CacheFilter.scaleHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isScaleHint() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.scaleHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final boolean isRotateHint() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.rotateHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean matchesHint(javafx.scene.CacheHint arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.cacheHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean unsupported(double[] arg0) {
        // Байткод инструкций: 83
        // Числовые константы: 1.0E-7, -1.0E-7, 1.0E-7, 1.0E-7, 1.0E-7 и еще 5
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.cachedScaleX, com.sun.javafx.sg.prism.CacheFilter.cachedScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isXformScrollCacheCapable(double[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.sg.prism.CacheFilter.unsupported
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.rotateHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean needToRenderCache(com.sun.javafx.geom.transform.BaseTransform arg0, double[] arg1, float arg2, float arg3) {
        // Байткод инструкций: 222
        // Числовые константы: 1.0E-7, 1.0E-7, 1.0E-7, 1.0E-7, 1.0E-7 и еще 1
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.rint, com.sun.javafx.sg.prism.NGNode.clearDirtyTree, com.sun.javafx.sg.prism.CacheFilter.scrollCacheCapable, com.sun.javafx.sg.prism.CacheFilter.isXformScrollCacheCapable и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.cachedImageData, com.sun.javafx.sg.prism.CacheFilter.lastXDelta, com.sun.javafx.sg.prism.CacheFilter.lastYDelta, com.sun.javafx.sg.prism.CacheFilter.cacheBounds, com.sun.javafx.geom.Rectangle.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateScreenXform(double[] arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.setToScale, com.sun.javafx.geom.transform.Affine2D.rotate, com.sun.javafx.geom.transform.Affine2D.setToRotation, com.sun.javafx.geom.transform.Affine2D.setTransform и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.scaleHint, com.sun.javafx.sg.prism.CacheFilter.rotateHint, com.sun.javafx.sg.prism.CacheFilter.cachedScaleX, com.sun.javafx.sg.prism.CacheFilter.cachedScaleY, com.sun.javafx.sg.prism.CacheFilter.cachedRotate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidate() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.sg.prism.CacheFilter.imageDataUnref
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.scrollCacheState, com.sun.javafx.sg.prism.CacheFilter$ScrollCacheState.ENABLED, com.sun.javafx.sg.prism.CacheFilter$ScrollCacheState.CHECKING_PRECONDITIONS, com.sun.javafx.sg.prism.CacheFilter.lastYDelta, com.sun.javafx.sg.prism.CacheFilter.lastXDelta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void imageDataUnref() {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.prism.RTTexture.dispose, com.sun.scenario.effect.ImageData.getUntransformedImage, com.sun.scenario.effect.Filterable.lock, com.sun.scenario.effect.ImageData.unref
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.tempTexture, com.sun.javafx.sg.prism.CacheFilter.cachedImageData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void invalidateByTranslation(double arg0, double arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.sg.prism.CacheFilter.imageDataUnref
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.cachedImageData, com.sun.javafx.sg.prism.CacheFilter.scrollCacheState, com.sun.javafx.sg.prism.CacheFilter$ScrollCacheState.DISABLED, com.sun.javafx.sg.prism.CacheFilter.lastYDelta, com.sun.javafx.sg.prism.CacheFilter.lastXDelta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.sg.prism.CacheFilter.invalidate
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    double[] unmatrix(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 158
        // Числовые константы: 6.283185307179586, 3.141592653589793
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMyx, com.sun.javafx.geom.transform.BaseTransform.getMyy, com.sun.javafx.sg.prism.CacheFilter.unitDir и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    double unitDir(double arg0) {
        // Байткод инструкций: 10
        // Числовые константы: -1.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    void v2combine(double[] arg0, double[] arg1, double[] arg2, double arg3, double arg4) {
        // Байткод инструкций: 29
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    double v2dot(double[] arg0, double[] arg1) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    void v2scale(double[] arg0, double arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.sg.prism.CacheFilter.v2length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    double v2length(double[] arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    void render(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 283
        // Строковые константы: "CacheFilter rebuilding", "CacheFilter not used"
        // Вызовы методов: com.sun.prism.Graphics.getTransformNoClone, com.sun.prism.Graphics.getAssociatedScreen, com.sun.scenario.effect.impl.prism.PrFilterContext.getInstance, com.sun.javafx.sg.prism.CacheFilter.unmatrix, com.sun.javafx.sg.prism.CacheFilter.unsupported и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.lastXDelta, com.sun.javafx.sg.prism.CacheFilter.lastYDelta, com.sun.javafx.sg.prism.CacheFilter.cachedImageData, com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.sg.prism.CacheFilter.scaleHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.effect.ImageData createImageData(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.Rectangle arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.scenario.effect.Effect.getCompatibleImage, com.sun.scenario.effect.impl.prism.PrDrawable.getTextureObject, com.sun.prism.Texture.contentsUseful, com.sun.scenario.effect.ImageData.<init>
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void renderNodeToCache(com.sun.scenario.effect.ImageData arg0, com.sun.javafx.geom.Rectangle arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3) {
        // Байткод инструкций: 83
        // Вызовы методов: com.sun.scenario.effect.ImageData.getUntransformedImage, com.sun.scenario.effect.impl.prism.PrDrawable.createGraphics, com.sun.javafx.geom.transform.Affine3D.setToIdentity, com.sun.javafx.geom.transform.Affine3D.translate, com.sun.javafx.geom.transform.Affine3D.concatenate и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.TEMP_CACHEFILTER_TRANSFORM, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.sg.prism.CacheFilter.TEMP_CONTAINER, com.sun.javafx.sg.prism.CacheFilter.TEMP_BOUNDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void renderNodeToScreen(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.getEffectFilter, com.sun.javafx.sg.prism.NGNode.renderEffect, com.sun.javafx.sg.prism.NGNode.renderContent
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void renderCacheToScreen(java.lang.Object arg0, com.sun.scenario.effect.Filterable arg1, double arg2, double arg3) {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.getMxx, com.sun.javafx.geom.transform.Affine2D.getMyx, com.sun.javafx.geom.transform.Affine2D.getMxy, com.sun.javafx.geom.transform.Affine2D.getMyy, com.sun.prism.Graphics.setTransform
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.screenXform, com.sun.javafx.sg.prism.CacheFilter.cachedX, com.sun.javafx.sg.prism.CacheFilter.cachedY, com.sun.javafx.sg.prism.CacheFilter.cachedImageData, com.sun.javafx.geom.Rectangle.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean scrollCacheCapable() {
        // Байткод инструкций: 136
        // Вызовы методов: com.sun.javafx.sg.prism.NGGroup.getChildren, java.util.List.size, java.util.List.get, com.sun.javafx.sg.prism.NGNode.getTransform, com.sun.javafx.geom.transform.BaseTransform.is2D и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.node, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.sg.prism.CacheFilter.TEMP_BOUNDS, javafx.geometry.Insets.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void moveCacheBy(com.sun.scenario.effect.ImageData arg0, double arg1, double arg2) {
        // Байткод инструкций: 132
        // Вызовы методов: com.sun.scenario.effect.ImageData.getUntransformedImage, com.sun.scenario.effect.ImageData.getUntransformedBounds, java.lang.Math.max, java.lang.Math.abs, com.sun.scenario.effect.impl.prism.PrDrawable.createGraphics и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.sg.prism.CacheFilter.tempTexture, com.sun.prism.Texture$WrapMode.CLAMP_NOT_NEEDED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.Rectangle getCacheBounds(com.sun.javafx.geom.Rectangle arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.getClippedBounds, com.sun.javafx.geom.Rectangle.setBounds
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.node, com.sun.javafx.sg.prism.CacheFilter.TEMP_BOUNDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.geom.BaseBounds computeDirtyBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.transform.GeneralTransform3D arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.isEmpty, com.sun.javafx.geom.BaseBounds.deriveWithNewBounds, com.sun.javafx.geom.BaseBounds.roundOut, com.sun.javafx.sg.prism.NGNode.computePadding, com.sun.javafx.geom.transform.BaseTransform.transform
        // Доступ к полям: com.sun.javafx.sg.prism.CacheFilter.node, com.sun.javafx.sg.prism.NGNode.dirtyBounds, com.sun.javafx.sg.prism.NGNode.transformedBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
