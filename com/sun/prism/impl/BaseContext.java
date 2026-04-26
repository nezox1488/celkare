package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/BaseContext.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class BaseContext {

    // ========== ПОЛЯ ==========
    private final com.sun.glass.ui.Screen screen;
    private final com.sun.prism.ResourceFactory factory;
    private final com.sun.prism.impl.VertexBuffer vertexBuffer;
    private boolean disposed;
    private static final int MIN_MASK_DIM = 1024;
    private com.sun.prism.Texture maskTex;
    private java.nio.ByteBuffer maskBuffer;
    private java.nio.ByteBuffer clearBuffer;
    private int curMaskRow;
    private int nextMaskRow;
    private int curMaskCol;
    private int highMaskCol;
    private com.sun.prism.Texture paintTex;
    private int[] paintPixels;
    private java.nio.ByteBuffer paintBuffer;
    private com.sun.prism.Texture rectTex;
    private int rectTexMax;
    private com.sun.prism.Texture wrapRectTex;
    private com.sun.prism.Texture ovalTex;
    private final com.sun.javafx.geom.transform.GeneralTransform3D perspectiveTransform;
    private final java.util.Map greyGlyphCaches;
    private final java.util.Map lcdGlyphCaches;

    // ========== МЕТОДЫ ==========

    protected BaseContext(com.sun.glass.ui.Screen arg0, com.sun.prism.ResourceFactory arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.transform.GeneralTransform3D.<init>, java.util.HashMap.<init>, com.sun.prism.impl.VertexBuffer.<init>
        // Доступ к полям: com.sun.prism.impl.BaseContext.disposed, com.sun.prism.impl.BaseContext.perspectiveTransform, com.sun.prism.impl.BaseContext.greyGlyphCaches, com.sun.prism.impl.BaseContext.lcdGlyphCaches, com.sun.prism.impl.BaseContext.screen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setDeviceParametersFor2D() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setDeviceParametersFor3D() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.Screen getAssociatedScreen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseContext.screen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.ResourceFactory getResourceFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseContext.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.impl.VertexBuffer getVertexBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseContext.vertexBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void flushVertexBuffer() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.impl.BaseContext.checkDisposed, com.sun.prism.impl.VertexBuffer.flush
        // Доступ к полям: com.sun.prism.impl.BaseContext.vertexBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void flushMask() {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.prism.Texture.lock, com.sun.prism.Texture.getPixelFormat, com.sun.prism.Texture.getContentWidth, com.sun.prism.Texture.update, com.sun.prism.Texture.unlock
        // Доступ к полям: com.sun.prism.impl.BaseContext.curMaskRow, com.sun.prism.impl.BaseContext.curMaskCol, com.sun.prism.impl.BaseContext.maskTex, com.sun.prism.impl.BaseContext.maskBuffer, com.sun.prism.impl.BaseContext.highMaskCol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawQuads(float[] arg0, byte[] arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.impl.BaseContext.flushMask, com.sun.prism.impl.BaseContext.renderQuads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.javafx.geom.transform.GeneralTransform3D getPerspectiveTransformNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseContext.perspectiveTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setPerspectiveTransform(com.sun.javafx.geom.transform.GeneralTransform3D arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.transform.GeneralTransform3D.setIdentity, com.sun.javafx.geom.transform.GeneralTransform3D.set
        // Доступ к полям: com.sun.prism.impl.BaseContext.perspectiveTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void renderQuads(float[] arg0, byte[] arg1, int arg2);

    public void setRenderTarget(com.sun.prism.impl.BaseGraphics arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.getRenderTarget, com.sun.prism.impl.BaseGraphics.getCameraNoClone, com.sun.prism.impl.BaseGraphics.isDepthTest, com.sun.prism.impl.BaseGraphics.isDepthBuffer, com.sun.prism.impl.BaseGraphics.isState3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void releaseRenderTarget() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void setRenderTarget(com.sun.prism.RenderTarget arg0, com.sun.javafx.sg.prism.NGCamera arg1, boolean arg2, boolean arg3);

    public abstract void validateClearOp(com.sun.prism.impl.BaseGraphics arg0);

    public abstract void validatePaintOp(com.sun.prism.impl.BaseGraphics arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.prism.Texture arg2, float arg3, float arg4, float arg5, float arg6);

    public abstract void validateTextureOp(com.sun.prism.impl.BaseGraphics arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.prism.Texture arg2, com.sun.prism.PixelFormat arg3);

    public void clearGlyphCaches() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.impl.BaseContext.clearCaches
        // Доступ к полям: com.sun.prism.impl.BaseContext.greyGlyphCaches, com.sun.prism.impl.BaseContext.lcdGlyphCaches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearCaches(java.util.Map arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.font.FontStrike.clearDesc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.sun.prism.RTTexture getLCDBuffer();

    public com.sun.prism.impl.GlyphCache getGlyphCache(com.sun.javafx.font.FontStrike arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.font.FontStrike.getAAMode, com.sun.prism.impl.BaseContext.getGlyphCache
        // Доступ к полям: com.sun.prism.impl.BaseContext.lcdGlyphCaches, com.sun.prism.impl.BaseContext.greyGlyphCaches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSuperShaderEnabled() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.sun.prism.impl.GlyphCache getGlyphCache(com.sun.javafx.font.FontStrike arg0, java.util.Map arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.prism.impl.BaseContext.checkDisposed, java.util.Map.get, com.sun.prism.impl.GlyphCache.<init>, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture validateMaskTexture(com.sun.prism.impl.shape.MaskData arg0, boolean arg1) {
        // Байткод инструкций: 140
        // Вызовы методов: com.sun.prism.impl.BaseContext.checkDisposed, com.sun.prism.impl.shape.MaskData.getWidth, com.sun.prism.impl.shape.MaskData.getHeight, com.sun.prism.Texture.lock, com.sun.prism.Texture.isSurfaceLost и другие...
        // Доступ к полям: com.sun.prism.impl.BaseContext.maskTex, com.sun.prism.impl.BaseContext.maskBuffer, com.sun.prism.Texture$WrapMode.CLAMP_NOT_NEEDED, com.sun.prism.impl.BaseContext.clearBuffer, com.sun.prism.impl.BaseContext.highMaskCol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void updateMaskTexture(com.sun.prism.impl.shape.MaskData arg0, com.sun.javafx.geom.RectBounds arg1, boolean arg2) {
        // Байткод инструкций: 255
        // Вызовы методов: com.sun.prism.impl.BaseContext.checkDisposed, com.sun.prism.Texture.assertLocked, com.sun.prism.impl.shape.MaskData.getWidth, com.sun.prism.impl.shape.MaskData.getHeight, com.sun.prism.Texture.getContentWidth и другие...
        // Доступ к полям: com.sun.prism.impl.BaseContext.maskTex, com.sun.prism.impl.BaseContext.curMaskCol, com.sun.prism.impl.BaseContext.nextMaskRow, com.sun.prism.impl.BaseContext.curMaskRow, com.sun.prism.impl.BaseContext.clearBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRectTextureMaxSize() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.prism.impl.BaseContext.checkDisposed, com.sun.prism.impl.BaseContext.createRectTexture
        // Доступ к полям: com.sun.prism.impl.BaseContext.rectTex, com.sun.prism.impl.BaseContext.rectTexMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.prism.Texture getRectTexture() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.prism.impl.BaseContext.checkDisposed, com.sun.prism.impl.BaseContext.createRectTexture, com.sun.prism.Texture.lock
        // Доступ к полям: com.sun.prism.impl.BaseContext.rectTex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void createRectTexture() {
        // Байткод инструкций: 155
        // Вызовы методов: com.sun.prism.impl.BaseContext.checkDisposed, com.sun.prism.impl.BaseContext.getResourceFactory, com.sun.prism.ResourceFactory.getMaximumTextureSize, java.io.PrintStream.println, com.sun.prism.ResourceFactory.createMaskTexture и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.primTextureSize, com.sun.prism.impl.BaseContext.rectTexMax, com.sun.prism.impl.PrismSettings.verbose, java.lang.System.out, com.sun.prism.Texture$WrapMode.CLAMP_NOT_NEEDED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.Texture getWrapRectTexture() {
        // Байткод инструкций: 100
        // Вызовы методов: com.sun.prism.impl.BaseContext.checkDisposed, com.sun.prism.impl.BaseContext.getResourceFactory, com.sun.prism.ResourceFactory.createMaskTexture, com.sun.prism.Texture.contentsUseful, com.sun.prism.Texture.makePermanent и другие...
        // Доступ к полям: com.sun.prism.impl.BaseContext.wrapRectTex, com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE, com.sun.prism.impl.PrismSettings.verbose, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture getOvalTexture() {
        // Байткод инструкций: 305
        // Числовые константы: 0.0625, 0.5, 0.25, 4.0, 0.125
        // Вызовы методов: com.sun.prism.impl.BaseContext.checkDisposed, com.sun.prism.impl.BaseContext.getRectTextureMaxSize, java.lang.Math.sqrt, java.lang.Math.round, com.sun.prism.impl.BaseContext.getResourceFactory и другие...
        // Доступ к полям: com.sun.prism.impl.BaseContext.ovalTex, com.sun.prism.Texture$WrapMode.CLAMP_NOT_NEEDED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture getGradientTexture(com.sun.prism.paint.Gradient arg0, com.sun.javafx.geom.transform.BaseTransform arg1, int arg2, int arg3, com.sun.prism.impl.shape.MaskData arg4, float arg5, float arg6, float arg7, float arg8) {
        // Байткод инструкций: 265
        // Вызовы методов: com.sun.prism.impl.BaseContext.checkDisposed, java.nio.ByteBuffer.capacity, java.nio.ByteBuffer.wrap, com.sun.prism.Texture.lock, com.sun.prism.Texture.isSurfaceLost и другие...
        // Доступ к полям: com.sun.prism.impl.BaseContext.paintBuffer, com.sun.prism.impl.BaseContext.paintPixels, com.sun.prism.impl.BaseContext.paintTex, com.sun.prism.PixelFormat.BYTE_BGRA_PRE, com.sun.prism.Texture$Usage.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void dispose() {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.prism.impl.BaseContext.clearGlyphCaches, com.sun.prism.impl.GlyphCache.disposeForContext, com.sun.prism.Texture.dispose и другие...
        // Доступ к полям: com.sun.prism.impl.BaseContext.maskTex, com.sun.prism.impl.BaseContext.paintTex, com.sun.prism.impl.BaseContext.rectTex, com.sun.prism.impl.BaseContext.wrapRectTex, com.sun.prism.impl.BaseContext.ovalTex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isDisposed() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseContext.disposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean checkDisposed() {
        // Байткод инструкций: 19
        // Строковые константы: "attempt to use resource after ..."
        // Вызовы методов: com.sun.prism.impl.BaseContext.isDisposed, java.lang.IllegalStateException.<init>, java.lang.RuntimeException.printStackTrace
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
