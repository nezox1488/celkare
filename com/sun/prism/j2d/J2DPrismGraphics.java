package com.sun.prism.j2d;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/J2DPrismGraphics.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class J2DPrismGraphics implements com.sun.prism.ReadbackGraphics, com.sun.prism.MaskTextureGraphics {

    // ========== ПОЛЯ ==========
    static final java.awt.MultipleGradientPaint$CycleMethod[] LGP_CYCLE_METHODS;
    static final com.sun.prism.j2d.paint.MultipleGradientPaint$CycleMethod[] RGP_CYCLE_METHODS;
    private static final com.sun.prism.BasicStroke DEFAULT_STROKE;
    private static final com.sun.prism.paint.Paint DEFAULT_PAINT;
    static java.awt.geom.AffineTransform J2D_IDENTITY;
    private int clipRectIndex;
    private boolean hasPreCullingBits;
    private float pixelScaleX;
    private float pixelScaleY;
    private static java.util.concurrent.ConcurrentHashMap fontMap;
    private static volatile int cleared;
    private static java.awt.geom.AffineTransform tmpAT;
    private static java.awt.geom.Path2D tmpQuadShape;
    private static java.awt.geom.Rectangle2D$Float tmpRect;
    private static java.awt.geom.Ellipse2D tmpEllipse;
    private static java.awt.geom.RoundRectangle2D tmpRRect;
    private static java.awt.geom.Line2D tmpLine;
    private static com.sun.prism.j2d.J2DPrismGraphics$AdaptorShape tmpAdaptor;
    private boolean antialiasedShape;
    com.sun.prism.j2d.J2DPresentable target;
    java.awt.Graphics2D g2d;
    com.sun.javafx.geom.transform.Affine2D transform;
    com.sun.javafx.geom.Rectangle clipRect;
    com.sun.javafx.geom.RectBounds devClipRect;
    com.sun.javafx.geom.RectBounds finalClipRect;
    com.sun.prism.paint.Paint paint;
    boolean paintWasProportional;
    com.sun.prism.BasicStroke stroke;
    boolean cull;
    java.awt.geom.Rectangle2D nodeBounds;
    private com.sun.javafx.sg.prism.NodePath renderRoot;

    // ========== МЕТОДЫ ==========

    static java.awt.Color toJ2DColor(com.sun.prism.paint.Color arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.paint.Color.getRed, com.sun.prism.paint.Color.getGreen, com.sun.prism.paint.Color.getBlue, com.sun.prism.paint.Color.getAlpha, java.awt.Color.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int fixFractions(float[] arg0, java.awt.Color[] arg1) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.Math.ulp и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.awt.Paint toJ2DPaint(com.sun.prism.paint.Paint arg0, java.awt.geom.Rectangle2D arg1) {
        // Байткод инструкций: 503
        // Числовые константы: -1.0, 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.toJ2DColor, com.sun.prism.paint.Gradient.isProportional, com.sun.prism.paint.Gradient.getStops, java.util.List.size, java.util.List.get и другие...
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.LGP_CYCLE_METHODS, com.sun.prism.j2d.J2DPrismGraphics.J2D_IDENTITY, com.sun.prism.j2d.J2DPrismGraphics.RGP_CYCLE_METHODS, com.sun.prism.j2d.paint.MultipleGradientPaint$ColorSpaceType.SRGB, com.sun.prism.Texture$WrapMode.REPEAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.awt.Stroke toJ2DStroke(com.sun.prism.BasicStroke arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: com.sun.prism.BasicStroke.getLineWidth, com.sun.prism.BasicStroke.getType, com.sun.prism.BasicStroke.getEndCap, com.sun.prism.BasicStroke.getLineJoin, com.sun.prism.BasicStroke.getMiterLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.awt.Font toJ2DFont(com.sun.javafx.font.FontStrike arg0) {
        // Байткод инструкций: 205
        // Вызовы методов: com.sun.javafx.font.FontStrike.getFontResource, com.sun.javafx.font.FontResource.getPeer, com.sun.javafx.font.FontResource.isEmbeddedFont, com.sun.prism.j2d.J2DFontFactory.registerFont, com.sun.javafx.PlatformUtil.isMac и другие...
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.fontMap, com.sun.prism.j2d.J2DPrismGraphics.cleared
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.awt.geom.AffineTransform toJ2DTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMyx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMyy, com.sun.javafx.geom.transform.BaseTransform.getMxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.awt.geom.AffineTransform tmpJ2DTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMyx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMyy, com.sun.javafx.geom.transform.BaseTransform.getMxt
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.tmpAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.javafx.geom.transform.BaseTransform toPrTransform(java.awt.geom.AffineTransform arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.awt.geom.AffineTransform.getScaleX, java.awt.geom.AffineTransform.getShearY, java.awt.geom.AffineTransform.getShearX, java.awt.geom.AffineTransform.getScaleY, java.awt.geom.AffineTransform.getTranslateX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.javafx.geom.Rectangle toPrRect(java.awt.Rectangle arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.Rectangle.<init>
        // Доступ к полям: java.awt.Rectangle.x, java.awt.Rectangle.y, java.awt.Rectangle.width, java.awt.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.awt.Shape tmpQuad(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: java.awt.geom.Path2D.reset, java.awt.geom.Path2D.moveTo, java.awt.geom.Path2D.lineTo, java.awt.geom.Path2D.closePath
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.tmpQuadShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.awt.geom.Rectangle2D tmpRect(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: java.awt.geom.Rectangle2D$Float.setRect
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.tmpRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.awt.Shape tmpEllipse(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: java.awt.geom.Ellipse2D.setFrame
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.tmpEllipse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.awt.Shape tmpRRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 16
        // Вызовы методов: java.awt.geom.RoundRectangle2D.setRoundRect
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.tmpRRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.awt.Shape tmpLine(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: java.awt.geom.Line2D.setLine
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.tmpLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.awt.Shape tmpShape(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics$AdaptorShape.setShape
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.tmpAdaptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    J2DPrismGraphics(com.sun.prism.j2d.J2DPresentable arg0, java.awt.Graphics2D arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.j2d.J2DPresentable.getContentWidth, com.sun.prism.j2d.J2DPresentable.getContentHeight, com.sun.prism.j2d.J2DPrismGraphics.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    J2DPrismGraphics(java.awt.Graphics2D arg0, int arg1, int arg2) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.j2d.J2DPrismGraphics.captureTransform, com.sun.javafx.geom.transform.Affine2D.<init>, com.sun.javafx.geom.RectBounds.<init>, java.awt.Graphics2D.setRenderingHint и другие...
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.hasPreCullingBits, com.sun.prism.j2d.J2DPrismGraphics.pixelScaleX, com.sun.prism.j2d.J2DPrismGraphics.pixelScaleY, com.sun.prism.j2d.J2DPrismGraphics.antialiasedShape, com.sun.prism.j2d.J2DPrismGraphics.nodeBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.RenderTarget getRenderTarget() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.Screen getAssociatedScreen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.j2d.J2DPresentable.getAssociatedScreen
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.ResourceFactory getResourceFactory() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.j2d.J2DPresentable.getResourceFactory
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void reset() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Rectangle getClipRect() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.Rectangle.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.clipRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getClipRectNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.clipRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.RectBounds getFinalClipNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.finalClipRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setClipRect(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.javafx.geom.RectBounds.setBounds, java.awt.Graphics2D.setClip, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.RectBounds.intersectWith, com.sun.prism.j2d.J2DPrismGraphics.setTransformG2D
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.finalClipRect, com.sun.prism.j2d.J2DPrismGraphics.devClipRect, com.sun.prism.j2d.J2DPrismGraphics.clipRect, com.sun.prism.j2d.J2DPrismGraphics.g2d, com.sun.prism.j2d.J2DPrismGraphics.J2D_IDENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.awt.AlphaComposite getAWTComposite() {
        // Байткод инструкций: 5
        // Вызовы методов: java.awt.Graphics2D.getComposite
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.g2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getExtraAlpha() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.getAWTComposite, java.awt.AlphaComposite.getAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setExtraAlpha(float arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.getAWTComposite, java.awt.AlphaComposite.derive, java.awt.Graphics2D.setComposite
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.g2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.CompositeMode getCompositeMode() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.getAWTComposite, java.awt.AlphaComposite.getRule, java.lang.InternalError.<init>
        // Доступ к полям: com.sun.prism.CompositeMode.CLEAR, com.sun.prism.CompositeMode.SRC, com.sun.prism.CompositeMode.SRC_OVER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCompositeMode(com.sun.prism.CompositeMode arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.getAWTComposite, com.sun.prism.CompositeMode.ordinal, java.awt.AlphaComposite.derive, java.lang.InternalError.<init>, java.awt.Graphics2D.setComposite
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics$1.$SwitchMap$com$sun$prism$CompositeMode, com.sun.prism.j2d.J2DPrismGraphics.g2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.paint.Paint getPaint() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.paint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPaint(com.sun.prism.paint.Paint arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.toJ2DPaint, java.awt.Graphics2D.setPaint
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.paint, com.sun.prism.j2d.J2DPrismGraphics.paintWasProportional, com.sun.prism.j2d.J2DPrismGraphics.g2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.BasicStroke getStroke() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setStroke(com.sun.prism.BasicStroke arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.toJ2DStroke, java.awt.Graphics2D.setStroke
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.stroke, com.sun.prism.j2d.J2DPrismGraphics.g2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.BaseTransform getTransformNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void translate(float arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.translate, java.awt.Graphics2D.translate
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.transform, com.sun.prism.j2d.J2DPrismGraphics.g2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scale(float arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.scale, java.awt.Graphics2D.scale
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.transform, com.sun.prism.j2d.J2DPrismGraphics.g2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.is2D, com.sun.javafx.geom.transform.Affine2D.concatenate, com.sun.prism.j2d.J2DPrismGraphics.tmpJ2DTransform, com.sun.prism.j2d.J2DPrismGraphics.setTransformG2D
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.setTransform, com.sun.prism.j2d.J2DPrismGraphics.tmpJ2DTransform, com.sun.prism.j2d.J2DPrismGraphics.setTransformG2D
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.prism.j2d.J2DPrismGraphics.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.setTransform, com.sun.prism.j2d.J2DPrismGraphics.tmpJ2DTransform, com.sun.prism.j2d.J2DPrismGraphics.setTransformG2D
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.clear
        // Доступ к полям: com.sun.prism.paint.Color.TRANSPARENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear(com.sun.prism.paint.Color arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.getRenderTarget, com.sun.prism.paint.Color.isOpaque, com.sun.prism.RenderTarget.setOpaque, com.sun.prism.j2d.J2DPrismGraphics.toJ2DColor, com.sun.prism.j2d.J2DPrismGraphics.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void clear(java.awt.Color arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.awt.Graphics2D.create, java.awt.Graphics2D.setTransform, java.awt.Graphics2D.setComposite, java.awt.Graphics2D.setColor, com.sun.prism.j2d.J2DPresentable.getContentWidth
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.g2d, com.sun.prism.j2d.J2DPrismGraphics.J2D_IDENTITY, java.awt.AlphaComposite.Src, com.sun.prism.j2d.J2DPrismGraphics.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearQuad(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: java.awt.Graphics2D.setComposite, com.sun.prism.j2d.J2DPrismGraphics.tmpQuad, java.awt.Graphics2D.fill
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.g2d, java.awt.AlphaComposite.Clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void fill(java.awt.Shape arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.toJ2DPaint, java.awt.Graphics2D.setPaint, java.awt.Shape.getBounds2D, com.sun.prism.paint.Paint.getType, com.sun.prism.paint.ImagePattern.getPatternTransformNoClone и другие...
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.paintWasProportional, com.sun.prism.j2d.J2DPrismGraphics.nodeBounds, com.sun.prism.j2d.J2DPrismGraphics.g2d, com.sun.prism.j2d.J2DPrismGraphics.paint, com.sun.prism.paint.Paint$Type.IMAGE_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fill(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.tmpShape, com.sun.prism.j2d.J2DPrismGraphics.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillRect(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.tmpRect, com.sun.prism.j2d.J2DPrismGraphics.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.tmpRRect, com.sun.prism.j2d.J2DPrismGraphics.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillEllipse(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.tmpEllipse, com.sun.prism.j2d.J2DPrismGraphics.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillQuad(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.tmpQuad, com.sun.prism.j2d.J2DPrismGraphics.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void draw(java.awt.Shape arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.toJ2DPaint, java.awt.Graphics2D.setPaint, java.awt.Shape.getBounds2D, java.awt.Graphics2D.draw
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.paintWasProportional, com.sun.prism.j2d.J2DPrismGraphics.nodeBounds, com.sun.prism.j2d.J2DPrismGraphics.g2d, com.sun.prism.j2d.J2DPrismGraphics.paint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void draw(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.tmpShape, com.sun.prism.j2d.J2DPrismGraphics.draw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawLine(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.tmpLine, com.sun.prism.j2d.J2DPrismGraphics.draw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawRect(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.tmpRect, com.sun.prism.j2d.J2DPrismGraphics.draw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.tmpRRect, com.sun.prism.j2d.J2DPrismGraphics.draw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawEllipse(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.tmpEllipse, com.sun.prism.j2d.J2DPrismGraphics.draw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setNodeBounds(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.geom.RectBounds.getMinX, com.sun.javafx.geom.RectBounds.getMinY, com.sun.javafx.geom.RectBounds.getWidth, com.sun.javafx.geom.RectBounds.getHeight, java.awt.geom.Rectangle2D$Float.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.nodeBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void drawString(com.sun.javafx.scene.text.GlyphList arg0, int arg1, int arg2, com.sun.javafx.font.FontStrike arg3, float arg4, float arg5) {
        // Байткод инструкций: 79
        // Числовые константы: 16777215
        // Вызовы методов: com.sun.javafx.scene.text.GlyphList.getGlyphCode, com.sun.prism.j2d.J2DPrismGraphics.toJ2DFont, java.awt.Graphics2D.getFontRenderContext, java.awt.Font.createGlyphVector, java.awt.geom.Point2D$Float.<init> и другие...
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.g2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawString(com.sun.javafx.scene.text.GlyphList arg0, com.sun.javafx.font.FontStrike arg1, float arg2, float arg3, com.sun.prism.paint.Color arg4, int arg5, int arg6) {
        // Байткод инструкций: 261
        // Вызовы методов: com.sun.javafx.scene.text.GlyphList.getGlyphCount, java.awt.Graphics2D.setRenderingHint, com.sun.javafx.font.FontStrike.getAAMode, com.sun.javafx.font.FontStrike.getMetrics, com.sun.javafx.font.Metrics.getAscent и другие...
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.g2d, java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_OFF, java.awt.RenderingHints.KEY_TEXT_ANTIALIASING, java.awt.RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setTransformG2D(java.awt.geom.AffineTransform arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.awt.Graphics2D.setTransform
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.g2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void captureTransform(java.awt.Graphics2D arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawMappedTextureRaw(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12) {
        // Байткод инструкций: 82
        // Вызовы методов: com.sun.prism.j2d.J2DTexture.getBufferedImage, com.sun.prism.j2d.J2DPrismGraphics.setTransformG2D, java.awt.geom.AffineTransform.setTransform, java.awt.geom.AffineTransform.invert, java.awt.Graphics2D.translate и другие...
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.J2D_IDENTITY, com.sun.prism.j2d.J2DPrismGraphics.tmpAT, com.sun.prism.j2d.J2DPrismGraphics.g2d, com.sun.prism.j2d.J2DPrismGraphics.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.prism.j2d.J2DTexture.getBufferedImage, java.awt.Graphics2D.drawImage
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.g2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.prism.j2d.J2DTexture.getBufferedImage, java.awt.Graphics2D.drawImage
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.g2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture3SliceH(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12) {
        // Байткод инструкций: 45
        // Числовые константы: 0.1
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.drawTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture3SliceV(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12) {
        // Байткод инструкций: 45
        // Числовые константы: 0.1
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.drawTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture9Slice(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16) {
        // Байткод инструкций: 122
        // Числовые константы: 0.1, 0.1
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.drawTexture и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTextureRaw(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.prism.Texture.getContentWidth, com.sun.prism.Texture.getContentHeight, com.sun.prism.j2d.J2DPrismGraphics.drawTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTextureVO(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10) {
        // Байткод инструкций: 104
        // Вызовы методов: java.awt.Graphics2D.getPaint, java.awt.Graphics2D.getComposite, java.awt.Color.<init>, java.awt.GradientPaint.<init>, java.awt.Graphics2D.setPaint и другие...
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.g2d, java.awt.AlphaComposite.Src, java.awt.AlphaComposite.SrcIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawPixelsMasked(com.sun.prism.RTTexture arg0, com.sun.prism.RTTexture arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.doDrawMaskTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void maskInterpolatePixels(com.sun.prism.RTTexture arg0, com.sun.prism.RTTexture arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.doDrawMaskTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doDrawMaskTexture(com.sun.prism.j2d.J2DRTTexture arg0, com.sun.prism.j2d.J2DRTTexture arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, boolean arg10) {
        // Байткод инструкций: 701
        // Вызовы методов: com.sun.prism.j2d.J2DRTTexture.getContentWidth, com.sun.prism.j2d.J2DRTTexture.getContentHeight, com.sun.prism.j2d.J2DRTTexture.getPixels, com.sun.prism.j2d.J2DPresentable.getBackBuffer, java.awt.image.BufferedImage.getRaster и другие...
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.clipRect, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean canReadBack() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.RTTexture readBack(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.prism.j2d.J2DPresentable.getReadbackBuffer, com.sun.prism.j2d.J2DRTTexture.createAWTGraphics2D, java.awt.Graphics2D.setComposite, com.sun.prism.j2d.J2DPresentable.getBackBuffer, java.awt.Graphics2D.drawImage
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.target, java.awt.AlphaComposite.Src, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void releaseReadBackBuffer(com.sun.prism.RTTexture arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.sg.prism.NGCamera getCameraNoClone() {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPerspectiveTransform(com.sun.javafx.geom.transform.GeneralTransform3D arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDepthBuffer() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDepthTest() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAlphaTestShader() {
        // Байткод инструкций: 10
        // Строковые константы: "J2D pipe doesn't support shade..."
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, com.sun.prism.impl.PrismSettings.forceAlphaTestShader, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAntialiasedShape(boolean arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.awt.Graphics2D.setRenderingHint
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.antialiasedShape, com.sun.prism.j2d.J2DPrismGraphics.g2d, java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON, java.awt.RenderingHints.VALUE_ANTIALIAS_OFF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAntialiasedShape() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.antialiasedShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void scale(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransform3D(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 40
        // Строковые константы: "3D transforms not supported."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, com.sun.prism.j2d.J2DPrismGraphics.setTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCamera(com.sun.javafx.sg.prism.NGCamera arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDepthBuffer(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDepthTest(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sync() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void translate(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCulling(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.cull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCulling() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.cull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setClipRectIndex(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.clipRectIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getClipRectIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.clipRectIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setHasPreCullingBits(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.hasPreCullingBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasPreCullingBits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.hasPreCullingBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setRenderRoot(com.sun.javafx.sg.prism.NodePath arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.renderRoot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.sg.prism.NodePath getRenderRoot() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.renderRoot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setState3D(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isState3D() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setup3DRendering() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixelScaleFactors(float arg0, float arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.pixelScaleX, com.sun.prism.j2d.J2DPrismGraphics.pixelScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getPixelScaleFactorX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.pixelScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPixelScaleFactorY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics.pixelScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void blit(com.sun.prism.RTTexture arg0, com.sun.prism.RTTexture arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLights(com.sun.javafx.sg.prism.NGLightBase[] arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.sg.prism.NGLightBase[] getLights() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
