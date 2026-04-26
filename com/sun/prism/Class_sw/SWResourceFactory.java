package com.sun.prism.sw;

// Декомпилировано с демаппингом из: com/sun/prism/sw/SWResourceFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class SWResourceFactory extends com.sun.prism.impl.BaseResourceFactory implements com.sun.prism.ResourceFactory {

    // ========== ПОЛЯ ==========
    private static final java.util.Map clampTexCache;
    private static final java.util.Map repeatTexCache;
    private static final java.util.Map mipmapTexCache;
    private static final com.sun.prism.shape.ShapeRep theRep;
    private static final com.sun.prism.shape.ShapeRep rectRep;
    private com.sun.glass.ui.Screen screen;
    private final com.sun.prism.sw.SWContext context;

    // ========== МЕТОДЫ ==========

    public SWResourceFactory(com.sun.glass.ui.Screen arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.<init>, com.sun.prism.sw.SWContext.<init>
        // Доступ к полям: com.sun.prism.sw.SWResourceFactory.clampTexCache, com.sun.prism.sw.SWResourceFactory.repeatTexCache, com.sun.prism.sw.SWResourceFactory.mipmapTexCache, com.sun.prism.sw.SWResourceFactory.screen, com.sun.prism.sw.SWResourceFactory.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.impl.TextureResourcePool getTextureResourcePool() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.sw.SWTexturePool.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.Screen getScreen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWResourceFactory.screen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.prism.sw.SWContext getContext() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWResourceFactory.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void dispose() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.sw.SWContext.dispose
        // Доступ к полям: com.sun.prism.sw.SWResourceFactory.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.shape.ShapeRep createArcRep() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.sw.SWResourceFactory.theRep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.shape.ShapeRep createEllipseRep() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.sw.SWResourceFactory.theRep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.shape.ShapeRep createRoundRectRep() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.sw.SWResourceFactory.rectRep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.shape.ShapeRep createPathRep() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.sw.SWResourceFactory.theRep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Presentable createPresentable(com.sun.prism.PresentableState arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "+ SWRF.createPresentable()"
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.sw.SWPresentable.<init>
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getRTTWidth(int arg0, com.sun.prism.Texture$WrapMode arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRTTHeight(int arg0, com.sun.prism.Texture$WrapMode arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isCompatibleTexture(com.sun.prism.Texture arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.RTTexture createRTTexture(int arg0, int arg1, com.sun.prism.Texture$WrapMode arg2, boolean arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.sw.SWResourceFactory.createRTTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.RTTexture createRTTexture(int arg0, int arg1, com.sun.prism.Texture$WrapMode arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.prism.sw.SWTexturePool.estimateRTTextureSize, com.sun.prism.sw.SWTexturePool.prepareForAllocation, com.sun.prism.sw.SWRTTexture.<init>
        // Доступ к полям: com.sun.prism.sw.SWTexturePool.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaximumTextureSize() {
        // Байткод инструкций: 2
        // Числовые константы: 2147483647
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isFormatSupported(com.sun.prism.PixelFormat arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.PixelFormat.ordinal
        // Доступ к полям: com.sun.prism.sw.SWResourceFactory$1.$SwitchMap$com$sun$prism$PixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean canClampToZero() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.Texture createTexture(com.sun.prism.MediaFrame arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.MediaFrame.getWidth, com.sun.prism.MediaFrame.getHeight, com.sun.prism.sw.SWArgbPreTexture.<init>
        // Доступ к полям: com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture createTexture(com.sun.prism.PixelFormat arg0, com.sun.prism.Texture$Usage arg1, com.sun.prism.Texture$WrapMode arg2, int arg3, int arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.prism.sw.SWTexturePool.estimateTextureSize, com.sun.prism.sw.SWTexturePool.prepareForAllocation, com.sun.prism.sw.SWTexture.create
        // Доступ к полям: com.sun.prism.sw.SWTexturePool.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture createTexture(com.sun.prism.PixelFormat arg0, com.sun.prism.Texture$Usage arg1, com.sun.prism.Texture$WrapMode arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.sw.SWResourceFactory.createTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.PhongMaterial createPhongMaterial() {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.MeshView createMeshView(com.sun.prism.Mesh arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Mesh createMesh() {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
