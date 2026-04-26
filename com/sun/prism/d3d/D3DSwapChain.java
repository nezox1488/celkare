package com.sun.prism.d3d;

// Декомпилировано с демаппингом из: com/sun/prism/d3d/D3DSwapChain.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class D3DSwapChain extends com.sun.prism.d3d.D3DResource implements com.sun.prism.d3d.D3DRenderTarget, com.sun.prism.Presentable, com.sun.prism.d3d.D3DContextSource {

    // ========== ПОЛЯ ==========
    private final com.sun.prism.d3d.D3DRTTexture texBackBuffer;
    private final float pixelScaleFactorX;
    private final float pixelScaleFactorY;

    // ========== МЕТОДЫ ==========

    D3DSwapChain(com.sun.prism.d3d.D3DContext arg0, long arg1, com.sun.prism.d3d.D3DRTTexture arg2, float arg3, float arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.d3d.D3DResource$D3DRecord.<init>, com.sun.prism.d3d.D3DResource.<init>
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.texBackBuffer, com.sun.prism.d3d.D3DSwapChain.pixelScaleFactorX, com.sun.prism.d3d.D3DSwapChain.pixelScaleFactorY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.d3d.D3DRTTexture.dispose, com.sun.prism.d3d.D3DResource.dispose
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.texBackBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean prepare(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: com.sun.prism.d3d.D3DSwapChain.getContext, com.sun.prism.d3d.D3DContext.flushVertexBuffer, com.sun.prism.d3d.D3DGraphics.create, com.sun.prism.d3d.D3DRTTexture.getContentWidth, com.sun.prism.d3d.D3DRTTexture.getContentHeight и другие...
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.texBackBuffer, com.sun.prism.CompositeMode.SRC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean present() {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.prism.d3d.D3DSwapChain.getContext, com.sun.prism.d3d.D3DContext.isDisposed, com.sun.prism.d3d.D3DContext.getContextHandle, com.sun.prism.d3d.D3DResource$D3DRecord.getResource, com.sun.prism.d3d.D3DSwapChain.nPresent
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.d3dResRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getResourceHandle() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.d3d.D3DResource$D3DRecord.getResource
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.d3dResRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getPhysicalWidth() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.d3d.D3DResource$D3DRecord.getResource, com.sun.prism.d3d.D3DResourceFactory.nGetTextureWidth
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.d3dResRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPhysicalHeight() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.d3d.D3DResource$D3DRecord.getResource, com.sun.prism.d3d.D3DResourceFactory.nGetTextureHeight
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.d3dResRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getContentWidth() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.d3d.D3DSwapChain.getPhysicalWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getContentHeight() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.d3d.D3DSwapChain.getPhysicalHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getContentX() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getContentY() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static native int nPresent(long arg0, long arg1);

    public com.sun.prism.d3d.D3DContext getContext() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.d3d.D3DResource$D3DRecord.getContext
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.d3dResRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean lockResources(com.sun.prism.PresentableState arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.sun.prism.PresentableState.getRenderWidth, com.sun.prism.d3d.D3DRTTexture.getContentWidth, com.sun.prism.PresentableState.getRenderHeight, com.sun.prism.d3d.D3DRTTexture.getContentHeight, com.sun.prism.PresentableState.getRenderScaleX
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.texBackBuffer, com.sun.prism.d3d.D3DSwapChain.pixelScaleFactorX, com.sun.prism.d3d.D3DSwapChain.pixelScaleFactorY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.Graphics createGraphics() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.prism.d3d.D3DSwapChain.getContext, com.sun.prism.d3d.D3DGraphics.create, com.sun.prism.Graphics.scale
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.texBackBuffer, com.sun.prism.d3d.D3DSwapChain.pixelScaleFactorX, com.sun.prism.d3d.D3DSwapChain.pixelScaleFactorY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.RTTexture getRTTBackBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.texBackBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.Screen getAssociatedScreen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.d3d.D3DSwapChain.getContext, com.sun.prism.d3d.D3DContext.getAssociatedScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getPixelScaleFactorX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.pixelScaleFactorX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPixelScaleFactorY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.pixelScaleFactorY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean isOpaque() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.d3d.D3DRTTexture.isOpaque
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.texBackBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setOpaque(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.d3d.D3DRTTexture.setOpaque
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.texBackBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isMSAA() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.d3d.D3DRTTexture.isMSAA
        // Доступ к полям: com.sun.prism.d3d.D3DSwapChain.texBackBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
