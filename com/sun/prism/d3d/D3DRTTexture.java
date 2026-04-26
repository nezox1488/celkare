package com.sun.prism.d3d;

// Декомпилировано с демаппингом из: com/sun/prism/d3d/D3DRTTexture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class D3DRTTexture extends com.sun.prism.d3d.D3DTexture implements com.sun.prism.d3d.D3DRenderTarget, com.sun.prism.RTTexture, com.sun.prism.ReadbackRenderTarget {

    // ========== ПОЛЯ ==========
    private boolean opaque;

    // ========== МЕТОДЫ ==========

    D3DRTTexture(com.sun.prism.d3d.D3DContext arg0, com.sun.prism.Texture$WrapMode arg1, long arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.prism.d3d.D3DTexture.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.INT_ARGB_PRE, com.sun.prism.d3d.D3DRTTexture.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    D3DRTTexture(com.sun.prism.d3d.D3DContext arg0, com.sun.prism.Texture$WrapMode arg1, long arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.prism.d3d.D3DTexture.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.INT_ARGB_PRE, com.sun.prism.d3d.D3DRTTexture.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.Texture getBackBuffer() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getResourceHandle() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.d3d.D3DTextureResource.getResource, com.sun.prism.d3d.D3DTextureData.getResource
        // Доступ к полям: com.sun.prism.d3d.D3DRTTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.sun.prism.Graphics createGraphics() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.d3d.D3DRTTexture.getContext, com.sun.prism.d3d.D3DGraphics.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int[] getPixels() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean readPixels(java.nio.Buffer arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 27
        // Строковые константы: "reading subtexture not yet sup..."
        // Вызовы методов: com.sun.prism.d3d.D3DRTTexture.getContentX, com.sun.prism.d3d.D3DRTTexture.getContentY, com.sun.prism.d3d.D3DRTTexture.getContentWidth, com.sun.prism.d3d.D3DRTTexture.getContentHeight, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean readPixels(java.nio.Buffer arg0) {
        // Байткод инструкций: 98
        // Вызовы методов: com.sun.prism.d3d.D3DRTTexture.getContext, com.sun.prism.d3d.D3DContext.isDisposed, com.sun.prism.d3d.D3DContext.flushVertexBuffer, com.sun.prism.d3d.D3DContext.getContextHandle, java.nio.ByteBuffer.hasArray и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.glass.ui.Screen getAssociatedScreen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.d3d.D3DRTTexture.getContext, com.sun.prism.d3d.D3DContext.getAssociatedScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void update(com.sun.prism.Image arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "update() not supported for RTT..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "update() not supported for RTT..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 5
        // Строковые константы: "update() not supported for RTT..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 5
        // Строковые константы: "update() not supported for RTT..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(java.nio.Buffer arg0, com.sun.prism.PixelFormat arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9) {
        // Байткод инструкций: 5
        // Строковые константы: "update() not supported for RTT..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setOpaque(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.d3d.D3DRTTexture.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpaque() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DRTTexture.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isVolatile() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.d3d.D3DRTTexture.getContext, com.sun.prism.d3d.D3DContext.isRTTVolatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isMSAA() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.d3d.D3DTextureResource.getResource, com.sun.prism.d3d.D3DTextureData.getSamples
        // Доступ к полям: com.sun.prism.d3d.D3DRTTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
