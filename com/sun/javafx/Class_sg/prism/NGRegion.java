package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGRegion.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGRegion extends com.sun.javafx.sg.prism.NGGroup {

    // ========== ПОЛЯ ==========
    private static final com.sun.javafx.geom.transform.Affine2D SCRATCH_AFFINE;
    private static final com.sun.javafx.geom.Rectangle TEMP_RECT;
    private static java.util.WeakHashMap imageCacheMap;
    private static final int CACHE_SLICE_V = 1;
    private static final int CACHE_SLICE_H = 2;
    private javafx.scene.layout.Background background;
    private javafx.geometry.Insets backgroundInsets;
    private javafx.scene.layout.Border border;
    private java.util.List normalizedFillCorners;
    private java.util.List normalizedStrokeCorners;
    private com.sun.javafx.geom.Shape shape;
    private com.sun.javafx.sg.prism.NGShape ngShape;
    private boolean scaleShape;
    private boolean centerShape;
    private boolean cacheShape;
    private float opaqueTop;
    private float opaqueRight;
    private float opaqueBottom;
    private float opaqueLeft;
    private float width;
    private float height;
    private int cacheMode;
    private java.lang.Integer cacheKey;
    private static final com.sun.scenario.effect.Offset nopEffect;
    private com.sun.javafx.sg.prism.EffectFilter nopEffectFilter;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public NGRegion() {
        // Байткод инструкций: 33
        // Числовые константы: NaN, NaN, NaN, NaN
        // Вызовы методов: com.sun.javafx.sg.prism.NGGroup.<init>
        // Доступ к полям: javafx.scene.layout.Background.EMPTY, com.sun.javafx.sg.prism.NGRegion.background, javafx.geometry.Insets.EMPTY, com.sun.javafx.sg.prism.NGRegion.backgroundInsets, javafx.scene.layout.Border.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.prism.paint.Paint getPlatformPaint(javafx.scene.paint.Paint arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getPaintAccessor, com.sun.javafx.tk.Toolkit$PaintAccessor.getPlatformPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void updateShape(java.lang.Object arg0, boolean arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.getPeer, com.sun.javafx.sg.prism.NGShape.getShape, com.sun.javafx.sg.prism.NGRegion.invalidateOpaqueRegion, com.sun.javafx.sg.prism.NGRegion.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.ngShape, com.sun.javafx.sg.prism.NGRegion.shape, com.sun.javafx.sg.prism.NGRegion.scaleShape, com.sun.javafx.sg.prism.NGRegion.centerShape, com.sun.javafx.sg.prism.NGRegion.cacheShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSize(float arg0, float arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.sg.prism.NGRegion.invalidateOpaqueRegion, com.sun.javafx.sg.prism.NGRegion.visualsChanged, javafx.scene.layout.Background.isFillPercentageBased
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.width, com.sun.javafx.sg.prism.NGRegion.height, com.sun.javafx.sg.prism.NGRegion.cacheKey, com.sun.javafx.sg.prism.NGRegion.background, com.sun.javafx.sg.prism.NGRegion.backgroundInsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void imagesUpdated() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.sg.prism.NGRegion.visualsChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateBorder(javafx.scene.layout.Border arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.layout.Border.getOutsets, javafx.geometry.Insets.equals, com.sun.javafx.sg.prism.NGRegion.geometryChanged, com.sun.javafx.sg.prism.NGRegion.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.border, javafx.scene.layout.Border.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateStrokeCorners(java.util.List arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.normalizedStrokeCorners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.layout.CornerRadii getNormalizedStrokeRadii(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.layout.Border.getStrokes, java.util.List.get, javafx.scene.layout.BorderStroke.getRadii
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.normalizedStrokeCorners, com.sun.javafx.sg.prism.NGRegion.border
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void updateBackground(javafx.scene.layout.Background arg0) {
        // Байткод инструкций: 130
        // Вызовы методов: javafx.scene.layout.Background.getFills, java.util.List.isEmpty, java.util.List.size, java.util.List.get, javafx.scene.layout.BackgroundFill.getFill и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.background, javafx.scene.layout.Background.EMPTY, com.sun.javafx.sg.prism.NGRegion.cacheMode, com.sun.prism.impl.PrismSettings.disableRegionCaching, com.sun.javafx.sg.prism.NGRegion.shape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateFillCorners(java.util.List arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.normalizedFillCorners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.layout.CornerRadii getNormalizedFillRadii(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.layout.Background.getFills, java.util.List.get, javafx.scene.layout.BackgroundFill.getRadii
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.normalizedFillCorners, com.sun.javafx.sg.prism.NGRegion.background
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setOpaqueInsets(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.sg.prism.NGRegion.invalidateOpaqueRegion
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.opaqueTop, com.sun.javafx.sg.prism.NGRegion.opaqueRight, com.sun.javafx.sg.prism.NGRegion.opaqueBottom, com.sun.javafx.sg.prism.NGRegion.opaqueLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearDirtyTree() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.sg.prism.NGGroup.clearDirtyTree, com.sun.javafx.sg.prism.NGShape.clearDirtyTree
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.ngShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.sg.prism.RegionImageCache getImageCache(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.prism.Graphics.getAssociatedScreen, java.util.WeakHashMap.get, com.sun.javafx.sg.prism.RegionImageCache.getBackingStore, com.sun.prism.RTTexture.isSurfaceLost, java.util.WeakHashMap.remove
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.imageCacheMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Integer getCacheKey(int arg0, int arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: javafx.scene.layout.Background.hashCode, java.lang.Object.hashCode, java.lang.Integer.valueOf
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.cacheKey, com.sun.javafx.sg.prism.NGRegion.background, com.sun.javafx.sg.prism.NGRegion.shape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean supportsOpaqueRegions() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean hasOpaqueRegion() {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.sg.prism.NGGroup.hasOpaqueRegion, java.lang.Float.isNaN
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.opaqueTop, com.sun.javafx.sg.prism.NGRegion.opaqueRight, com.sun.javafx.sg.prism.NGRegion.opaqueBottom, com.sun.javafx.sg.prism.NGRegion.opaqueLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.javafx.geom.RectBounds computeOpaqueRegion(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.geom.RectBounds.deriveWithNewBounds
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.opaqueLeft, com.sun.javafx.sg.prism.NGRegion.opaqueTop, com.sun.javafx.sg.prism.NGRegion.width, com.sun.javafx.sg.prism.NGRegion.opaqueRight, com.sun.javafx.sg.prism.NGRegion.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.javafx.sg.prism.NGNode$RenderRootResult computeRenderRoot(com.sun.javafx.sg.prism.NodePath arg0, com.sun.javafx.geom.RectBounds arg1, int arg2, com.sun.javafx.geom.transform.BaseTransform arg3, com.sun.javafx.geom.transform.GeneralTransform3D arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.sg.prism.NGGroup.computeRenderRoot, com.sun.javafx.sg.prism.NGRegion.computeNodeRenderRoot
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode$RenderRootResult.NO_RENDER_ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean hasVisuals() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.layout.Border.isEmpty, javafx.scene.layout.Background.isEmpty
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.border, com.sun.javafx.sg.prism.NGRegion.background
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean hasOverlappingContents() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void renderContent(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: com.sun.prism.Graphics.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.is2D, com.sun.javafx.sg.prism.NGRegion.isContentBounds2D, com.sun.javafx.sg.prism.NGRegion.getEffectFilter, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.$assertionsDisabled, com.sun.javafx.sg.prism.NGRegion.nopEffectFilter, com.sun.javafx.sg.prism.NGRegion.nopEffect, com.sun.javafx.sg.prism.NGRegion.shape, com.sun.javafx.sg.prism.NGRegion.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderAsShape(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 229
        // Строковые константы: "Rendering region shape image t...", "Cached region shape image used"
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.Background.isEmpty, javafx.scene.layout.Background.getOutsets, javafx.geometry.Insets.getTop, javafx.geometry.Insets.getRight, javafx.geometry.Insets.getBottom и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.background, com.sun.javafx.sg.prism.NGRegion.cacheMode, com.sun.javafx.sg.prism.NGRegion.TEMP_RECT, com.sun.javafx.sg.prism.NGRegion.shape, com.sun.javafx.geom.Rectangle.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderBackgroundShape(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 152
        // Строковые константы: "NGRegion renderBackgroundShape..."
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.incrementCounter, com.sun.javafx.sg.prism.NGRegion.getName, com.sun.javafx.logging.PulseLogger.addMessage, javafx.scene.layout.Background.getFills, java.util.List.size и другие...
        // Доступ к полям: com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.sg.prism.NGRegion.background, com.sun.javafx.sg.prism.NGRegion.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderAsRectangle(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.layout.Background.isEmpty, com.sun.javafx.sg.prism.NGRegion.renderBackgroundRectangle, javafx.scene.layout.Border.isEmpty, com.sun.javafx.sg.prism.NGRegion.renderBorderRectangle
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.background, com.sun.javafx.sg.prism.NGRegion.border
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderBackgroundRectangle(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 604
        // Строковые константы: "Rendering region background im..."
        // Вызовы методов: com.sun.javafx.sg.prism.NGRegion.updateBackgroundInsets, javafx.geometry.Insets.getLeft, javafx.geometry.Insets.getRight, javafx.geometry.Insets.getTop, javafx.geometry.Insets.getBottom и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.backgroundInsets, com.sun.javafx.sg.prism.NGRegion.width, com.sun.javafx.sg.prism.NGRegion.cacheMode, com.sun.javafx.sg.prism.NGRegion.height, com.sun.javafx.sg.prism.NGRegion.background
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderBackgroundRectangleFromCache(com.sun.prism.Graphics arg0, com.sun.prism.RTTexture arg1, com.sun.javafx.geom.Rectangle arg2, int arg3, int arg4, double arg5, double arg6, double arg7, double arg8, int arg9, int arg10, int arg11, int arg12) {
        // Байткод инструкций: 363
        // Строковые константы: "Cached region background image..."
        // Числовые константы: 0.49609375, 0.49609375, 0.49609375, 0.49609375, 0.49609375 и еще 11
        // Вызовы методов: com.sun.prism.Graphics.drawTexture, com.sun.prism.Graphics.drawTexture3SliceH, com.sun.prism.Graphics.drawTexture3SliceV, com.sun.prism.Graphics.drawTexture9Slice, com.sun.javafx.logging.PulseLogger.incrementCounter и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.width, com.sun.javafx.sg.prism.NGRegion.height, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderBackgroundRectanglesDirectly(com.sun.prism.Graphics arg0, float arg1, float arg2) {
        // Байткод инструкций: 170
        // Строковые константы: "NGRegion renderBackgrounds slo..."
        // Числовые константы: 4.0
        // Вызовы методов: javafx.scene.layout.Background.getFills, java.util.List.size, java.util.List.get, javafx.scene.layout.BackgroundFill.getInsets, javafx.geometry.Insets.getTop и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.background, com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderBorderRectangle(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 1385
        // Числовые константы: 2.0, 3.141592653589793, 2.0, 2.0, -0.21460183660255172 и еще 3
        // Вызовы методов: javafx.scene.layout.Border.getImages, java.util.List.isEmpty, javafx.scene.layout.Border.getStrokes, java.util.Collections.emptyList, java.util.List.size и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.border, com.sun.javafx.sg.prism.NGRegion.height, com.sun.javafx.sg.prism.NGRegion.width, javafx.scene.shape.StrokeType.OUTSIDE, javafx.scene.shape.StrokeType.INSIDE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateBackgroundInsets() {
        // Байткод инструкций: 114
        // Вызовы методов: javafx.scene.layout.Background.getFills, java.util.List.size, java.util.List.get, javafx.scene.layout.BackgroundFill.getInsets, com.sun.javafx.sg.prism.NGRegion.getNormalizedFillRadii и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.background, com.sun.javafx.sg.prism.NGRegion.backgroundInsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int widthSize(boolean arg0, double arg1, float arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Math.round
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int sliceSize(boolean arg0, double arg1, float arg2, float arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Math.round
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int roundUp(double arg0) {
        // Байткод инструкций: 18
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.sun.prism.BasicStroke createStroke(javafx.scene.layout.BorderStrokeStyle arg0, double arg1, double arg2, boolean arg3) {
        // Байткод инструкций: 300
        // Строковые константы: "Should never have been asked t..."
        // Числовые константы: 2.0, 2.0, 2.0, 2.0, 2.0 и еще 4
        // Вызовы методов: javafx.scene.layout.BorderStrokeStyle.getLineCap, javafx.scene.layout.BorderStrokeStyle.getLineJoin, javafx.scene.layout.BorderStrokeStyle.getType, javafx.scene.shape.StrokeType.ordinal, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: javafx.scene.shape.StrokeLineCap.BUTT, javafx.scene.shape.StrokeLineCap.SQUARE, javafx.scene.shape.StrokeLineJoin.BEVEL, javafx.scene.shape.StrokeLineJoin.MITER, com.sun.javafx.sg.prism.NGRegion.scaleShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setBorderStyle(com.sun.prism.Graphics arg0, javafx.scene.layout.BorderStroke arg1, double arg2, boolean arg3) {
        // Байткод инструкций: 118
        // Вызовы методов: javafx.scene.layout.BorderStroke.getWidths, javafx.scene.layout.BorderStroke.getTopStyle, javafx.scene.layout.BorderWidths.isTopAsPercentage, javafx.scene.layout.BorderWidths.getTop, javafx.scene.layout.BorderStroke.getTopStroke и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.height, com.sun.javafx.sg.prism.NGRegion.width, javafx.scene.layout.BorderStrokeStyle.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doCorner(com.sun.javafx.geom.Path2D arg0, javafx.scene.layout.CornerRadii arg1, float arg2, float arg3, int arg4, float arg5, float arg6, boolean arg7) {
        // Байткод инструкций: 132
        // Вызовы методов: javafx.scene.layout.CornerRadii.getTopLeftHorizontalRadius, javafx.scene.layout.CornerRadii.getTopLeftVerticalRadius, javafx.scene.layout.CornerRadii.getTopRightHorizontalRadius, javafx.scene.layout.CornerRadii.getTopRightVerticalRadius, javafx.scene.layout.CornerRadii.getBottomRightHorizontalRadius и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D$CornerPrefix.MOVE_THEN_CORNER, com.sun.javafx.geom.Path2D$CornerPrefix.LINE_THEN_CORNER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.geom.Path2D createPath(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, javafx.scene.layout.CornerRadii arg6) {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>, com.sun.javafx.sg.prism.NGRegion.doCorner, com.sun.javafx.geom.Path2D.closePath и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.Path2D makeRoundedEdge(javafx.scene.layout.CornerRadii arg0, float arg1, float arg2, float arg3, float arg4, int arg5) {
        // Байткод инструкций: 28
        // Числовые константы: 0.5, 0.5
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>, com.sun.javafx.sg.prism.NGRegion.doCorner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.Path2D[] createPaths(float arg0, float arg1, float arg2, float arg3, javafx.scene.layout.CornerRadii arg4) {
        // Байткод инструкций: 57
        // Вызовы методов: com.sun.javafx.sg.prism.NGRegion.makeRoundedEdge и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.width, com.sun.javafx.sg.prism.NGRegion.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.Shape resizeShape(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 232
        // Вызовы методов: com.sun.javafx.geom.Shape.getBounds, com.sun.javafx.geom.transform.Affine2D.setToIdentity, com.sun.javafx.geom.transform.Affine2D.translate, com.sun.javafx.geom.RectBounds.getWidth, com.sun.javafx.geom.RectBounds.getHeight и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.shape, com.sun.javafx.sg.prism.NGRegion.scaleShape, com.sun.javafx.sg.prism.NGRegion.SCRATCH_AFFINE, com.sun.javafx.sg.prism.NGRegion.width, com.sun.javafx.sg.prism.NGRegion.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void paintTiles(com.sun.prism.Graphics arg0, com.sun.prism.Image arg1, javafx.scene.layout.BorderRepeat arg2, javafx.scene.layout.BorderRepeat arg3, javafx.geometry.Side arg4, javafx.geometry.Side arg5, float arg6, float arg7, float arg8, float arg9, int arg10, int arg11, int arg12, int arg13, float arg14, float arg15, float arg16, float arg17) {
        // Байткод инструкций: 67
        // Вызовы методов: javafx.scene.layout.BorderRepeat.ordinal, com.sun.javafx.sg.prism.NGRegion.paintTiles и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion$1.$SwitchMap$javafx$scene$layout$BorderRepeat, javafx.scene.layout.BackgroundRepeat.REPEAT, javafx.scene.layout.BackgroundRepeat.NO_REPEAT, javafx.scene.layout.BackgroundRepeat.ROUND, javafx.scene.layout.BackgroundRepeat.SPACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void paintTiles(com.sun.prism.Graphics arg0, com.sun.prism.Image arg1, javafx.scene.layout.BackgroundRepeat arg2, javafx.scene.layout.BackgroundRepeat arg3, javafx.geometry.Side arg4, javafx.geometry.Side arg5, float arg6, float arg7, float arg8, float arg9, int arg10, int arg11, int arg12, int arg13, float arg14, float arg15, float arg16, float arg17) {
        // Байткод инструкций: 576
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.prism.Image.getWidth, com.sun.prism.Image.getHeight, com.sun.prism.Image.createSubImage, com.sun.prism.paint.ImagePattern.<init> и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.$assertionsDisabled, javafx.scene.layout.BackgroundRepeat.REPEAT, javafx.scene.layout.BackgroundRepeat.SPACE, javafx.scene.layout.BackgroundRepeat.NO_REPEAT, javafx.geometry.Side.RIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final javafx.scene.layout.Border getBorder() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.border
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final javafx.scene.layout.Background getBackground() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.background
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final float getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    final float getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGRegion.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
