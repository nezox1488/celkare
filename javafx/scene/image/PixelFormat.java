package javafx.scene.image;

// Декомпилировано с демаппингом из: javafx/scene/image/PixelFormat.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class PixelFormat {

    // ========== ПОЛЯ ==========
    private javafx.scene.image.PixelFormat$Type type;

    // ========== МЕТОДЫ ==========

    PixelFormat(javafx.scene.image.PixelFormat$Type arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.image.PixelFormat.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.scene.image.WritablePixelFormat getIntArgbInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.image.WritablePixelFormat$IntArgb.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.image.WritablePixelFormat getIntArgbPreInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.image.WritablePixelFormat$IntArgbPre.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.image.WritablePixelFormat getByteBgraInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.image.WritablePixelFormat$ByteBgra.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.image.WritablePixelFormat getByteBgraPreInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.image.WritablePixelFormat$ByteBgraPre.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.image.PixelFormat getByteRgbInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.image.PixelFormat$ByteRgb.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.image.PixelFormat createByteIndexedPremultipliedInstance(int[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.image.PixelFormat$IndexedPixelFormat.createByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.image.PixelFormat createByteIndexedInstance(int[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.image.PixelFormat$IndexedPixelFormat.createByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.image.PixelFormat$Type getType() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.PixelFormat.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean isWritable();

    public abstract boolean isPremultiplied();

    static int NonPretoPre(int arg0) {
        // Байткод инструкций: 69
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int PretoNonPre(int arg0) {
        // Байткод инструкций: 92
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract int getArgb(java.nio.Buffer arg0, int arg1, int arg2, int arg3);

}
