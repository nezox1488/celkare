package com.sun.prism.d3d;

// Декомпилировано с демаппингом из: com/sun/prism/d3d/D3DTexture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class D3DTexture extends com.sun.prism.impl.BaseTexture implements com.sun.prism.d3d.D3DContextSource {

    // ========== МЕТОДЫ ==========

    D3DTexture(com.sun.prism.d3d.D3DContext arg0, com.sun.prism.PixelFormat arg1, com.sun.prism.Texture$WrapMode arg2, long arg3, int arg4, int arg5, int arg6, int arg7, boolean arg8) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.prism.d3d.D3DTexture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    D3DTexture(com.sun.prism.d3d.D3DContext arg0, com.sun.prism.PixelFormat arg1, com.sun.prism.Texture$WrapMode arg2, long arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, boolean arg10, int arg11, boolean arg12) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.prism.d3d.D3DTextureData.<init>, com.sun.prism.d3d.D3DTextureResource.<init>, com.sun.prism.impl.BaseTexture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    D3DTexture(com.sun.prism.d3d.D3DTexture arg0, com.sun.prism.Texture$WrapMode arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.impl.BaseTexture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.prism.Texture createSharedTexture(com.sun.prism.Texture$WrapMode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.d3d.D3DTexture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getNativeSourceHandle() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.d3d.D3DTextureResource.getResource, com.sun.prism.d3d.D3DTextureData.getResource
        // Доступ к полям: com.sun.prism.d3d.D3DTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getNativeTextureObject() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.d3d.D3DTexture.getNativeSourceHandle, com.sun.prism.d3d.D3DResourceFactory.nGetNativeTextureObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.sun.prism.d3d.D3DContext getContext() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.d3d.D3DTextureResource.getResource, com.sun.prism.d3d.D3DTextureData.getContext
        // Доступ к полям: com.sun.prism.d3d.D3DTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void update(com.sun.prism.MediaFrame arg0, boolean arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: com.sun.prism.MediaFrame.getPixelFormat, java.lang.IllegalArgumentException.<init>, com.sun.prism.MediaFrame.holdFrame, com.sun.prism.MediaFrame.getBufferForPlane, com.sun.prism.d3d.D3DTexture.getContext и другие...
        // Доступ к полям: com.sun.prism.PixelFormat.MULTI_YCbCr_420, com.sun.prism.PixelFormat$DataType.INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(java.nio.Buffer arg0, com.sun.prism.PixelFormat arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9) {
        // Байткод инструкций: 236
        // Вызовы методов: com.sun.prism.d3d.D3DTexture.checkUpdateParams, com.sun.prism.d3d.D3DTexture.getContext, com.sun.prism.d3d.D3DContext.flushVertexBuffer, com.sun.prism.d3d.D3DTexture.getContentX, com.sun.prism.d3d.D3DTexture.getContentY и другие...
        // Доступ к полям: com.sun.prism.d3d.D3DTexture$1.$SwitchMap$com$sun$prism$Texture$WrapMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(java.nio.Buffer arg0, com.sun.prism.PixelFormat arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8) {
        // Байткод инструкций: 108
        // Вызовы методов: com.sun.prism.d3d.D3DTexture.getContext, com.sun.prism.PixelFormat.getDataType, java.nio.IntBuffer.hasArray, java.nio.IntBuffer.array, com.sun.prism.d3d.D3DContext.getContextHandle и другие...
        // Доступ к полям: com.sun.prism.PixelFormat$DataType.INT, com.sun.prism.PixelFormat$DataType.FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
