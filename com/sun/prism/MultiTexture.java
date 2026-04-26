package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/MultiTexture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class MultiTexture implements com.sun.prism.Texture {

    // ========== ПОЛЯ ==========
    private int width;
    private int height;
    private com.sun.prism.PixelFormat format;
    private com.sun.prism.Texture$WrapMode wrapMode;
    private boolean linearFiltering;
    private final java.util.ArrayList textures;
    private int lastImageSerial;

    // ========== МЕТОДЫ ==========

    public MultiTexture(com.sun.prism.PixelFormat arg0, com.sun.prism.Texture$WrapMode arg1, int arg2, int arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.sun.prism.MultiTexture.linearFiltering, com.sun.prism.MultiTexture.width, com.sun.prism.MultiTexture.height, com.sun.prism.MultiTexture.format, com.sun.prism.MultiTexture.wrapMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private MultiTexture(com.sun.prism.MultiTexture arg0, com.sun.prism.Texture$WrapMode arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.prism.MultiTexture.<init>, com.sun.prism.MultiTexture.textureCount, com.sun.prism.MultiTexture.getTexture, com.sun.prism.Texture.getSharedTexture, com.sun.prism.MultiTexture.setTexture
        // Доступ к полям: com.sun.prism.MultiTexture.format, com.sun.prism.MultiTexture.width, com.sun.prism.MultiTexture.height, com.sun.prism.MultiTexture.linearFiltering, com.sun.prism.MultiTexture.lastImageSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.Texture getSharedTexture(com.sun.prism.Texture$WrapMode arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.prism.MultiTexture.assertLocked, com.sun.prism.MultiTexture.lock, com.sun.prism.Texture$WrapMode.ordinal, com.sun.prism.MultiTexture.<init>, com.sun.prism.Texture.lock
        // Доступ к полям: com.sun.prism.MultiTexture.wrapMode, com.sun.prism.MultiTexture$1.$SwitchMap$com$sun$prism$Texture$WrapMode, com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE, com.sun.prism.Texture$WrapMode.REPEAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int textureCount() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.ArrayList.size
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setTexture(com.sun.prism.Texture arg0, int arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "texture wrap mode must match m..."
        // Вызовы методов: com.sun.prism.Texture.getWrapMode, com.sun.prism.Texture$WrapMode.isCompatibleWith, java.lang.IllegalArgumentException.<init>, java.util.ArrayList.size, java.util.ArrayList.add и другие...
        // Доступ к полям: com.sun.prism.MultiTexture.wrapMode, com.sun.prism.MultiTexture.textures, com.sun.prism.MultiTexture.linearFiltering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.Texture getTexture(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.ArrayList.get
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture[] getTextures() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.ArrayList.size, java.util.ArrayList.toArray
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeTexture(com.sun.prism.Texture arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.ArrayList.remove
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeTexture(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.ArrayList.remove
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.PixelFormat getPixelFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.MultiTexture.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPhysicalWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.MultiTexture.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPhysicalHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.MultiTexture.height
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
        // Доступ к полям: com.sun.prism.MultiTexture.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getContentHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.MultiTexture.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLastImageSerial() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.MultiTexture.lastImageSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setLastImageSerial(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.MultiTexture.lastImageSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Update from Image not supporte..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "Update from Image not supporte..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 5
        // Строковые константы: "Update from Image not supporte..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 5
        // Строковые константы: "Update from Image not supporte..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(java.nio.Buffer arg0, com.sun.prism.PixelFormat arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9) {
        // Байткод инструкций: 5
        // Строковые константы: "Update from generic Buffer not..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.MediaFrame arg0, boolean arg1) {
        // Байткод инструкций: 77
        // Строковые константы: "Invalid pixel format in MediaF..."
        // Вызовы методов: com.sun.prism.MediaFrame.getPixelFormat, com.sun.prism.MediaFrame.getEncodedWidth, com.sun.prism.MediaFrame.getEncodedHeight, com.sun.prism.MediaFrame.planeCount, java.util.ArrayList.get и другие...
        // Доступ к полям: com.sun.prism.PixelFormat.MULTI_YCbCr_420, com.sun.prism.MultiTexture.textures, com.sun.prism.PixelFormat.BYTE_ALPHA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.Texture$WrapMode getWrapMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.MultiTexture.wrapMode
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

    public boolean getLinearFiltering() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.MultiTexture.linearFiltering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setLinearFiltering(boolean arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.prism.Texture.setLinearFiltering
        // Доступ к полям: com.sun.prism.MultiTexture.linearFiltering, com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lock() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.prism.Texture.lock
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unlock() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.prism.Texture.unlock
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isLocked() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.prism.Texture.isLocked
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getLockCount() {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.prism.Texture.getLockCount, java.lang.Math.max
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void assertLocked() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.prism.Texture.assertLocked
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void makePermanent() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.prism.Texture.makePermanent
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void contentsUseful() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.prism.Texture.contentsUseful
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void contentsNotUseful() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.prism.Texture.contentsNotUseful
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSurfaceLost() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.prism.Texture.isSurfaceLost
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void dispose() {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.prism.Texture.dispose, java.util.ArrayList.clear
        // Доступ к полям: com.sun.prism.MultiTexture.textures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxContentWidth() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.MultiTexture.getPhysicalWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxContentHeight() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.MultiTexture.getPhysicalHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setContentWidth(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContentHeight(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
