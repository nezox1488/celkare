package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinPixels.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class WinPixels extends com.sun.glass.ui.Pixels {

    // ========== ПОЛЯ ==========
    private static final int nativeFormat;

    // ========== МЕТОДЫ ==========

    private static native int _initIDs();

    protected WinPixels(int arg0, int arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Pixels.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected WinPixels(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Pixels.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected WinPixels(int arg0, int arg1, java.nio.IntBuffer arg2, float arg3, float arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Pixels.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int getNativeFormat_impl() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.glass.ui.win.WinPixels.nativeFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected native void _fillDirectByteBuffer(java.nio.ByteBuffer arg0);

    protected native void _attachInt(long arg0, int arg1, int arg2, java.nio.IntBuffer arg3, int[] arg4, int arg5);

    protected native void _attachByte(long arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, byte[] arg4, int arg5);

}
