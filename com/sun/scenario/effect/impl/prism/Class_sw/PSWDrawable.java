package com.sun.scenario.effect.impl.prism.sw;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/sw/PSWDrawable.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PSWDrawable extends com.sun.scenario.effect.impl.prism.PrDrawable implements com.sun.scenario.effect.impl.HeapImage {

    // ========== ПОЛЯ ==========
    private com.sun.prism.RTTexture rtt;
    private com.sun.prism.Image image;
    private boolean heapDirty;
    private boolean vramDirty;

    // ========== МЕТОДЫ ==========

    private PSWDrawable(com.sun.prism.RTTexture arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrDrawable.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt, com.sun.scenario.effect.impl.prism.sw.PSWDrawable.vramDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.scenario.effect.impl.prism.sw.PSWDrawable create(com.sun.prism.RTTexture arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int getCompatibleWidth(com.sun.glass.ui.Screen arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.GraphicsPipeline.getPipeline, com.sun.prism.GraphicsPipeline.getResourceFactory, com.sun.prism.ResourceFactory.getRTTWidth
        // Доступ к полям: com.sun.prism.Texture$WrapMode.CLAMP_TO_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getCompatibleHeight(com.sun.glass.ui.Screen arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.GraphicsPipeline.getPipeline, com.sun.prism.GraphicsPipeline.getResourceFactory, com.sun.prism.ResourceFactory.getRTTHeight
        // Доступ к полям: com.sun.prism.Texture$WrapMode.CLAMP_TO_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.sun.scenario.effect.impl.prism.sw.PSWDrawable create(com.sun.glass.ui.Screen arg0, int arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.prism.GraphicsPipeline.getPipeline, com.sun.prism.GraphicsPipeline.getResourceFactory, com.sun.prism.ResourceFactory.createRTTexture, com.sun.scenario.effect.impl.prism.sw.PSWDrawable.<init>
        // Доступ к полям: com.sun.prism.Texture$WrapMode.CLAMP_TO_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLost() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.prism.RTTexture.isSurfaceLost
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void flush() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.prism.RTTexture.dispose
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt, com.sun.scenario.effect.impl.prism.sw.PSWDrawable.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getData() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getContentWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.RTTexture.getContentWidth
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getContentHeight() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.RTTexture.getContentHeight
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxContentWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.RTTexture.getMaxContentWidth
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxContentHeight() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.RTTexture.getMaxContentHeight
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setContentWidth(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.RTTexture.setContentWidth
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContentHeight(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.RTTexture.setContentHeight
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getPhysicalWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.RTTexture.getContentWidth
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPhysicalHeight() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.RTTexture.getContentHeight
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getScanlineStride() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.RTTexture.getContentWidth
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int[] getPixelArray() {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.prism.RTTexture.getPixels, com.sun.prism.RTTexture.getContentWidth, com.sun.prism.RTTexture.getContentHeight, com.sun.prism.Image.fromIntArgbPreData, com.sun.prism.Image.getPixelBuffer и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt, com.sun.scenario.effect.impl.prism.sw.PSWDrawable.image, com.sun.scenario.effect.impl.prism.sw.PSWDrawable.vramDirty, com.sun.scenario.effect.impl.prism.sw.PSWDrawable.heapDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.RTTexture getTextureObject() {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.prism.RTTexture.getContentWidth, com.sun.prism.RTTexture.getContentHeight, com.sun.prism.RTTexture.getAssociatedScreen, com.sun.prism.GraphicsPipeline.getPipeline, com.sun.prism.GraphicsPipeline.getResourceFactory
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.heapDirty, com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt, com.sun.scenario.effect.impl.prism.sw.PSWDrawable.image, com.sun.prism.Texture$Usage.DEFAULT, com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Graphics createGraphics() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.RTTexture.createGraphics
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.vramDirty, com.sun.scenario.effect.impl.prism.sw.PSWDrawable.rtt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.createGraphics, com.sun.prism.Graphics.clear, com.sun.prism.Image.getPixelBuffer, java.nio.IntBuffer.array, java.util.Arrays.fill
        // Доступ к полям: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.image, com.sun.scenario.effect.impl.prism.sw.PSWDrawable.heapDirty, com.sun.scenario.effect.impl.prism.sw.PSWDrawable.vramDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.Texture getTextureObject() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.prism.sw.PSWDrawable.getTextureObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
