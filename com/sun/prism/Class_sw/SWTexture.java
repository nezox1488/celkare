package com.sun.prism.sw;

// Декомпилировано с демаппингом из: com/sun/prism/sw/SWTexture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class SWTexture implements com.sun.prism.Texture {

    // ========== ПОЛЯ ==========
    boolean allocated;
    int physicalWidth;
    int physicalHeight;
    int contentWidth;
    int contentHeight;
    private com.sun.prism.sw.SWResourceFactory factory;
    private int lastImageSerial;
    private final com.sun.prism.Texture$WrapMode wrapMode;
    private boolean linearFiltering;
    private int lockcount;
    boolean permanent;
    int employcount;

    // ========== МЕТОДЫ ==========

    static com.sun.prism.Texture create(com.sun.prism.sw.SWResourceFactory arg0, com.sun.prism.PixelFormat arg1, com.sun.prism.Texture$WrapMode arg2, int arg3, int arg4) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.prism.PixelFormat.ordinal, com.sun.prism.sw.SWMaskTexture.<init>, com.sun.prism.sw.SWArgbPreTexture.<init>
        // Доступ к полям: com.sun.prism.sw.SWTexture$1.$SwitchMap$com$sun$prism$PixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    SWTexture(com.sun.prism.sw.SWResourceFactory arg0, com.sun.prism.Texture$WrapMode arg1, int arg2, int arg3) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.sw.SWTexture.lock
        // Доступ к полям: com.sun.prism.sw.SWTexture.allocated, com.sun.prism.sw.SWTexture.linearFiltering, com.sun.prism.sw.SWTexture.factory, com.sun.prism.sw.SWTexture.wrapMode, com.sun.prism.sw.SWTexture.physicalWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SWTexture(com.sun.prism.sw.SWTexture arg0, com.sun.prism.Texture$WrapMode arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.sw.SWTexture.lock
        // Доступ к полям: com.sun.prism.sw.SWTexture.allocated, com.sun.prism.sw.SWTexture.linearFiltering, com.sun.prism.sw.SWTexture.physicalWidth, com.sun.prism.sw.SWTexture.physicalHeight, com.sun.prism.sw.SWTexture.contentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.sw.SWResourceFactory getResourceFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWTexture.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int getOffset() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void lock() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.prism.sw.SWTexture.lockcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unlock() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.sw.SWTexture.assertLocked
        // Доступ к полям: com.sun.prism.sw.SWTexture.lockcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isLocked() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.prism.sw.SWTexture.lockcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getLockCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWTexture.lockcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void assertLocked() {
        // Байткод инструкций: 10
        // Строковые константы: "texture not locked"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.prism.sw.SWTexture.lockcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void makePermanent() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.sw.SWTexture.permanent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void contentsUseful() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.sw.SWTexture.assertLocked
        // Доступ к полям: com.sun.prism.sw.SWTexture.employcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void contentsNotUseful() {
        // Байткод инструкций: 16
        // Строковые константы: "Resource obsoleted too many ti..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.prism.sw.SWTexture.employcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSurfaceLost() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void dispose() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getPhysicalWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWTexture.physicalWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPhysicalHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWTexture.physicalHeight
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

    public int getContentWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWTexture.contentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setContentWidth(int arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "contentWidth cannot exceed phy..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.prism.sw.SWTexture.physicalWidth, com.sun.prism.sw.SWTexture.contentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getContentHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWTexture.contentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setContentHeight(int arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "contentHeight cannot exceed ph..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.prism.sw.SWTexture.physicalHeight, com.sun.prism.sw.SWTexture.contentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxContentWidth() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getPhysicalWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxContentHeight() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWTexture.getPhysicalHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLastImageSerial() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWTexture.lastImageSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setLastImageSerial(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.sw.SWTexture.lastImageSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.sw.SWTexture.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.Image.getWidth, com.sun.prism.Image.getHeight, com.sun.prism.sw.SWTexture.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.sw.SWTexture.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.prism.Image.getBytesPerPixelUnit, java.io.PrintStream.println, com.sun.prism.Image.getScanlineStride, com.sun.prism.Image.getPixelBuffer, com.sun.prism.Image.getPixelFormat
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.Texture$WrapMode getWrapMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWTexture.wrapMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getUseMipmap() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.Texture getSharedTexture(com.sun.prism.Texture$WrapMode arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.prism.sw.SWTexture.assertLocked, com.sun.prism.sw.SWTexture.lock, com.sun.prism.Texture$WrapMode.ordinal, com.sun.prism.sw.SWTexture.createSharedLockedTexture
        // Доступ к полям: com.sun.prism.sw.SWTexture.wrapMode, com.sun.prism.sw.SWTexture$1.$SwitchMap$com$sun$prism$Texture$WrapMode, com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE, com.sun.prism.Texture$WrapMode.REPEAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getLinearFiltering() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWTexture.linearFiltering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setLinearFiltering(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.sw.SWTexture.linearFiltering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void allocate() {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.sw.SWTexture.allocateBuffer
        // Доступ к полям: com.sun.prism.sw.SWTexture.allocated, com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWTexture.physicalWidth, com.sun.prism.sw.SWTexture.physicalHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void allocateBuffer();

    abstract com.sun.prism.Texture createSharedLockedTexture(com.sun.prism.Texture$WrapMode arg0);

}
