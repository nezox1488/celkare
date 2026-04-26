package com.sun.prism.sw;

// Декомпилировано с демаппингом из: com/sun/prism/sw/SWContext.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class SWContext {

    // ========== ПОЛЯ ==========
    private final com.sun.prism.ResourceFactory factory;
    private final com.sun.prism.sw.SWContext$ShapeRenderer shapeRenderer;
    private java.lang.ref.SoftReference readBackBufferRef;
    private java.lang.ref.SoftReference imagePaintTextureRef;

    // ========== МЕТОДЫ ==========

    SWContext(com.sun.prism.ResourceFactory arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.impl.PrismSettings$RasterizerType.ordinal, com.sun.prism.sw.SWContext$DMarlinShapeRenderer.<init>
        // Доступ к полям: com.sun.prism.sw.SWContext.factory, com.sun.prism.sw.SWContext$1.$SwitchMap$com$sun$prism$impl$PrismSettings$RasterizerType, com.sun.prism.impl.PrismSettings.rasterizerSpec, com.sun.prism.sw.SWContext.shapeRenderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void renderShape(com.sun.pisces.PiscesRenderer arg0, com.sun.javafx.geom.Shape arg1, com.sun.prism.BasicStroke arg2, com.sun.javafx.geom.transform.BaseTransform arg3, com.sun.javafx.geom.Rectangle arg4, boolean arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.sw.SWContext$ShapeRenderer.renderShape
        // Доступ к полям: com.sun.prism.sw.SWContext.shapeRenderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.prism.sw.SWRTTexture initRBBuffer(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.prism.ResourceFactory.createRTTexture, java.lang.ref.SoftReference.<init>
        // Доступ к полям: com.sun.prism.sw.SWContext.factory, com.sun.prism.Texture$WrapMode.CLAMP_NOT_NEEDED, com.sun.prism.sw.SWContext.readBackBufferRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void disposeRBBuffer() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.ref.SoftReference.clear
        // Доступ к полям: com.sun.prism.sw.SWContext.readBackBufferRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.sw.SWRTTexture validateRBBuffer(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.prism.sw.SWContext.initRBBuffer, java.lang.ref.SoftReference.get, com.sun.prism.sw.SWRTTexture.getPhysicalWidth, com.sun.prism.sw.SWRTTexture.getPhysicalHeight, com.sun.prism.sw.SWContext.disposeRBBuffer
        // Доступ к полям: com.sun.prism.sw.SWContext.readBackBufferRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.prism.sw.SWArgbPreTexture initImagePaintTexture(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.prism.ResourceFactory.createTexture, java.lang.ref.SoftReference.<init>
        // Доступ к полям: com.sun.prism.sw.SWContext.factory, com.sun.prism.PixelFormat.INT_ARGB_PRE, com.sun.prism.Texture$Usage.DEFAULT, com.sun.prism.Texture$WrapMode.REPEAT, com.sun.prism.sw.SWContext.imagePaintTextureRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void disposeImagePaintTexture() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.ref.SoftReference.clear
        // Доступ к полям: com.sun.prism.sw.SWContext.imagePaintTextureRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.sw.SWArgbPreTexture validateImagePaintTexture(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.prism.sw.SWContext.initImagePaintTexture, java.lang.ref.SoftReference.get, com.sun.prism.sw.SWArgbPreTexture.getPhysicalWidth, com.sun.prism.sw.SWArgbPreTexture.getPhysicalHeight, com.sun.prism.sw.SWContext.disposeImagePaintTexture
        // Доступ к полям: com.sun.prism.sw.SWContext.imagePaintTextureRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void dispose() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.sw.SWContext.disposeRBBuffer, com.sun.prism.sw.SWContext.disposeImagePaintTexture, com.sun.prism.sw.SWContext$ShapeRenderer.dispose
        // Доступ к полям: com.sun.prism.sw.SWContext.shapeRenderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
