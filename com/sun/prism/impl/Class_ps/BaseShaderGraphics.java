package com.sun.prism.impl.ps;

// Декомпилировано с демаппингом из: com/sun/prism/impl/ps/BaseShaderGraphics.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class BaseShaderGraphics extends com.sun.prism.impl.BaseGraphics implements com.sun.prism.ps.ShaderGraphics, com.sun.prism.ReadbackGraphics, com.sun.prism.MaskTextureGraphics {

    // ========== ПОЛЯ ==========
    private static com.sun.javafx.geom.transform.Affine2D TEMP_TX2D;
    private static com.sun.javafx.geom.transform.Affine3D TEMP_TX3D;
    private final com.sun.prism.impl.ps.BaseShaderContext context;
    private com.sun.prism.ps.Shader externalShader;
    private boolean isComplexPaint;
    private com.sun.javafx.sg.prism.NGLightBase[] lights;
    private static com.sun.javafx.geom.RectBounds TMP_BOUNDS;
    private static final float FRINGE_FACTOR;
    private static final double SQRT_2;
    private boolean lcdSampleInvalid;

    // ========== МЕТОДЫ ==========

    protected BaseShaderGraphics(com.sun.prism.impl.ps.BaseShaderContext arg0, com.sun.prism.RenderTarget arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.<init>
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.lights, com.sun.prism.impl.ps.BaseShaderGraphics.lcdSampleInvalid, com.sun.prism.impl.ps.BaseShaderGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.impl.ps.BaseShaderContext getContext() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isComplexPaint() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.isComplexPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void getPaintShaderTransform(com.sun.javafx.geom.transform.Affine3D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderGraphics.getTransformNoClone, com.sun.javafx.geom.transform.Affine3D.setTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.ps.Shader getExternalShader() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.externalShader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setExternalShader(com.sun.prism.ps.Shader arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.setExternalShader
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.externalShader, com.sun.prism.impl.ps.BaseShaderGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPaint(com.sun.prism.paint.Paint arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.prism.paint.Paint.getType, com.sun.prism.paint.Paint$Type.isGradient, com.sun.prism.paint.Gradient.getNumStops, com.sun.prism.impl.BaseGraphics.setPaint
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.isComplexPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLights(com.sun.javafx.sg.prism.NGLightBase[] arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.lights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.javafx.sg.prism.NGLightBase[] getLights() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.lights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void drawTexture(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderGraphics.drawMultiTexture, com.sun.prism.impl.BaseGraphics.drawTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture3SliceH(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12) {
        // Байткод инструкций: 57
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.drawTexture3SliceH, com.sun.prism.impl.ps.BaseShaderGraphics.drawMultiTexture и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture3SliceV(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12) {
        // Байткод инструкций: 57
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.drawTexture3SliceV, com.sun.prism.impl.ps.BaseShaderGraphics.drawMultiTexture и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTexture9Slice(com.sun.prism.Texture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16) {
        // Байткод инструкций: 127
        // Вызовы методов: com.sun.prism.impl.BaseGraphics.drawTexture9Slice, com.sun.prism.impl.ps.BaseShaderGraphics.drawMultiTexture и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static float calculateScaleFactor(float arg0, float arg1) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected void drawMultiTexture(com.sun.prism.MultiTexture arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8) {
        // Байткод инструкций: 202
        // Строковые константы: "lumaAlphaScale", "cbCrScale"
        // Числовые константы: 2.0, 2.0
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderGraphics.getTransformNoClone, com.sun.prism.MultiTexture.getTextures, com.sun.prism.MultiTexture.getPixelFormat, com.sun.prism.impl.ps.BaseShaderContext.validateTextureOp, com.sun.prism.MultiTexture.getContentWidth и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.isSimpleTranslate, com.sun.prism.impl.ps.BaseShaderGraphics.IDENT, com.sun.prism.impl.ps.BaseShaderGraphics.transX, com.sun.prism.impl.ps.BaseShaderGraphics.transY, com.sun.prism.impl.ps.BaseShaderGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawTextureRaw2(com.sun.prism.Texture arg0, com.sun.prism.Texture arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13) {
        // Байткод инструкций: 57
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderGraphics.getTransformNoClone, com.sun.prism.impl.ps.BaseShaderContext.validateTextureOp, com.sun.prism.impl.ps.BaseShaderContext.getVertexBuffer, com.sun.prism.impl.VertexBuffer.addQuad и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.isSimpleTranslate, com.sun.prism.impl.ps.BaseShaderGraphics.IDENT, com.sun.prism.impl.ps.BaseShaderGraphics.transX, com.sun.prism.impl.ps.BaseShaderGraphics.transY, com.sun.prism.impl.ps.BaseShaderGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawMappedTextureRaw2(com.sun.prism.Texture arg0, com.sun.prism.Texture arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16, float arg17, float arg18, float arg19, float arg20, float arg21) {
        // Байткод инструкций: 65
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderGraphics.getTransformNoClone, com.sun.prism.impl.ps.BaseShaderContext.validateTextureOp, com.sun.prism.impl.ps.BaseShaderContext.getVertexBuffer, com.sun.prism.impl.VertexBuffer.addMappedQuad и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.isSimpleTranslate, com.sun.prism.impl.ps.BaseShaderGraphics.IDENT, com.sun.prism.impl.ps.BaseShaderGraphics.transX, com.sun.prism.impl.ps.BaseShaderGraphics.transY, com.sun.prism.impl.ps.BaseShaderGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawPixelsMasked(com.sun.prism.RTTexture arg0, com.sun.prism.RTTexture arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        // Байткод инструкций: 115
        // Вызовы методов: com.sun.prism.RTTexture.getPhysicalWidth, com.sun.prism.RTTexture.getPhysicalHeight, com.sun.prism.impl.ps.BaseShaderContext.validateMaskTextureOp, com.sun.prism.impl.ps.BaseShaderContext.getVertexBuffer, com.sun.prism.impl.VertexBuffer.addQuad и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.context, com.sun.prism.impl.ps.BaseShaderGraphics.IDENT, com.sun.prism.PixelFormat.INT_ARGB_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void maskInterpolatePixels(com.sun.prism.RTTexture arg0, com.sun.prism.RTTexture arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        // Байткод инструкций: 144
        // Вызовы методов: com.sun.prism.RTTexture.getPhysicalWidth, com.sun.prism.RTTexture.getPhysicalHeight, com.sun.prism.impl.ps.BaseShaderGraphics.getCompositeMode, com.sun.prism.impl.ps.BaseShaderGraphics.setCompositeMode, com.sun.prism.impl.ps.BaseShaderContext.validateTextureOp и другие...
        // Доступ к полям: com.sun.prism.CompositeMode.DST_OUT, com.sun.prism.impl.ps.BaseShaderGraphics.context, com.sun.prism.impl.ps.BaseShaderGraphics.IDENT, com.sun.prism.PixelFormat.INT_ARGB_PRE, com.sun.prism.CompositeMode.ADD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderWithComplexPaint(com.sun.javafx.geom.Shape arg0, com.sun.prism.BasicStroke arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 117
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.flushVertexBuffer, com.sun.prism.impl.ps.BaseShaderGraphics.getTransformNoClone, com.sun.prism.impl.ps.BaseShaderGraphics.getFinalClipNoClone, com.sun.prism.impl.ps.BaseShaderGraphics.isAntialiasedShape, com.sun.prism.impl.shape.ShapeUtil.rasterizeShape и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.context, com.sun.prism.impl.ps.BaseShaderGraphics.paint, com.sun.prism.impl.ps.BaseShaderGraphics.TEMP_TX2D, com.sun.prism.impl.ps.BaseShaderGraphics.IDENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void renderShape(com.sun.javafx.geom.Shape arg0, com.sun.prism.BasicStroke arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 127
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderGraphics.renderWithComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.getTransformNoClone, com.sun.prism.impl.ps.BaseShaderGraphics.getFinalClipNoClone, com.sun.prism.impl.ps.BaseShaderGraphics.isAntialiasedShape, com.sun.prism.impl.shape.ShapeUtil.rasterizeShape и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.isComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.context, com.sun.prism.impl.PrismSettings.primTextureSize, com.sun.prism.impl.ps.BaseShaderGraphics.IDENT, com.sun.prism.impl.ps.BaseShaderContext$MaskType.ALPHA_TEXTURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static float getStrokeExpansionFactor(com.sun.prism.BasicStroke arg0) {
        // Байткод инструкций: 15
        // Числовые константы: 0.5
        // Вызовы методов: com.sun.prism.BasicStroke.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private com.sun.javafx.geom.transform.BaseTransform extract3Dremainder(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.is2D, com.sun.javafx.geom.transform.Affine3D.setTransform, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMyx, com.sun.javafx.geom.transform.BaseTransform.getMxy
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.IDENT, com.sun.prism.impl.ps.BaseShaderGraphics.TEMP_TX3D, com.sun.prism.impl.ps.BaseShaderGraphics.TEMP_TX2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void renderGeneralRoundedRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, com.sun.prism.impl.ps.BaseShaderContext$MaskType arg6, com.sun.prism.BasicStroke arg7) {
        // Байткод инструкций: 224
        // Вызовы методов: com.sun.prism.BasicStroke.getLineWidth, com.sun.prism.impl.ps.BaseShaderGraphics.getStrokeExpansionFactor, com.sun.prism.BasicStroke.getLineJoin, com.sun.prism.impl.ps.BaseShaderContext$MaskType.getFillType, com.sun.prism.impl.ps.BaseShaderGraphics.getTransformNoClone и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext$MaskType.DRAW_ROUNDRECT, com.sun.prism.impl.ps.BaseShaderGraphics.isSimpleTranslate, com.sun.prism.impl.ps.BaseShaderGraphics.transX, com.sun.prism.impl.ps.BaseShaderGraphics.transY, com.sun.prism.impl.ps.BaseShaderGraphics.IDENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderGeneralRoundedPgram(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, com.sun.javafx.geom.transform.BaseTransform arg10, com.sun.prism.impl.ps.BaseShaderContext$MaskType arg11, float arg12, float arg13, float arg14, float arg15) {
        // Байткод инструкций: 679
        // Строковые константы: "oinvarcradii", "iinvarcradii", "idim" и еще 1
        // Числовые константы: 0.5, 0.5, 0.5, 0.5, 0.5 и еще 7
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderGraphics.len, java.lang.Math.signum, com.sun.prism.impl.ps.BaseShaderContext.validatePaintOp, com.sun.prism.ps.Shader.setConstant, java.lang.Math.abs и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.FRINGE_FACTOR, com.sun.prism.impl.ps.BaseShaderContext$MaskType.DRAW_ROUNDRECT, com.sun.prism.impl.ps.BaseShaderContext$MaskType.FILL_ROUNDRECT, com.sun.prism.impl.ps.BaseShaderContext$MaskType.DRAW_PGRAM, com.sun.prism.impl.ps.BaseShaderContext$MaskType.FILL_PGRAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.transform.AffineBase getPaintTextureTx(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.prism.ps.Shader arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.prism.paint.Paint.getType, com.sun.prism.paint.Paint$Type.ordinal, com.sun.prism.impl.ps.PaintHelper.getLinearGradientTx, com.sun.prism.impl.ps.PaintHelper.getRadialGradientTx, com.sun.prism.impl.ps.PaintHelper.getImagePatternTx и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics$1.$SwitchMap$com$sun$prism$paint$Paint$Type, com.sun.prism.impl.ps.BaseShaderGraphics.paint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean fillPrimRect(float arg0, float arg1, float arg2, float arg3, com.sun.prism.Texture arg4, com.sun.prism.Texture arg5, float arg6, float arg7, float arg8, float arg9) {
        // Байткод инструкций: 1075
        // Строковые константы: "Not a 2d transform!", "Not a 2d transform!"
        // Числовые константы: 0.5, 0.5, 0.5, 0.5, 0.001953125 и еще 9
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderGraphics.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyx и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.context, com.sun.prism.impl.ps.BaseShaderGraphics.IDENT, com.sun.prism.impl.ps.BaseShaderContext$MaskType.ALPHA_TEXTURE, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean drawPrimRect(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 696
        // Строковые константы: "innerOffset", "Not a 2d transform!", "innerOffset"
        // Числовые константы: 0.5, 0.5, 0.5, 0.5, 0.5 и еще 5
        // Вызовы методов: com.sun.prism.BasicStroke.getLineWidth, com.sun.prism.impl.ps.BaseShaderGraphics.getStrokeExpansionFactor, com.sun.prism.impl.ps.BaseShaderGraphics.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.stroke, com.sun.prism.impl.ps.BaseShaderGraphics.context, com.sun.prism.impl.ps.BaseShaderGraphics.IDENT, com.sun.prism.impl.ps.BaseShaderContext$MaskType.ALPHA_TEXTURE_DIFF, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean drawPrimDiagonal(float arg0, float arg1, float arg2, float arg3, float arg4, int arg5, float arg6, float arg7, float arg8, float arg9) {
        // Байткод инструкций: 1003
        // Строковые константы: "Not a 2d transform!"
        // Числовые константы: 0.5, 0.5, 0.5, 0.5, 0.5 и еще 25
        // Вызовы методов: com.sun.prism.BasicStroke.getType, com.sun.prism.impl.ps.BaseShaderGraphics.len, com.sun.prism.impl.ps.BaseShaderGraphics.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.stroke, com.sun.prism.impl.ps.BaseShaderGraphics.IDENT, java.lang.System.out, com.sun.prism.impl.ps.BaseShaderGraphics.context, com.sun.prism.impl.ps.BaseShaderContext$MaskType.ALPHA_TEXTURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void fillRect(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 89
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderGraphics.isAntialiasedShape, com.sun.prism.impl.ps.BaseShaderGraphics.fillQuad, com.sun.javafx.geom.RoundRectangle2D.setRoundRect, com.sun.prism.impl.ps.BaseShaderGraphics.renderWithComplexPaint, com.sun.prism.impl.ps.BaseShaderContext.getRectTexture и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.isComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.scratchRRect, com.sun.prism.impl.PrismSettings.primTextureSize, com.sun.prism.impl.ps.BaseShaderGraphics.context, com.sun.prism.impl.ps.BaseShaderContext$MaskType.FILL_PGRAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillEllipse(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 79
        // Вызовы методов: com.sun.javafx.geom.Ellipse2D.setFrame, com.sun.prism.impl.ps.BaseShaderGraphics.renderWithComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.isAntialiasedShape, com.sun.prism.impl.ps.BaseShaderGraphics.renderShape, com.sun.prism.impl.ps.BaseShaderContext.getOvalTexture и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.isComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.scratchEllipse, com.sun.prism.impl.PrismSettings.primTextureSize, com.sun.prism.impl.ps.BaseShaderGraphics.context, com.sun.prism.impl.ps.BaseShaderContext$MaskType.FILL_ELLIPSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.min, com.sun.javafx.geom.RoundRectangle2D.setRoundRect, com.sun.prism.impl.ps.BaseShaderGraphics.renderWithComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.isAntialiasedShape и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.isComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.scratchRRect, com.sun.prism.impl.ps.BaseShaderContext$MaskType.FILL_ROUNDRECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillQuad(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 189
        // Вызовы методов: com.sun.javafx.geom.RoundRectangle2D.setRoundRect, com.sun.prism.impl.ps.BaseShaderGraphics.renderWithComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.BaseTransform.getMxt и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.isComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.scratchRRect, com.sun.prism.impl.PrismSettings.primTextureSize, com.sun.prism.impl.ps.BaseShaderGraphics.IDENT, com.sun.prism.impl.ps.BaseShaderGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean canUseStrokeShader(com.sun.prism.BasicStroke arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.prism.BasicStroke.isDashed, com.sun.prism.BasicStroke.getType, com.sun.prism.BasicStroke.getLineJoin, com.sun.prism.BasicStroke.getMiterLimit
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.SQRT_2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void blit(com.sun.prism.RTTexture arg0, com.sun.prism.RTTexture arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.setRenderTarget, com.sun.prism.RTTexture.createGraphics, com.sun.prism.impl.ps.BaseShaderContext.blit
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawRect(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 127
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderGraphics.drawLine, com.sun.javafx.geom.RoundRectangle2D.setRoundRect, com.sun.prism.impl.ps.BaseShaderGraphics.renderWithComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.isAntialiasedShape, com.sun.prism.impl.ps.BaseShaderGraphics.renderShape и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.isComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.scratchRRect, com.sun.prism.impl.ps.BaseShaderGraphics.stroke, com.sun.prism.impl.PrismSettings.primTextureSize, com.sun.prism.impl.ps.BaseShaderContext$MaskType.DRAW_PGRAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean checkInnerCurvature(float arg0, float arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: com.sun.prism.BasicStroke.getLineWidth, com.sun.prism.impl.ps.BaseShaderGraphics.getStrokeExpansionFactor
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void drawEllipse(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.prism.BasicStroke.isDashed, com.sun.prism.impl.ps.BaseShaderGraphics.checkInnerCurvature, com.sun.prism.impl.ps.BaseShaderGraphics.isAntialiasedShape, com.sun.prism.impl.ps.BaseShaderGraphics.renderGeneralRoundedRect, com.sun.javafx.geom.Ellipse2D.setFrame и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.isComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.stroke, com.sun.prism.impl.ps.BaseShaderContext$MaskType.DRAW_ELLIPSE, com.sun.prism.impl.ps.BaseShaderGraphics.scratchEllipse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawRoundRect(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.min, com.sun.prism.BasicStroke.isDashed, com.sun.prism.impl.ps.BaseShaderGraphics.checkInnerCurvature, com.sun.prism.impl.ps.BaseShaderGraphics.isAntialiasedShape и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.isComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.stroke, com.sun.prism.impl.ps.BaseShaderContext$MaskType.DRAW_ROUNDRECT, com.sun.prism.impl.ps.BaseShaderGraphics.scratchRRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawLine(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 518
        // Числовые константы: 0.5
        // Вызовы методов: com.sun.prism.BasicStroke.getType, com.sun.javafx.geom.Line2D.setLine, com.sun.prism.impl.ps.BaseShaderGraphics.renderWithComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.isAntialiasedShape, com.sun.prism.impl.ps.BaseShaderGraphics.renderShape и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.stroke, com.sun.prism.impl.ps.BaseShaderGraphics.isComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.scratchLine, com.sun.prism.impl.PrismSettings.primTextureSize, com.sun.prism.impl.ps.BaseShaderGraphics.context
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

    public void setNodeBounds(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.nodeBounds, com.sun.prism.impl.ps.BaseShaderGraphics.lcdSampleInvalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initLCDSampleRT() {
        // Байткод инструкций: 123
        // Вызовы методов: com.sun.javafx.geom.RectBounds.<init>, com.sun.prism.impl.ps.BaseShaderGraphics.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.transform, com.sun.prism.impl.ps.BaseShaderGraphics.getClipRectNoClone, com.sun.javafx.geom.Rectangle.isEmpty и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.lcdSampleInvalid, com.sun.prism.impl.ps.BaseShaderGraphics.nodeBounds, com.sun.prism.impl.ps.BaseShaderGraphics.context, com.sun.prism.CompositeMode.SRC, com.sun.prism.impl.ps.BaseShaderGraphics.IDENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawString(com.sun.javafx.scene.text.GlyphList arg0, com.sun.javafx.font.FontStrike arg1, float arg2, float arg3, com.sun.prism.paint.Color arg4, int arg5, int arg6) {
        // Байткод инструкций: 398
        // Строковые константы: "gamma"
        // Числовые константы: 0.4
        // Вызовы методов: com.sun.prism.paint.Paint.getType, com.sun.prism.paint.Paint$Type.isImagePattern, com.sun.javafx.font.FontStrike.drawAsShapes, com.sun.javafx.geom.transform.BaseTransform.getTranslateInstance, com.sun.javafx.font.FontStrike.getOutline и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.isComplexPaint, com.sun.prism.impl.ps.BaseShaderGraphics.paint, com.sun.prism.paint.Paint$Type.COLOR, com.sun.prism.CompositeMode.SRC_OVER, com.sun.prism.impl.ps.BaseShaderGraphics.nodeBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void drawLCDBuffer(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.setRenderTarget, com.sun.prism.impl.ps.BaseShaderContext.getVertexBuffer, com.sun.prism.impl.VertexBuffer.addQuad
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean canReadBack() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderGraphics.getRenderTarget, com.sun.prism.ReadbackRenderTarget.getBackBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.RTTexture readBack(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderGraphics.getRenderTarget, com.sun.prism.impl.ps.BaseShaderContext.flushVertexBuffer, com.sun.prism.impl.ps.BaseShaderContext.validateLCDBuffer, com.sun.prism.impl.ps.BaseShaderContext.getLCDBuffer, com.sun.prism.ReadbackRenderTarget.getBackBuffer и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.context, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void releaseReadBackBuffer(com.sun.prism.RTTexture arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setup3DRendering() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.setRenderTarget
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Object lambda$static$0() {
        // Байткод инструкций: 3
        // Строковые константы: "prism.primshaderpad"
        // Вызовы методов: java.lang.System.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
