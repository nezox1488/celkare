package com.sun.prism.impl.ps;

// Декомпилировано с демаппингом из: com/sun/prism/impl/ps/BaseShaderContext.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class BaseShaderContext extends com.sun.prism.impl.BaseContext {

    // ========== ПОЛЯ ==========
    private static final int CHECK_SHADER = 1;
    private static final int CHECK_TRANSFORM = 2;
    private static final int CHECK_CLIP = 4;
    private static final int CHECK_COMPOSITE = 8;
    private static final int CHECK_PAINT_OP_MASK = 15;
    private static final int CHECK_TEXTURE_OP_MASK = 15;
    private static final int CHECK_CLEAR_OP_MASK = 4;
    private static final int NUM_STOCK_SHADER_SLOTS;
    private final com.sun.prism.ps.Shader[] stockShaders;
    private final com.sun.prism.ps.Shader[] stockATShaders;
    private final com.sun.prism.ps.Shader[] specialShaders;
    private final com.sun.prism.ps.Shader[] specialATShaders;
    private com.sun.prism.ps.Shader externalShader;
    private com.sun.prism.RTTexture lcdBuffer;
    private final com.sun.prism.ps.ShaderFactory factory;
    private com.sun.prism.impl.ps.BaseShaderContext$State state;

    // ========== МЕТОДЫ ==========

    protected BaseShaderContext(com.sun.glass.ui.Screen arg0, com.sun.prism.ps.ShaderFactory arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.prism.impl.BaseContext.<init>, com.sun.prism.impl.ps.BaseShaderContext$SpecialShaderType.values, com.sun.prism.impl.ps.BaseShaderContext.init
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.NUM_STOCK_SHADER_SLOTS, com.sun.prism.impl.ps.BaseShaderContext.stockShaders, com.sun.prism.impl.ps.BaseShaderContext.stockATShaders, com.sun.prism.impl.ps.BaseShaderContext.specialShaders, com.sun.prism.impl.ps.BaseShaderContext.specialATShaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void init() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.prism.ps.Shader.isValid, com.sun.prism.ps.Shader.dispose
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.state, com.sun.prism.impl.ps.BaseShaderContext.externalShader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setPerspectiveTransform(com.sun.javafx.geom.transform.GeneralTransform3D arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.impl.BaseContext.setPerspectiveTransform
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.state, com.sun.prism.impl.ps.BaseShaderContext$State.isXformValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void resetLastClip(com.sun.prism.impl.ps.BaseShaderContext$State arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext$State.lastClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract com.sun.prism.impl.ps.BaseShaderContext$State updateRenderTarget(com.sun.prism.RenderTarget arg0, com.sun.javafx.sg.prism.NGCamera arg1, boolean arg2);

    protected abstract void updateTexture(int arg0, com.sun.prism.Texture arg1);

    protected abstract void updateShaderTransform(com.sun.prism.ps.Shader arg0, com.sun.javafx.geom.transform.BaseTransform arg1);

    protected abstract void updateWorldTransform(com.sun.javafx.geom.transform.BaseTransform arg0);

    protected abstract void updateClipRect(com.sun.javafx.geom.Rectangle arg0);

    protected abstract void updateCompositeMode(com.sun.prism.CompositeMode arg0);

    private static int getStockShaderIndex(com.sun.prism.impl.ps.BaseShaderContext$MaskType arg0, com.sun.prism.paint.Paint arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.prism.paint.Paint.getType, com.sun.prism.paint.Paint$Type.ordinal, com.sun.prism.paint.Paint$Type.isGradient, com.sun.prism.paint.Gradient.getSpreadMethod, com.sun.prism.impl.ps.BaseShaderContext$MaskType.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.sun.prism.ps.Shader getPaintShader(boolean arg0, com.sun.prism.impl.ps.BaseShaderContext$MaskType arg1, com.sun.prism.paint.Paint arg2) {
        // Байткод инструкций: 96
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.impl.ps.BaseShaderContext.getStockShaderIndex, com.sun.prism.ps.Shader.isValid, com.sun.prism.ps.Shader.dispose, com.sun.prism.impl.ps.BaseShaderContext$MaskType.getName и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.stockATShaders, com.sun.prism.impl.ps.BaseShaderContext.stockShaders, com.sun.prism.impl.ps.BaseShaderContext.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updatePaintShader(com.sun.prism.impl.ps.BaseShaderGraphics arg0, com.sun.prism.ps.Shader arg1, com.sun.prism.impl.ps.BaseShaderContext$MaskType arg2, com.sun.prism.paint.Paint arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 78
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.paint.Paint.getType, com.sun.prism.impl.ps.BaseShaderContext$MaskType.isNewPaintStyle, com.sun.prism.paint.Paint.isProportional, com.sun.prism.paint.Paint$Type.ordinal и другие...
        // Доступ к полям: com.sun.prism.paint.Paint$Type.COLOR, com.sun.prism.impl.ps.BaseShaderContext$1.$SwitchMap$com$sun$prism$paint$Paint$Type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.prism.ps.Shader getSpecialShader(com.sun.prism.impl.BaseGraphics arg0, com.sun.prism.impl.ps.BaseShaderContext$SpecialShaderType arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.impl.BaseGraphics.isAlphaTestShader, com.sun.prism.impl.ps.BaseShaderContext$SpecialShaderType.ordinal, com.sun.prism.ps.Shader.isValid, com.sun.prism.ps.Shader.dispose и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.specialATShaders, com.sun.prism.impl.ps.BaseShaderContext.specialShaders, com.sun.prism.impl.ps.BaseShaderContext.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSuperShaderEnabled() {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.impl.ps.BaseShaderContext$SpecialShaderType.ordinal
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.state, com.sun.prism.impl.ps.BaseShaderContext$State.lastShader, com.sun.prism.impl.ps.BaseShaderContext.specialATShaders, com.sun.prism.impl.ps.BaseShaderContext$SpecialShaderType.SUPER, com.sun.prism.impl.ps.BaseShaderContext.specialShaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void updatePerVertexColor(com.sun.prism.paint.Paint arg0, float arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.paint.Paint.getType, com.sun.prism.impl.ps.BaseShaderContext.getVertexBuffer, com.sun.prism.impl.VertexBuffer.setPerVertexColor
        // Доступ к полям: com.sun.prism.paint.Paint$Type.COLOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void validateClearOp(com.sun.prism.impl.BaseGraphics arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void validatePaintOp(com.sun.prism.impl.BaseGraphics arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.prism.Texture arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.validatePaintOp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.ps.Shader validatePaintOp(com.sun.prism.impl.ps.BaseShaderGraphics arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.prism.impl.ps.BaseShaderContext$MaskType arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.validatePaintOp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.prism.ps.Shader validatePaintOp(com.sun.prism.impl.ps.BaseShaderGraphics arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.prism.impl.ps.BaseShaderContext$MaskType arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12) {
        // Байткод инструкций: 81
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.impl.ps.BaseShaderContext.flushVertexBuffer, com.sun.prism.impl.ps.BaseShaderContext.validatePaintOp и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.state, com.sun.prism.impl.ps.BaseShaderContext$State.lastConst1, com.sun.prism.impl.ps.BaseShaderContext$State.lastConst2, com.sun.prism.impl.ps.BaseShaderContext$State.lastConst3, com.sun.prism.impl.ps.BaseShaderContext$State.lastConst4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.prism.ps.Shader validatePaintOp(com.sun.prism.impl.ps.BaseShaderGraphics arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.prism.impl.ps.BaseShaderContext$MaskType arg2, com.sun.prism.Texture arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13) {
        // Байткод инструкций: 75
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.flushVertexBuffer, com.sun.prism.impl.ps.BaseShaderContext.validatePaintOp и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.state, com.sun.prism.impl.ps.BaseShaderContext$State.lastConst1, com.sun.prism.impl.ps.BaseShaderContext$State.lastConst2, com.sun.prism.impl.ps.BaseShaderContext$State.lastConst3, com.sun.prism.impl.ps.BaseShaderContext$State.lastConst4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.prism.ps.Shader validatePaintOp(com.sun.prism.impl.ps.BaseShaderGraphics arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.prism.Texture arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.validatePaintOp
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext$MaskType.TEXTURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.prism.ps.Shader validatePaintOp(com.sun.prism.impl.ps.BaseShaderGraphics arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.prism.impl.ps.BaseShaderContext$MaskType arg2, com.sun.prism.Texture arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 161
        // Строковые константы: "maskType must be non-null"
        // Вызовы методов: java.lang.InternalError.<init>, com.sun.prism.impl.ps.BaseShaderGraphics.getPaint, com.sun.prism.paint.Paint.getType, com.sun.prism.paint.Paint$Type.isGradient, com.sun.prism.impl.ps.BaseShaderContext.flushVertexBuffer и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.externalShader, com.sun.prism.paint.Paint$Type.IMAGE_PATTERN, com.sun.prism.Texture$WrapMode.REPEAT, com.sun.prism.impl.ps.BaseShaderContext.factory, com.sun.prism.impl.ps.BaseShaderContext$SpecialShaderType.SUPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void validateTextureOp(com.sun.prism.impl.BaseGraphics arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.prism.Texture arg2, com.sun.prism.PixelFormat arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.validateTextureOp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.ps.Shader validateLCDOp(com.sun.prism.impl.ps.BaseShaderGraphics arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.prism.Texture arg2, com.sun.prism.Texture arg3, boolean arg4, com.sun.prism.paint.Paint arg5) {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.impl.ps.BaseShaderContext.getSpecialShader, com.sun.prism.impl.ps.BaseShaderContext.checkState, com.sun.prism.impl.ps.BaseShaderContext.setTexture, com.sun.prism.impl.ps.BaseShaderGraphics.getExtraAlpha
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext$SpecialShaderType.TEXTURE_First_LCD, com.sun.prism.impl.ps.BaseShaderContext$SpecialShaderType.TEXTURE_SECOND_LCD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.prism.ps.Shader validateTextureOp(com.sun.prism.impl.ps.BaseShaderGraphics arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.prism.Texture[] arg2, com.sun.prism.PixelFormat arg3) {
        // Байткод инструкций: 73
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.impl.ps.BaseShaderContext.getSpecialShader, com.sun.prism.impl.ps.BaseShaderContext.checkState, java.lang.Math.min, java.lang.Math.max и другие...
        // Доступ к полям: com.sun.prism.PixelFormat.MULTI_YCbCr_420, com.sun.prism.impl.ps.BaseShaderContext.externalShader, com.sun.prism.impl.ps.BaseShaderContext$SpecialShaderType.TEXTURE_YV12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.prism.ps.Shader validateTextureOp(com.sun.prism.impl.ps.BaseShaderGraphics arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.prism.Texture arg2, com.sun.prism.Texture arg3, com.sun.prism.PixelFormat arg4) {
        // Байткод инструкций: 76
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.PixelFormat.ordinal, com.sun.prism.ps.ShaderFactory.isSuperShaderAllowed, com.sun.prism.ps.ShaderFactory.getRegionTexture, com.sun.prism.impl.ps.BaseShaderContext.getSpecialShader и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.externalShader, com.sun.prism.impl.ps.BaseShaderContext$1.$SwitchMap$com$sun$prism$PixelFormat, com.sun.prism.impl.ps.BaseShaderContext.factory, com.sun.prism.impl.ps.BaseShaderContext$SpecialShaderType.SUPER, com.sun.prism.impl.ps.BaseShaderContext$SpecialShaderType.TEXTURE_RGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.prism.ps.Shader validateMaskTextureOp(com.sun.prism.impl.ps.BaseShaderGraphics arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.prism.Texture arg2, com.sun.prism.Texture arg3, com.sun.prism.PixelFormat arg4) {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.PixelFormat.ordinal, com.sun.prism.impl.ps.BaseShaderContext.getSpecialShader, java.lang.InternalError.<init>, com.sun.prism.impl.ps.BaseShaderContext.checkState и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.externalShader, com.sun.prism.impl.ps.BaseShaderContext$1.$SwitchMap$com$sun$prism$PixelFormat, com.sun.prism.impl.ps.BaseShaderContext$SpecialShaderType.TEXTURE_MASK_RGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setExternalShader(com.sun.prism.impl.ps.BaseShaderGraphics arg0, com.sun.prism.ps.Shader arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.impl.ps.BaseShaderContext.flushVertexBuffer, com.sun.prism.ps.Shader.enable
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.externalShader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkState(com.sun.prism.impl.ps.BaseShaderGraphics arg0, int arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.prism.ps.Shader arg3) {
        // Байткод инструкций: 110
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.impl.ps.BaseShaderContext.setRenderTarget, com.sun.prism.impl.ps.BaseShaderContext.flushVertexBuffer, com.sun.prism.ps.Shader.enable, com.sun.javafx.geom.transform.BaseTransform.equals и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.state, com.sun.prism.impl.ps.BaseShaderContext$State.lastShader, com.sun.prism.impl.ps.BaseShaderContext$State.isXformValid, com.sun.prism.impl.ps.BaseShaderContext$State.lastTransform, com.sun.prism.impl.ps.BaseShaderContext$State.lastClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setTexture(int arg0, com.sun.prism.Texture arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.Texture.assertLocked, com.sun.prism.impl.ps.BaseShaderContext.flushVertexBuffer, com.sun.prism.impl.ps.BaseShaderContext.updateTexture
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.state, com.sun.prism.impl.ps.BaseShaderContext$State.lastTextures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initLCDBuffer(int arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.ps.ShaderFactory.createRTTexture, com.sun.prism.RTTexture.makePermanent
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.factory, com.sun.prism.Texture$WrapMode.CLAMP_NOT_NEEDED, com.sun.prism.impl.ps.BaseShaderContext.lcdBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void disposeLCDBuffer() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.RTTexture.dispose
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.lcdBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.RTTexture getLCDBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.lcdBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void validateLCDBuffer(com.sun.prism.RenderTarget arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.RTTexture.getPhysicalWidth, com.sun.prism.RenderTarget.getPhysicalWidth, com.sun.prism.RTTexture.getPhysicalHeight, com.sun.prism.RenderTarget.getPhysicalHeight
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.lcdBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void blit(com.sun.prism.RTTexture arg0, com.sun.prism.RTTexture arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9);

    protected void setRenderTarget(com.sun.prism.RenderTarget arg0, com.sun.javafx.sg.prism.NGCamera arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 134
        // Числовые константы: NaN, NaN, NaN, NaN, NaN и еще 1
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.checkDisposed, com.sun.prism.Texture.assertLocked, com.sun.prism.impl.ps.BaseShaderContext.flushVertexBuffer, com.sun.prism.impl.ps.BaseShaderContext.updateRenderTarget, com.sun.prism.impl.ps.BaseShaderContext.setDeviceParametersFor3D и другие...
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.state, com.sun.prism.impl.ps.BaseShaderContext$State.lastState3D, com.sun.prism.impl.ps.BaseShaderContext$State.lastRenderTarget, com.sun.prism.impl.ps.BaseShaderContext$State.lastCamera, com.sun.prism.impl.ps.BaseShaderContext$State.lastDepthTest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void releaseRenderTarget() {
        // Байткод инструкций: 26
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.state, com.sun.prism.impl.ps.BaseShaderContext$State.lastRenderTarget, com.sun.prism.impl.ps.BaseShaderContext$State.lastTextures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void disposeShaders(com.sun.prism.ps.Shader[] arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.prism.ps.Shader.dispose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.disposeShaders, com.sun.prism.ps.Shader.dispose, com.sun.prism.impl.ps.BaseShaderContext.disposeLCDBuffer, com.sun.prism.impl.ps.BaseShaderContext.releaseRenderTarget, com.sun.prism.impl.BaseContext.dispose
        // Доступ к полям: com.sun.prism.impl.ps.BaseShaderContext.stockShaders, com.sun.prism.impl.ps.BaseShaderContext.stockATShaders, com.sun.prism.impl.ps.BaseShaderContext.specialShaders, com.sun.prism.impl.ps.BaseShaderContext.specialATShaders, com.sun.prism.impl.ps.BaseShaderContext.externalShader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
