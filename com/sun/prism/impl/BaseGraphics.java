package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/BaseGraphics.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class BaseGraphics implements com.sun.prism.RectShadowGraphics {

    // ========== ПОЛЯ ==========
    private static final com.sun.prism.BasicStroke DEFAULT_STROKE;
    private static final com.sun.prism.paint.Paint DEFAULT_PAINT;
    protected static final com.sun.javafx.geom.RoundRectangle2D scratchRRect;
    protected static final com.sun.javafx.geom.Ellipse2D scratchEllipse;
    protected static final com.sun.javafx.geom.Line2D scratchLine;
    protected static final com.sun.javafx.geom.transform.BaseTransform IDENT;
    private final com.sun.javafx.geom.transform.Affine3D transform3D;
    private com.sun.javafx.sg.prism.NGCamera camera;
    private com.sun.javafx.geom.RectBounds devClipRect;
    private com.sun.javafx.geom.RectBounds finalClipRect;
    protected com.sun.javafx.geom.RectBounds nodeBounds;
    private com.sun.javafx.geom.Rectangle clipRect;
    private int clipRectIndex;
    private boolean hasPreCullingBits;
    private float extraAlpha;
    private com.sun.prism.CompositeMode compMode;
    private boolean antialiasedShape;
    private boolean depthBuffer;
    private boolean depthTest;
    protected com.sun.prism.paint.Paint paint;
    protected com.sun.prism.BasicStroke stroke;
    protected boolean isSimpleTranslate;
    protected float transX;
    protected float transY;
    private final com.sun.prism.impl.BaseContext context;
    private final com.sun.prism.RenderTarget renderTarget;
    private boolean state3D;
    private float pixelScaleX;
    private float pixelScaleY;
    private com.sun.javafx.sg.prism.NodePath renderRoot;

    // ========== МЕТОДЫ ==========

    protected BaseGraphics(com.sun.prism.impl.BaseContext arg0, com.sun.prism.RenderTarget arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.prism.RenderTarget.getContentWidth, com.sun.prism.RenderTarget.getContentHeight, com.sun.javafx.geom.RectBounds.<init> и другие...
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.transform3D, com.sun.javafx.sg.prism.NGCamera.INSTANCE, com.sun.prism.impl.BaseGraphics.camera, com.sun.prism.impl.BaseGraphics.nodeBounds, com.sun.prism.impl.BaseGraphics.hasPreCullingBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.javafx.sg.prism.NGCamera getCamera() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.RenderTarget getRenderTarget() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.renderTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setState3D(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.state3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isState3D() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.state3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.glass.ui.Screen getAssociatedScreen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.BaseContext.getAssociatedScreen
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.ResourceFactory getResourceFactory() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.BaseContext.getResourceFactory
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform getTransformNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.transform3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPerspectiveTransform(com.sun.javafx.geom.transform.GeneralTransform3D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.impl.BaseContext.setPerspectiveTransform
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.setToIdentity, com.sun.javafx.geom.transform.Affine3D.setTransform, com.sun.prism.impl.BaseGraphics.validateTransformAndPaint
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.transform3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.setTransform, com.sun.prism.impl.BaseGraphics.validateTransformAndPaint
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.transform3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransform3D(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.setTransform, com.sun.prism.impl.BaseGraphics.validateTransformAndPaint
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.transform3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.concatenate, com.sun.prism.impl.BaseGraphics.validateTransformAndPaint
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.transform3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void translate(float arg0, float arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.translate, com.sun.prism.impl.BaseGraphics.validateTransformAndPaint
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.transform3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void translate(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.translate, com.sun.prism.impl.BaseGraphics.validateTransformAndPaint
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.transform3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scale(float arg0, float arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.scale, com.sun.prism.impl.BaseGraphics.validateTransformAndPaint
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.transform3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scale(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.scale, com.sun.prism.impl.BaseGraphics.validateTransformAndPaint
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.transform3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setClipRectIndex(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.clipRectIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getClipRectIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.clipRectIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setHasPreCullingBits(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.hasPreCullingBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasPreCullingBits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.hasPreCullingBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setRenderRoot(com.sun.javafx.sg.prism.NodePath arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.renderRoot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.javafx.sg.prism.NodePath getRenderRoot() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.renderRoot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void validateTransformAndPaint() {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.isTranslateOrIdentity, com.sun.prism.paint.Paint.getType, com.sun.javafx.geom.transform.Affine3D.getMxt, com.sun.javafx.geom.transform.Affine3D.getMyt
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.transform3D, com.sun.prism.impl.BaseGraphics.paint, com.sun.prism.paint.Paint$Type.COLOR, com.sun.prism.impl.BaseGraphics.isSimpleTranslate, com.sun.prism.impl.BaseGraphics.transX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.sg.prism.NGCamera getCameraNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDepthTest(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.depthTest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDepthTest() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.depthTest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDepthBuffer(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.depthBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDepthBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.depthBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAlphaTestShader() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.isDepthTest, com.sun.prism.impl.BaseGraphics.isDepthBuffer
        // Доступ к полям: com.sun.prism.impl.PrismSettings.forceAlphaTestShader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAntialiasedShape(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.antialiasedShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAntialiasedShape() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.antialiasedShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setPixelScaleFactors(float arg0, float arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.pixelScaleX, com.sun.prism.impl.BaseGraphics.pixelScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getPixelScaleFactorX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.pixelScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPixelScaleFactorY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.pixelScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCamera(com.sun.javafx.sg.prism.NGCamera arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Rectangle getClipRect() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.Rectangle.<init>
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.clipRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getClipRectNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.clipRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.RectBounds getFinalClipNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.finalClipRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setClipRect(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.geom.RectBounds.setBounds, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.RectBounds.intersectWith
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.finalClipRect, com.sun.prism.impl.BaseGraphics.devClipRect, com.sun.prism.impl.BaseGraphics.clipRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getExtraAlpha() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.extraAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setExtraAlpha(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.extraAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.CompositeMode getCompositeMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.compMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCompositeMode(com.sun.prism.CompositeMode arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.compMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.paint.Paint getPaint() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.paint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPaint(com.sun.prism.paint.Paint arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.validateTransformAndPaint
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.paint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.BasicStroke getStroke() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setStroke(com.sun.prism.BasicStroke arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.clear
        // Доступ к полям: com.sun.prism.paint.Color.TRANSPARENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void renderShape(com.sun.javafx.geom.Shape arg0, com.sun.prism.BasicStroke arg1, float arg2, float arg3, float arg4, float arg5);

    public void fill(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 86
        // Числовые константы: Infinity, Infinity, -Infinity, -Infinity
        // Вызовы методов: com.sun.prism.paint.Paint.isProportional, com.sun.javafx.geom.RectBounds.getMinX, com.sun.javafx.geom.RectBounds.getMinY, com.sun.javafx.geom.RectBounds.getWidth, com.sun.javafx.geom.RectBounds.getHeight и другие...
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.paint, com.sun.prism.impl.BaseGraphics.nodeBounds, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void draw(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 87
        // Числовые константы: Infinity, Infinity, -Infinity, -Infinity
        // Вызовы методов: com.sun.prism.paint.Paint.isProportional, com.sun.javafx.geom.RectBounds.getMinX, com.sun.javafx.geom.RectBounds.getMinY, com.sun.javafx.geom.RectBounds.getWidth, com.sun.javafx.geom.RectBounds.getHeight и другие...
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.paint, com.sun.prism.impl.BaseGraphics.nodeBounds, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.prism.impl.BaseGraphics.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.drawTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8) {
        // Байткод инструкций: 137
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.getTransformNoClone, com.sun.prism.Texture.getPixelFormat, com.sun.prism.impl.BaseContext.validatePaintOp, com.sun.prism.impl.BaseContext.validateTextureOp, com.sun.prism.Texture.getPhysicalWidth и другие...
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.isSimpleTranslate, com.sun.prism.impl.BaseGraphics.IDENT, com.sun.prism.PixelFormat.BYTE_ALPHA, com.sun.prism.impl.BaseGraphics.context, com.sun.prism.impl.BaseGraphics.transX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture3SliceH(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12) {
        // Байткод инструкций: 201
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.getTransformNoClone, com.sun.prism.Texture.getPixelFormat, com.sun.prism.impl.BaseContext.validatePaintOp, com.sun.prism.impl.BaseContext.validateTextureOp, com.sun.prism.Texture.getPhysicalWidth и другие...
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.isSimpleTranslate, com.sun.prism.impl.BaseGraphics.IDENT, com.sun.prism.PixelFormat.BYTE_ALPHA, com.sun.prism.impl.BaseGraphics.context, com.sun.prism.impl.BaseGraphics.transX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture3SliceV(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12) {
        // Байткод инструкций: 201
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.getTransformNoClone, com.sun.prism.Texture.getPixelFormat, com.sun.prism.impl.BaseContext.validatePaintOp, com.sun.prism.impl.BaseContext.validateTextureOp, com.sun.prism.Texture.getPhysicalWidth и другие...
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.isSimpleTranslate, com.sun.prism.impl.BaseGraphics.IDENT, com.sun.prism.PixelFormat.BYTE_ALPHA, com.sun.prism.impl.BaseGraphics.context, com.sun.prism.impl.BaseGraphics.transX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture9Slice(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16) {
        // Байткод инструкций: 349
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.getTransformNoClone, com.sun.prism.Texture.getPixelFormat, com.sun.prism.impl.BaseContext.validatePaintOp, com.sun.prism.impl.BaseContext.validateTextureOp, com.sun.prism.Texture.getPhysicalWidth и другие...
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.isSimpleTranslate, com.sun.prism.impl.BaseGraphics.IDENT, com.sun.prism.PixelFormat.BYTE_ALPHA, com.sun.prism.impl.BaseGraphics.context, com.sun.prism.impl.BaseGraphics.transX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTextureVO(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10) {
        // Байткод инструкций: 152
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.getTransformNoClone, com.sun.prism.Texture.getPixelFormat, com.sun.prism.impl.BaseContext.validatePaintOp, com.sun.prism.impl.BaseContext.validateTextureOp, com.sun.prism.Texture.getPhysicalWidth и другие...
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.isSimpleTranslate, com.sun.prism.impl.BaseGraphics.IDENT, com.sun.prism.PixelFormat.BYTE_ALPHA, com.sun.prism.impl.BaseGraphics.context, com.sun.prism.impl.BaseGraphics.transX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTextureRaw(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8) {
        // Байткод инструкций: 82
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.getTransformNoClone, com.sun.prism.Texture.getPixelFormat, com.sun.prism.impl.BaseContext.validatePaintOp, com.sun.prism.impl.BaseContext.validateTextureOp, com.sun.prism.impl.BaseContext.getVertexBuffer и другие...
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.isSimpleTranslate, com.sun.prism.impl.BaseGraphics.IDENT, com.sun.prism.impl.BaseGraphics.transX, com.sun.prism.impl.BaseGraphics.transY, com.sun.prism.PixelFormat.BYTE_ALPHA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawMappedTextureRaw(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12) {
        // Байткод инструкций: 86
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.getTransformNoClone, com.sun.prism.Texture.getPixelFormat, com.sun.prism.impl.BaseContext.validatePaintOp, com.sun.prism.impl.BaseContext.validateTextureOp, com.sun.prism.impl.BaseContext.getVertexBuffer и другие...
        // Доступ к полям: com.sun.prism.impl.BaseGraphics.isSimpleTranslate, com.sun.prism.impl.BaseGraphics.IDENT, com.sun.prism.impl.BaseGraphics.transX, com.sun.prism.impl.BaseGraphics.transY, com.sun.prism.PixelFormat.BYTE_ALPHA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
