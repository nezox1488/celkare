package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/BaseTexture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class BaseTexture implements com.sun.prism.Texture {

    // ========== ПОЛЯ ==========
    protected final com.sun.prism.impl.ManagedResource resource;
    private final com.sun.prism.PixelFormat format;
    private final int physicalWidth;
    private final int physicalHeight;
    private final int contentX;
    private final int contentY;
    protected int contentWidth;
    protected int contentHeight;
    private final int maxContentWidth;
    private final int maxContentHeight;
    private final com.sun.prism.Texture$WrapMode wrapMode;
    private final boolean useMipmap;
    private boolean linearFiltering;
    private int lastImageSerial;

    // ========== МЕТОДЫ ==========

    protected BaseTexture(com.sun.prism.impl.BaseTexture arg0, com.sun.prism.Texture$WrapMode arg1, boolean arg2) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Object.<init> и другие...
        // Доступ к полям: com.sun.prism.impl.BaseTexture.linearFiltering, com.sun.prism.impl.BaseTexture.resource, com.sun.prism.impl.BaseTexture.format, com.sun.prism.impl.BaseTexture.wrapMode, com.sun.prism.impl.BaseTexture.physicalWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected BaseTexture(com.sun.prism.impl.ManagedResource arg0, com.sun.prism.PixelFormat arg1, com.sun.prism.Texture$WrapMode arg2, int arg3, int arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.impl.BaseTexture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected BaseTexture(com.sun.prism.impl.ManagedResource arg0, com.sun.prism.PixelFormat arg1, com.sun.prism.Texture$WrapMode arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.prism.impl.BaseTexture.linearFiltering, com.sun.prism.impl.BaseTexture.resource, com.sun.prism.impl.BaseTexture.format, com.sun.prism.impl.BaseTexture.wrapMode, com.sun.prism.impl.BaseTexture.physicalWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected BaseTexture(com.sun.prism.impl.ManagedResource arg0, com.sun.prism.PixelFormat arg1, com.sun.prism.Texture$WrapMode arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, boolean arg11) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.prism.impl.BaseTexture.linearFiltering, com.sun.prism.impl.BaseTexture.resource, com.sun.prism.impl.BaseTexture.format, com.sun.prism.impl.BaseTexture.wrapMode, com.sun.prism.impl.BaseTexture.physicalWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.prism.PixelFormat getPixelFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseTexture.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getPhysicalWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseTexture.physicalWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getPhysicalHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseTexture.physicalHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getContentX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseTexture.contentX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getContentY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseTexture.contentY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getContentWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseTexture.contentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getContentHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseTexture.contentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxContentWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseTexture.maxContentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxContentHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseTexture.maxContentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setContentWidth(int arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "ContentWidth must be less than..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.prism.impl.BaseTexture.maxContentWidth, com.sun.prism.impl.BaseTexture.contentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContentHeight(int arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "ContentWidth must be less than..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.prism.impl.BaseTexture.maxContentHeight, com.sun.prism.impl.BaseTexture.contentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.prism.Texture$WrapMode getWrapMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseTexture.wrapMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getUseMipmap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseTexture.useMipmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.Texture getSharedTexture(com.sun.prism.Texture$WrapMode arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.prism.impl.BaseTexture.assertLocked, com.sun.prism.impl.BaseTexture.lock, com.sun.prism.Texture$WrapMode.ordinal, com.sun.prism.impl.BaseTexture.createSharedTexture, com.sun.prism.Texture.lock
        // Доступ к полям: com.sun.prism.impl.BaseTexture.wrapMode, com.sun.prism.impl.BaseTexture$1.$SwitchMap$com$sun$prism$Texture$WrapMode, com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE, com.sun.prism.Texture$WrapMode.REPEAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.sun.prism.Texture createSharedTexture(com.sun.prism.Texture$WrapMode arg0);

    public final boolean getLinearFiltering() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseTexture.linearFiltering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setLinearFiltering(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.BaseTexture.linearFiltering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getLastImageSerial() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseTexture.lastImageSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void setLastImageSerial(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.BaseTexture.lastImageSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void lock() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.impl.ManagedResource.lock
        // Доступ к полям: com.sun.prism.impl.BaseTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isLocked() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.ManagedResource.isLocked
        // Доступ к полям: com.sun.prism.impl.BaseTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int getLockCount() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.ManagedResource.getLockCount
        // Доступ к полям: com.sun.prism.impl.BaseTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void assertLocked() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.ManagedResource.assertLocked
        // Доступ к полям: com.sun.prism.impl.BaseTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void unlock() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.ManagedResource.unlock
        // Доступ к полям: com.sun.prism.impl.BaseTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void makePermanent() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.ManagedResource.makePermanent
        // Доступ к полям: com.sun.prism.impl.BaseTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void contentsUseful() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.ManagedResource.contentsUseful
        // Доступ к полям: com.sun.prism.impl.BaseTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void contentsNotUseful() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.ManagedResource.contentsNotUseful
        // Доступ к полям: com.sun.prism.impl.BaseTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isSurfaceLost() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.impl.ManagedResource.isValid
        // Доступ к полям: com.sun.prism.impl.BaseTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void dispose() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.ManagedResource.dispose
        // Доступ к полям: com.sun.prism.impl.BaseTexture.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.impl.BaseTexture.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.Image.getWidth, com.sun.prism.Image.getHeight, com.sun.prism.impl.BaseTexture.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.impl.BaseTexture.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.prism.Image.getPixelBuffer, java.nio.Buffer.position, com.sun.prism.Image.getPixelFormat, com.sun.prism.Image.getMinX, com.sun.prism.Image.getMinY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void checkUpdateParams(java.nio.Buffer arg0, com.sun.prism.PixelFormat arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8) {
        // Байткод инструкций: 166
        // Строковые константы: "MULTI_YCbCr_420 requires multi...", "Pixel buffer must be non-null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.prism.PixelFormat.getBytesPerPixelUnit, com.sun.prism.PixelFormat.getDataType, com.sun.prism.PixelFormat$DataType.getSizeInBytes, java.nio.Buffer.remaining и другие...
        // Доступ к полям: com.sun.prism.impl.BaseTexture.format, com.sun.prism.PixelFormat.MULTI_YCbCr_420, com.sun.prism.impl.BaseTexture.contentWidth, com.sun.prism.impl.BaseTexture.contentHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: com.sun.prism.impl.BaseTexture.format, com.sun.prism.impl.BaseTexture.physicalWidth, com.sun.prism.impl.BaseTexture.physicalHeight, com.sun.prism.impl.BaseTexture.contentX, com.sun.prism.impl.BaseTexture.contentY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
