package com.sun.prism.sw;

// Декомпилировано с демаппингом из: com/sun/prism/sw/SWGraphics.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class SWGraphics implements com.sun.prism.ReadbackGraphics {

    // ========== ПОЛЯ ==========
    private static final com.sun.prism.BasicStroke DEFAULT_STROKE;
    private static final com.sun.prism.paint.Paint DEFAULT_PAINT;
    private final com.sun.pisces.PiscesRenderer field178;
    private final com.sun.prism.sw.SWContext context;
    private final com.sun.prism.sw.SWRTTexture target;
    private final com.sun.prism.sw.SWPaint swPaint;
    private final com.sun.javafx.geom.transform.BaseTransform field148;
    private com.sun.prism.CompositeMode compositeMode;
    private com.sun.javafx.geom.Rectangle clip;
    private final com.sun.javafx.geom.Rectangle finalClip;
    private com.sun.javafx.geom.RectBounds nodeBounds;
    private int clipRectIndex;
    private com.sun.prism.paint.Paint paint;
    private com.sun.prism.BasicStroke stroke;
    private com.sun.javafx.geom.Ellipse2D ellipse2d;
    private com.sun.javafx.geom.Line2D line2d;
    private com.sun.javafx.geom.RoundRectangle2D rect2d;
    private boolean antialiasedShape;
    private boolean hasPreCullingBits;
    private float pixelScaleX;
    private float pixelScaleY;
    private com.sun.javafx.sg.prism.NodePath renderRoot;

    // ========== МЕТОДЫ ==========

    public void setRenderRoot(com.sun.javafx.sg.prism.NodePath arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.sw.SWGraphics.renderRoot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.sg.prism.NodePath getRenderRoot() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWGraphics.renderRoot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public SWGraphics(com.sun.prism.sw.SWRTTexture arg0, com.sun.prism.sw.SWContext arg1, com.sun.pisces.PiscesRenderer arg2) {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.transform.Affine2D.<init>, com.sun.javafx.geom.Rectangle.<init>, com.sun.prism.sw.SWPaint.<init>, com.sun.prism.sw.SWGraphics.setClipRect и другие...
        // Доступ к полям: com.sun.prism.sw.SWGraphics.tx, com.sun.prism.CompositeMode.SRC_OVER, com.sun.prism.sw.SWGraphics.compositeMode, com.sun.prism.sw.SWGraphics.finalClip, com.sun.prism.sw.SWGraphics.DEFAULT_PAINT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.RenderTarget getRenderTarget() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWGraphics.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.sw.SWResourceFactory getResourceFactory() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.sw.SWRTTexture.getResourceFactory
        // Доступ к полям: com.sun.prism.sw.SWGraphics.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.Screen getAssociatedScreen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.sw.SWRTTexture.getAssociatedScreen
        // Доступ к полям: com.sun.prism.sw.SWGraphics.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sync() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.BaseTransform getTransformNoClone() {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.PrintStream.println, com.sun.javafx.geom.transform.BaseTransform.setTransform
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.restoreTransform, java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.sw.SWGraphics.tx, com.sun.prism.impl.PrismSettings.debug, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransform3D(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 40
        // Строковые константы: "3D transforms not supported."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, com.sun.prism.sw.SWGraphics.setTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.PrintStream.println, com.sun.javafx.geom.transform.BaseTransform.deriveWithConcatenation
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void translate(float arg0, float arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.PrintStream.println, com.sun.javafx.geom.transform.BaseTransform.deriveWithTranslation
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void translate(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "translate3D: unimp"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scale(float arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.PrintStream.println, com.sun.javafx.geom.transform.BaseTransform.deriveWithConcatenation
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scale(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "scale3D: unimp"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCamera(com.sun.javafx.sg.prism.NGCamera arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPerspectiveTransform(com.sun.javafx.geom.transform.GeneralTransform3D arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.sg.prism.NGCamera getCameraNoClone() {
        // Байткод инструкций: 5
        // Строковые константы: "getCameraNoClone: unimp"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDepthTest(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDepthTest() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDepthBuffer(boolean arg0) {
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

    public boolean isAlphaTestShader() {
        // Байткод инструкций: 10
        // Строковые константы: "SW pipe doesn't support shader..."
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, com.sun.prism.impl.PrismSettings.forceAlphaTestShader, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAntialiasedShape(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.sw.SWGraphics.antialiasedShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAntialiasedShape() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWGraphics.antialiasedShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.Rectangle getClipRect() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.Rectangle.<init>
        // Доступ к полям: com.sun.prism.sw.SWGraphics.clip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getClipRectNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWGraphics.clip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.RectBounds getFinalClipNoClone() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.geom.Rectangle.toRectBounds
        // Доступ к полям: com.sun.prism.sw.SWGraphics.finalClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setClipRect(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 53
        // Строковые константы: "+ PR.resetClip"
        // Вызовы методов: com.sun.prism.sw.SWRTTexture.getDimensions, com.sun.javafx.geom.Rectangle.setBounds, java.io.PrintStream.println, com.sun.javafx.geom.Rectangle.intersectWith, com.sun.javafx.geom.Rectangle.<init> и другие...
        // Доступ к полям: com.sun.prism.sw.SWGraphics.finalClip, com.sun.prism.sw.SWGraphics.target, com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.clip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHasPreCullingBits(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.sw.SWGraphics.hasPreCullingBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasPreCullingBits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWGraphics.hasPreCullingBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getClipRectIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWGraphics.clipRectIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setClipRectIndex(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.clipRectIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getExtraAlpha() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.sw.SWPaint.getCompositeAlpha
        // Доступ к полям: com.sun.prism.sw.SWGraphics.swPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setExtraAlpha(float arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.sw.SWPaint.setCompositeAlpha
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.swPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.paint.Paint getPaint() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWGraphics.paint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPaint(com.sun.prism.paint.Paint arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.sw.SWGraphics.paint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.BasicStroke getStroke() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWGraphics.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setStroke(com.sun.prism.BasicStroke arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.sw.SWGraphics.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.CompositeMode getCompositeMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWGraphics.compositeMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCompositeMode(com.sun.prism.CompositeMode arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "PR.setCompositeRule - CLEAR", "PR.setCompositeRule - SRC", "PR.setCompositeRule - SRC_OVER"
        // Вызовы методов: com.sun.prism.CompositeMode.ordinal, java.io.PrintStream.println, java.lang.InternalError.<init>, com.sun.pisces.PiscesRenderer.setCompositeRule
        // Доступ к полям: com.sun.prism.sw.SWGraphics.compositeMode, com.sun.prism.sw.SWGraphics$1.$SwitchMap$com$sun$prism$CompositeMode, com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.pr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setNodeBounds(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.nodeBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.sw.SWGraphics.clear
        // Доступ к полям: com.sun.prism.paint.Color.TRANSPARENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear(com.sun.prism.paint.Color arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.sw.SWPaint.setColor, com.sun.prism.sw.SWRTTexture.getPhysicalWidth, com.sun.prism.sw.SWRTTexture.getPhysicalHeight, com.sun.pisces.PiscesRenderer.clearRect
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.swPaint, com.sun.prism.sw.SWGraphics.pr, com.sun.prism.sw.SWGraphics.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearQuad(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.prism.sw.SWGraphics.setCompositeMode, com.sun.prism.sw.SWGraphics.setPaint, com.sun.prism.sw.SWGraphics.fillQuad
        // Доступ к полям: com.sun.prism.sw.SWGraphics.compositeMode, com.sun.prism.sw.SWGraphics.paint, com.sun.prism.CompositeMode.SRC, com.sun.prism.paint.Color.TRANSPARENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fill(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "+ fill(Shape)"
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.sw.SWGraphics.paintShape
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillQuad(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 23
        // Строковые константы: "+ SWG.fillQuad"
        // Вызовы методов: java.io.PrintStream.println, java.lang.Math.min, java.lang.Math.abs, com.sun.prism.sw.SWGraphics.fillRect
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillRect(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 321
        // Строковые константы: "+ SWG.fillRect, x: %f, y: %f, ...", "Alpha image is not supported a..."
        // Числовые константы: 255.0, 65536.0, 65536.0, 65536.0, 65536.0 и еще 4
        // Вызовы методов: java.lang.Float.valueOf, java.io.PrintStream.printf, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMyx, java.io.PrintStream.println и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.tx, com.sun.prism.sw.SWGraphics.target, com.sun.prism.sw.SWGraphics.finalClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 16
        // Строковые константы: "+ SWG.fillRoundRect"
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.sw.SWGraphics.paintRoundRect
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillEllipse(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 14
        // Строковые константы: "+ SWG.fillEllipse"
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.sw.SWGraphics.paintEllipse
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void draw(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "+ draw(Shape)"
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.sw.SWGraphics.paintShape
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.stroke, com.sun.prism.sw.SWGraphics.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void paintShape(com.sun.javafx.geom.Shape arg0, com.sun.prism.BasicStroke arg1, com.sun.javafx.geom.transform.BaseTransform arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.geom.Rectangle.isEmpty, java.io.PrintStream.println, com.sun.prism.sw.SWPaint.setPaintFromShape, com.sun.prism.sw.SWGraphics.paintShapePaintAlreadySet
        // Доступ к полям: com.sun.prism.sw.SWGraphics.finalClip, com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.swPaint, com.sun.prism.sw.SWGraphics.paint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void paintShapePaintAlreadySet(com.sun.javafx.geom.Shape arg0, com.sun.prism.BasicStroke arg1, com.sun.javafx.geom.transform.BaseTransform arg2) {
        // Байткод инструкций: 69
        // Вызовы методов: com.sun.javafx.geom.Rectangle.isEmpty, java.io.PrintStream.println, com.sun.prism.sw.SWRTTexture.getPhysicalWidth, com.sun.prism.sw.SWRTTexture.getPhysicalHeight, com.sun.prism.sw.SWRTTexture.getDimensions и другие...
        // Доступ к полям: com.sun.prism.sw.SWGraphics.finalClip, com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.target, com.sun.prism.sw.SWGraphics.compositeMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void paintRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, com.sun.prism.BasicStroke arg6) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.javafx.geom.RoundRectangle2D.<init>, com.sun.javafx.geom.RoundRectangle2D.setRoundRect, com.sun.prism.sw.SWGraphics.paintShape
        // Доступ к полям: com.sun.prism.sw.SWGraphics.rect2d, com.sun.prism.sw.SWGraphics.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void paintEllipse(float arg0, float arg1, float arg2, float arg3, com.sun.prism.BasicStroke arg4) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.geom.Ellipse2D.<init>, com.sun.javafx.geom.Ellipse2D.setFrame, com.sun.prism.sw.SWGraphics.paintShape
        // Доступ к полям: com.sun.prism.sw.SWGraphics.ellipse2d, com.sun.prism.sw.SWGraphics.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawLine(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 37
        // Строковые константы: "+ drawLine"
        // Вызовы методов: java.io.PrintStream.println, com.sun.javafx.geom.Line2D.<init>, com.sun.javafx.geom.Line2D.setLine, com.sun.prism.sw.SWGraphics.paintShape
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.line2d, com.sun.prism.sw.SWGraphics.stroke, com.sun.prism.sw.SWGraphics.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawRect(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 15
        // Строковые константы: "+ SWG.drawRect"
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.sw.SWGraphics.drawRoundRect
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 17
        // Строковые константы: "+ SWG.drawRoundRect"
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.sw.SWGraphics.paintRoundRect
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawEllipse(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 15
        // Строковые константы: "+ SWG.drawEllipse"
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.sw.SWGraphics.paintEllipse
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawString(com.sun.javafx.scene.text.GlyphList arg0, com.sun.javafx.font.FontStrike arg1, float arg2, float arg3, com.sun.prism.paint.Color arg4, int arg5, int arg6) {
        // Байткод инструкций: 223
        // Вызовы методов: com.sun.javafx.scene.text.GlyphList.getGlyphCount, java.io.PrintStream.println, com.sun.prism.paint.Paint.isProportional, com.sun.javafx.geom.RectBounds.getMinX, com.sun.javafx.geom.RectBounds.getMinY и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.paint, com.sun.prism.sw.SWGraphics.nodeBounds, com.sun.prism.sw.SWGraphics.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void drawGlyph(com.sun.javafx.font.FontStrike arg0, com.sun.javafx.scene.text.GlyphList arg1, int arg2, com.sun.javafx.geom.transform.BaseTransform arg3, boolean arg4, float arg5, float arg6) {
        // Байткод инструкций: 131
        // Числовые константы: 65535
        // Вызовы методов: com.sun.javafx.scene.text.GlyphList.getGlyphCode, com.sun.javafx.font.FontStrike.getGlyph, com.sun.javafx.font.Glyph.getGlyphCode, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.scene.text.GlyphList.getPosX и другие...
        // Доступ к полям: com.sun.prism.sw.SWGraphics.tx, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y, com.sun.prism.sw.SWGraphics.pr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 45
        // Строковые константы: "+ drawTexture1, x: %f, y: %f, ..."
        // Вызовы методов: java.lang.Float.valueOf, java.io.PrintStream.printf, com.sun.prism.sw.SWGraphics.drawTexture
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.prism.sw.SWGraphics.drawTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void drawTexture(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, int arg9, int arg10, int arg11, int arg12) {
        // Байткод инструкций: 42
        // Числовые константы: 255.0
        // Вызовы методов: com.sun.prism.sw.SWPaint.getCompositeAlpha, com.sun.pisces.PiscesRenderer.setColor, com.sun.prism.sw.SWGraphics.drawTexture
        // Доступ к полям: com.sun.prism.sw.SWGraphics.swPaint, com.sun.prism.sw.SWGraphics.pr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void drawTexture(com.sun.prism.Texture arg0, int arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, int arg10, int arg11, int arg12, int arg13) {
        // Байткод инструкций: 225
        // Строковые константы: "* drawTexture, DONE"
        // Числовые константы: 65536.0, 65536.0, 65536.0, 65536.0
        // Вызовы методов: com.sun.prism.Texture.getPhysicalWidth, com.sun.prism.Texture.getPhysicalHeight, com.sun.prism.Texture.getContentWidth, com.sun.prism.Texture.getContentHeight, java.io.PrintStream.println и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.target, com.sun.prism.sw.SWGraphics.finalClip, com.sun.prism.sw.SWGraphics.compositeMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture3SliceH(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12) {
        // Байткод инструкций: 46
        // Вызовы методов: com.sun.prism.sw.SWGraphics.drawTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture3SliceV(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12) {
        // Байткод инструкций: 46
        // Вызовы методов: com.sun.prism.sw.SWGraphics.drawTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture9Slice(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16) {
        // Байткод инструкций: 136
        // Вызовы методов: com.sun.prism.sw.SWGraphics.drawTexture и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTextureVO(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10) {
        // Байткод инструкций: 84
        // Строковые константы: "* drawTextureVO"
        // Числовые константы: 65536, 16777215, 255.0, 16777215, 255.0 и еще 2
        // Вызовы методов: java.io.PrintStream.println, com.sun.pisces.Transform6.<init>, com.sun.prism.sw.SWUtils.convertToPiscesTransform, com.sun.pisces.PiscesRenderer.setLinearGradient, com.sun.prism.sw.SWGraphics.drawTexture и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.tx, com.sun.prism.sw.SWGraphics.pr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTextureRaw(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8) {
        // Байткод инструкций: 44
        // Строковые константы: "+ drawTextureRaw"
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.Texture.getContentWidth, com.sun.prism.Texture.getContentHeight, com.sun.prism.sw.SWGraphics.drawTexture
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawMappedTextureRaw(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12) {
        // Байткод инструкций: 121
        // Строковые константы: "+ drawMappedTextureRaw"
        // Вызовы методов: java.io.PrintStream.println, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMyx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMyy и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.tx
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
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.prism.sw.SWRTTexture.getDimensions, java.io.PrintStream.println, java.lang.Math.max, com.sun.prism.sw.SWContext.validateRBBuffer, com.sun.javafx.geom.Rectangle.isEmpty и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWGraphics.target, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void releaseReadBackBuffer(com.sun.prism.RTTexture arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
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
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.sw.SWGraphics.pixelScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getPixelScaleFactorX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWGraphics.pixelScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPixelScaleFactorY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWGraphics.pixelScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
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

    public void blit(com.sun.prism.RTTexture arg0, com.sun.prism.RTTexture arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.prism.RTTexture.createGraphics, com.sun.prism.Graphics.drawTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.ResourceFactory getResourceFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWGraphics.getResourceFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
