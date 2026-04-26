package com.sun.prism.j2d;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/J2DTexture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class J2DTexture extends com.sun.prism.impl.BaseTexture {

    // ========== ПОЛЯ ==========
    private final com.sun.javafx.image.PixelSetter setter;

    // ========== МЕТОДЫ ==========

    static com.sun.prism.j2d.J2DTexture create(com.sun.prism.PixelFormat arg0, com.sun.prism.Texture$WrapMode arg1, int arg2, int arg3) {
        // Байткод инструкций: 60
        // Вызовы методов: com.sun.prism.PixelFormat.ordinal, java.lang.InternalError.<init>, com.sun.prism.j2d.J2DTexturePool.size, com.sun.prism.j2d.J2DTexturePool.prepareForAllocation, java.awt.image.BufferedImage.<init> и другие...
        // Доступ к полям: com.sun.prism.j2d.J2DTexture$1.$SwitchMap$com$sun$prism$PixelFormat, com.sun.javafx.image.impl.ByteBgr.setter, com.sun.javafx.image.impl.ByteGray.setter, com.sun.javafx.image.impl.IntArgbPre.setter, com.sun.prism.j2d.J2DTexturePool.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    J2DTexture(java.awt.image.BufferedImage arg0, com.sun.prism.PixelFormat arg1, com.sun.javafx.image.PixelSetter arg2, com.sun.prism.Texture$WrapMode arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.prism.j2d.J2DTexture$J2DTexResource.<init>, java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.sun.prism.impl.BaseTexture.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DTexture.setter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    J2DTexture(com.sun.prism.j2d.J2DTexture arg0, com.sun.prism.Texture$WrapMode arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.impl.BaseTexture.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DTexture.setter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.prism.Texture createSharedTexture(com.sun.prism.Texture$WrapMode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.j2d.J2DTexture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.awt.image.BufferedImage getBufferedImage() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.j2d.J2DTexture$J2DTexResource.getResource
        // Доступ к полям: com.sun.prism.j2d.J2DTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.javafx.image.PixelGetter getGetter(com.sun.prism.PixelFormat arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.prism.PixelFormat.ordinal, java.lang.InternalError.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DTexture$1.$SwitchMap$com$sun$prism$PixelFormat, com.sun.javafx.image.impl.ByteRgb.getter, com.sun.javafx.image.impl.ByteGray.getter, com.sun.javafx.image.impl.IntArgbPre.getter, com.sun.javafx.image.impl.ByteBgraPre.getter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.Buffer getDstBuffer(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.awt.image.BufferedImage.getType, java.awt.image.BufferedImage.getRaster, java.awt.image.WritableRaster.getDataBuffer, java.awt.image.DataBufferInt.getData, java.nio.IntBuffer.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updateFromBuffer(java.awt.image.BufferedImage arg0, java.nio.Buffer arg1, com.sun.prism.PixelFormat arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        // Байткод инструкций: 88
        // Вызовы методов: com.sun.prism.j2d.J2DTexture.getGetter, com.sun.javafx.image.PixelUtils.getConverter, java.io.PrintStream.println, java.awt.image.BufferedImage.getWidth, com.sun.javafx.image.PixelSetter.getNumElements и другие...
        // Доступ к полям: com.sun.prism.j2d.J2DTexture.setter, com.sun.prism.impl.PrismSettings.debug, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(java.nio.Buffer arg0, com.sun.prism.PixelFormat arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.prism.j2d.J2DTexture.getBufferedImage, java.nio.Buffer.position, com.sun.prism.j2d.J2DTexture.updateFromBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.MediaFrame arg0, boolean arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: com.sun.prism.MediaFrame.holdFrame, com.sun.prism.MediaFrame.getPixelFormat, com.sun.prism.MediaFrame.convertToFormat, com.sun.prism.MediaFrame.releaseFrame, com.sun.prism.MediaFrame.getBufferForPlane
        // Доступ к полям: com.sun.prism.PixelFormat.INT_ARGB_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
