package javafx.scene.image;

// Декомпилировано с демаппингом из: javafx/scene/image/PixelFormat$IndexedPixelFormat.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class PixelFormat$IndexedPixelFormat extends javafx.scene.image.PixelFormat {

    // ========== ПОЛЯ ==========
    int[] precolors;
    int[] nonprecolors;
    boolean premult;

    // ========== МЕТОДЫ ==========

    static javafx.scene.image.PixelFormat createByte(int[] arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Arrays.copyOf, javafx.scene.image.PixelFormat$IndexedPixelFormat.<init>
        // Доступ к полям: javafx.scene.image.PixelFormat$Type.BYTE_INDEXED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PixelFormat$IndexedPixelFormat(javafx.scene.image.PixelFormat$Type arg0, boolean arg1, int[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.image.PixelFormat.<init>
        // Доступ к полям: javafx.scene.image.PixelFormat$IndexedPixelFormat.precolors, javafx.scene.image.PixelFormat$IndexedPixelFormat.nonprecolors, javafx.scene.image.PixelFormat$IndexedPixelFormat.premult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isWritable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isPremultiplied() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.PixelFormat$IndexedPixelFormat.premult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int[] getPreColors() {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.scene.image.PixelFormat$IndexedPixelFormat.NonPretoPre
        // Доступ к полям: javafx.scene.image.PixelFormat$IndexedPixelFormat.precolors, javafx.scene.image.PixelFormat$IndexedPixelFormat.nonprecolors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int[] getNonPreColors() {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.scene.image.PixelFormat$IndexedPixelFormat.PretoNonPre
        // Доступ к полям: javafx.scene.image.PixelFormat$IndexedPixelFormat.nonprecolors, javafx.scene.image.PixelFormat$IndexedPixelFormat.precolors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getArgb(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.image.PixelFormat$IndexedPixelFormat.getNonPreColors, java.nio.ByteBuffer.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getArgb(java.nio.Buffer arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.image.PixelFormat$IndexedPixelFormat.getArgb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
