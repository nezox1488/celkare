package com.sun.prism.sw;

// Декомпилировано с демаппингом из: com/sun/prism/sw/SWMaskTexture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SWMaskTexture extends com.sun.prism.sw.SWTexture {

    // ========== ПОЛЯ ==========
    private byte[] data;

    // ========== МЕТОДЫ ==========

    SWMaskTexture(com.sun.prism.sw.SWResourceFactory arg0, com.sun.prism.Texture$WrapMode arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.sw.SWTexture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SWMaskTexture(com.sun.prism.sw.SWMaskTexture arg0, com.sun.prism.Texture$WrapMode arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.sw.SWTexture.<init>
        // Доступ к полям: com.sun.prism.sw.SWMaskTexture.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    byte[] getDataNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWMaskTexture.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.PixelFormat getPixelFormat() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_ALPHA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void update(java.nio.Buffer arg0, com.sun.prism.PixelFormat arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9) {
        // Байткод инструкций: 75
        // Строковые константы: "SWMaskTexture supports BYTE_AL..."
        // Вызовы методов: java.io.PrintStream.println, java.lang.IllegalArgumentException.<init>, com.sun.prism.sw.SWMaskTexture.checkAllocation, com.sun.prism.sw.SWMaskTexture.allocate, java.nio.ByteBuffer.position и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.PixelFormat.BYTE_ALPHA, com.sun.prism.sw.SWMaskTexture.physicalWidth, com.sun.prism.sw.SWMaskTexture.physicalHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.MediaFrame arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "update6:unimp"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void checkAllocation(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "SRCW * SRCH exceeds buffer len..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.prism.sw.SWMaskTexture.allocated, com.sun.prism.sw.SWMaskTexture.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void allocateBuffer() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.prism.sw.SWMaskTexture.physicalWidth, com.sun.prism.sw.SWMaskTexture.physicalHeight, com.sun.prism.sw.SWMaskTexture.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.Texture createSharedLockedTexture(com.sun.prism.Texture$WrapMode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.sw.SWMaskTexture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLinearFiltering(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.sw.SWTexture.setLinearFiltering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getLinearFiltering() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getLinearFiltering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.Texture getSharedTexture(com.sun.prism.Texture$WrapMode arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.sw.SWTexture.getSharedTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getUseMipmap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getUseMipmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.Texture$WrapMode getWrapMode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getWrapMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.sw.SWTexture.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.sw.SWTexture.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.sw.SWTexture.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.sw.SWTexture.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLastImageSerial(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.sw.SWTexture.setLastImageSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getLastImageSerial() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getLastImageSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxContentHeight() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getMaxContentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxContentWidth() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getMaxContentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setContentHeight(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.sw.SWTexture.setContentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getContentHeight() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getContentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setContentWidth(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.sw.SWTexture.setContentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getContentWidth() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getContentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getContentY() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getContentY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getContentX() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getContentX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPhysicalHeight() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getPhysicalHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPhysicalWidth() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getPhysicalWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void dispose() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.dispose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSurfaceLost() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.isSurfaceLost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void contentsNotUseful() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.contentsNotUseful
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void contentsUseful() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.contentsUseful
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void makePermanent() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.makePermanent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void assertLocked() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.assertLocked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getLockCount() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getLockCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isLocked() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.isLocked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void unlock() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.unlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lock() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
