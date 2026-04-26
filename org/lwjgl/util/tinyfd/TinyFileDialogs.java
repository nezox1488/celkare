package org.lwjgl.util.tinyfd;

// Декомпилировано с демаппингом из: org/lwjgl/util/tinyfd/TinyFileDialogs.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class TinyFileDialogs {

    // ========== ПОЛЯ ==========
    public static final java.lang.String tinyfd_version;
    public static final java.lang.String tinyfd_needs;
    public static final java.nio.IntBuffer tinyfd_verbose;
    public static final java.nio.IntBuffer tinyfd_silent;
    public static final java.nio.IntBuffer tinyfd_forceConsole;

    // ========== МЕТОДЫ ==========

    protected TinyFileDialogs() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native long ntinyfd_version();

    private static java.lang.String tinyfd_version() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.util.tinyfd.TinyFileDialogs.ntinyfd_version, org.lwjgl.system.MemoryUtil.memASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native long ntinyfd_needs();

    private static java.lang.String tinyfd_needs() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.util.tinyfd.TinyFileDialogs.ntinyfd_needs, org.lwjgl.system.MemoryUtil.memASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native long ntinyfd_verbose();

    private static java.nio.IntBuffer tinyfd_verbose() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.util.tinyfd.TinyFileDialogs.ntinyfd_verbose, org.lwjgl.system.MemoryUtil.memIntBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native long ntinyfd_silent();

    private static java.nio.IntBuffer tinyfd_silent() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.util.tinyfd.TinyFileDialogs.ntinyfd_silent, org.lwjgl.system.MemoryUtil.memIntBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native long ntinyfd_winUtf8();

    private static java.nio.IntBuffer tinyfd_winUtf8() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.util.tinyfd.TinyFileDialogs.ntinyfd_winUtf8, org.lwjgl.system.MemoryUtil.memIntBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native long ntinyfd_forceConsole();

    private static java.nio.IntBuffer tinyfd_forceConsole() {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.util.tinyfd.TinyFileDialogs.ntinyfd_forceConsole, org.lwjgl.system.MemoryUtil.memIntBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long ntinyfd_response();

    public static java.lang.String tinyfd_response() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.util.tinyfd.TinyFileDialogs.ntinyfd_response, org.lwjgl.system.MemoryUtil.memUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native void tinyfd_beep();

    public static native int ntinyfd_notifyPopup(long arg0, long arg1, long arg2);

    public static int tinyfd_notifyPopup(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1Safe, org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.util.tinyfd.TinyFileDialogs.ntinyfd_notifyPopup
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int tinyfd_notifyPopup(java.lang.CharSequence arg0, java.lang.CharSequence arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8Safe, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.MemoryStack.nASCII и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int ntinyfd_messageBox(long arg0, long arg1, long arg2, long arg3, int arg4);

    public static boolean tinyfd_messageBox(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1, java.nio.ByteBuffer arg2, java.nio.ByteBuffer arg3, boolean arg4) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1Safe, org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.util.tinyfd.TinyFileDialogs.ntinyfd_messageBox
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean tinyfd_messageBox(java.lang.CharSequence arg0, java.lang.CharSequence arg1, java.lang.CharSequence arg2, java.lang.CharSequence arg3, boolean arg4) {
        // Байткод инструкций: 83
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8Safe, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.MemoryStack.nASCII и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native long ntinyfd_inputBox(long arg0, long arg1, long arg2);

    public static java.lang.String tinyfd_inputBox(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1, java.nio.ByteBuffer arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1Safe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.util.tinyfd.TinyFileDialogs.ntinyfd_inputBox, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String tinyfd_inputBox(java.lang.CharSequence arg0, java.lang.CharSequence arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 70
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8Safe, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.util.tinyfd.TinyFileDialogs.ntinyfd_inputBox и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long ntinyfd_saveFileDialog(long arg0, long arg1, int arg2, long arg3, long arg4);

    public static java.lang.String tinyfd_saveFileDialog(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1, org.lwjgl.PointerBuffer arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1Safe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.Checks.remainingSafe, org.lwjgl.util.tinyfd.TinyFileDialogs.ntinyfd_saveFileDialog, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String tinyfd_saveFileDialog(java.lang.CharSequence arg0, java.lang.CharSequence arg1, org.lwjgl.PointerBuffer arg2, java.lang.CharSequence arg3) {
        // Байткод инструкций: 74
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8Safe, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.Checks.remainingSafe и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long ntinyfd_openFileDialog(long arg0, long arg1, int arg2, long arg3, long arg4, int arg5);

    public static java.lang.String tinyfd_openFileDialog(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1, org.lwjgl.PointerBuffer arg2, java.nio.ByteBuffer arg3, boolean arg4) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1Safe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.Checks.remainingSafe, org.lwjgl.util.tinyfd.TinyFileDialogs.ntinyfd_openFileDialog, org.lwjgl.system.MemoryUtil.memUTF8Safe
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String tinyfd_openFileDialog(java.lang.CharSequence arg0, java.lang.CharSequence arg1, org.lwjgl.PointerBuffer arg2, java.lang.CharSequence arg3, boolean arg4) {
        // Байткод инструкций: 81
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8Safe, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.Checks.remainingSafe и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long ntinyfd_selectFolderDialog(long arg0, long arg1);

    public static java.lang.String tinyfd_selectFolderDialog(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1Safe, org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.util.tinyfd.TinyFileDialogs.ntinyfd_selectFolderDialog
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String tinyfd_selectFolderDialog(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8Safe, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.MemoryStack.nUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long ntinyfd_colorChooser(long arg0, long arg1, long arg2, long arg3);

    public static java.lang.String tinyfd_colorChooser(java.nio.ByteBuffer arg0, java.nio.ByteBuffer arg1, java.nio.ByteBuffer arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1Safe, org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.MemoryUtil.memAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String tinyfd_colorChooser(java.lang.CharSequence arg0, java.lang.CharSequence arg1, java.nio.ByteBuffer arg2, java.nio.ByteBuffer arg3) {
        // Байткод инструкций: 68
        // Вызовы методов: org.lwjgl.system.Checks.checkSafe, org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nUTF8Safe и другие...
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
