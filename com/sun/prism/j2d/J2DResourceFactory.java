package com.sun.prism.j2d;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/J2DResourceFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class J2DResourceFactory extends com.sun.prism.impl.BaseResourceFactory {

    // ========== ПОЛЯ ==========
    private static final java.util.Map clampTexCache;
    private static final java.util.Map repeatTexCache;
    private static final java.util.Map mipmapTexCache;
    private com.sun.glass.ui.Screen screen;
    private static com.sun.prism.shape.ShapeRep theRep;

    // ========== МЕТОДЫ ==========

    J2DResourceFactory(com.sun.glass.ui.Screen arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DResourceFactory.clampTexCache, com.sun.prism.j2d.J2DResourceFactory.repeatTexCache, com.sun.prism.j2d.J2DResourceFactory.mipmapTexCache, com.sun.prism.j2d.J2DResourceFactory.screen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.j2d.J2DPrismGraphics createJ2DPrismGraphics(com.sun.prism.j2d.J2DPresentable arg0, java.awt.Graphics2D arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.impl.TextureResourcePool getTextureResourcePool() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.j2d.J2DTexturePool.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.glass.ui.Screen getScreen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DResourceFactory.screen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.shape.ShapeRep createArcRep() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.j2d.J2DResourceFactory.theRep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.shape.ShapeRep createEllipseRep() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.j2d.J2DResourceFactory.theRep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.shape.ShapeRep createRoundRectRep() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.j2d.J2DResourceFactory.theRep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.shape.ShapeRep createPathRep() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.j2d.J2DResourceFactory.theRep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Presentable createPresentable(com.sun.prism.PresentableState arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.j2d.J2DPresentable.create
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

    public com.sun.prism.RTTexture createRTTexture(int arg0, int arg1, com.sun.prism.Texture$WrapMode arg2, boolean arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.j2d.J2DResourceFactory.createRTTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.RTTexture createRTTexture(int arg0, int arg1, com.sun.prism.Texture$WrapMode arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.prism.j2d.J2DTexturePool.estimateRTTextureSize, com.sun.prism.j2d.J2DTexturePool.prepareForAllocation, com.sun.prism.j2d.J2DRTTexture.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DTexturePool.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture createTexture(com.sun.prism.PixelFormat arg0, com.sun.prism.Texture$Usage arg1, com.sun.prism.Texture$WrapMode arg2, int arg3, int arg4) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.j2d.J2DTexture.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture createTexture(com.sun.prism.PixelFormat arg0, com.sun.prism.Texture$Usage arg1, com.sun.prism.Texture$WrapMode arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.j2d.J2DResourceFactory.createTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture createTexture(com.sun.prism.MediaFrame arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.prism.MediaFrame.holdFrame, com.sun.prism.MediaFrame.getPixelFormat, com.sun.prism.MediaFrame.convertToFormat, com.sun.prism.MediaFrame.releaseFrame, com.sun.prism.MediaFrame.getWidth
        // Доступ к полям: com.sun.prism.PixelFormat.INT_ARGB_PRE, com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isCompatibleTexture(com.sun.prism.Texture arg0) {
        // Байткод инструкций: 3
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
        // Доступ к полям: com.sun.prism.j2d.J2DResourceFactory$1.$SwitchMap$com$sun$prism$PixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void dispose() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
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
