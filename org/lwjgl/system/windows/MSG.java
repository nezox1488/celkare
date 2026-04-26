package org.lwjgl.system.windows;

// Декомпилировано с демаппингом из: org/lwjgl/system/windows/MSG.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MSG extends org.lwjgl.system.Struct implements org.lwjgl.system.NativeResource {

    // ========== ПОЛЯ ==========
    public static final int SIZEOF;
    public static final int ALIGNOF;
    public static final int HWND;
    public static final int MESSAGE;
    public static final int WPARAM;
    public static final int LPARAM;
    public static final int TIME;
    public static final int PT;

    // ========== МЕТОДЫ ==========

    public MSG(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.windows.MSG.__checkContainer, org.lwjgl.system.Struct.<init>
        // Доступ к полям: org.lwjgl.system.windows.MSG.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int sizeof() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.system.windows.MSG.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long hwnd() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.MSG.address, org.lwjgl.system.windows.MSG.nhwnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int message() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.MSG.address, org.lwjgl.system.windows.MSG.nmessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long wParam() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.MSG.address, org.lwjgl.system.windows.MSG.nwParam
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lParam() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.MSG.address, org.lwjgl.system.windows.MSG.nlParam
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int time() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.MSG.address, org.lwjgl.system.windows.MSG.ntime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.lwjgl.system.windows.POINT method46() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.MSG.address, org.lwjgl.system.windows.MSG.npt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.windows.MSG method46(java.util.function.Consumer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.windows.MSG.pt, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.windows.MSG hwnd(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.windows.MSG.address, org.lwjgl.system.windows.MSG.nhwnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.windows.MSG message(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.windows.MSG.address, org.lwjgl.system.windows.MSG.nmessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.windows.MSG wParam(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.windows.MSG.address, org.lwjgl.system.windows.MSG.nwParam
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.windows.MSG lParam(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.windows.MSG.address, org.lwjgl.system.windows.MSG.nlParam
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.windows.MSG time(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.windows.MSG.address, org.lwjgl.system.windows.MSG.ntime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.windows.MSG method46(org.lwjgl.system.windows.POINT arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.windows.MSG.address, org.lwjgl.system.windows.MSG.npt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.windows.MSG set(long arg0, int arg1, long arg2, long arg3, int arg4, org.lwjgl.system.windows.POINT arg5) {
        // Байткод инструкций: 26
        // Вызовы методов: org.lwjgl.system.windows.MSG.hwnd, org.lwjgl.system.windows.MSG.message, org.lwjgl.system.windows.MSG.wParam, org.lwjgl.system.windows.MSG.lParam, org.lwjgl.system.windows.MSG.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.system.windows.MSG set(org.lwjgl.system.windows.MSG arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.windows.MSG.address, org.lwjgl.system.MemoryUtil.memCopy
        // Доступ к полям: org.lwjgl.system.windows.MSG.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG malloc() {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemAllocChecked, org.lwjgl.system.windows.MSG.wrap
        // Доступ к полям: org.lwjgl.system.windows.MSG.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG calloc() {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemCallocChecked, org.lwjgl.system.windows.MSG.wrap
        // Доступ к полям: org.lwjgl.system.windows.MSG.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG create() {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.BufferUtils.createByteBuffer, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.windows.MSG.wrap
        // Доступ к полям: org.lwjgl.system.windows.MSG.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG create(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.windows.MSG.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG createSafe(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.windows.MSG.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG$Buffer malloc(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.windows.MSG.__checkMalloc, org.lwjgl.system.MemoryUtil.nmemAllocChecked, org.lwjgl.system.windows.MSG.wrap
        // Доступ к полям: org.lwjgl.system.windows.MSG.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG$Buffer calloc(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemCallocChecked, org.lwjgl.system.windows.MSG.wrap
        // Доступ к полям: org.lwjgl.system.windows.MSG.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG$Buffer create(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.windows.MSG.__create, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.windows.MSG.wrap
        // Доступ к полям: org.lwjgl.system.windows.MSG.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG$Buffer create(long arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.windows.MSG.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG$Buffer createSafe(long arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.windows.MSG.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG mallocStack() {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.windows.MSG.mallocStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG callocStack() {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.windows.MSG.callocStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG mallocStack(org.lwjgl.system.MemoryStack arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryStack.nmalloc, org.lwjgl.system.windows.MSG.wrap
        // Доступ к полям: org.lwjgl.system.windows.MSG.ALIGNOF, org.lwjgl.system.windows.MSG.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG callocStack(org.lwjgl.system.MemoryStack arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryStack.ncalloc, org.lwjgl.system.windows.MSG.wrap
        // Доступ к полям: org.lwjgl.system.windows.MSG.ALIGNOF, org.lwjgl.system.windows.MSG.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG$Buffer mallocStack(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.windows.MSG.mallocStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG$Buffer callocStack(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.windows.MSG.callocStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG$Buffer mallocStack(int arg0, org.lwjgl.system.MemoryStack arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryStack.nmalloc, org.lwjgl.system.windows.MSG.wrap
        // Доступ к полям: org.lwjgl.system.windows.MSG.ALIGNOF, org.lwjgl.system.windows.MSG.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.MSG$Buffer callocStack(int arg0, org.lwjgl.system.MemoryStack arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryStack.ncalloc, org.lwjgl.system.windows.MSG.wrap
        // Доступ к полям: org.lwjgl.system.windows.MSG.ALIGNOF, org.lwjgl.system.windows.MSG.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nhwnd(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memGetAddress
        // Доступ к полям: org.lwjgl.system.windows.MSG.HWND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int nmessage(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: org.lwjgl.system.windows.MSG.UNSAFE, org.lwjgl.system.windows.MSG.MESSAGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long nwParam(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memGetAddress
        // Доступ к полям: org.lwjgl.system.windows.MSG.WPARAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long nlParam(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memGetAddress
        // Доступ к полям: org.lwjgl.system.windows.MSG.LPARAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int ntime(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: org.lwjgl.system.windows.MSG.UNSAFE, org.lwjgl.system.windows.MSG.TIME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static org.lwjgl.system.windows.POINT npt(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.windows.POINT.create
        // Доступ к полям: org.lwjgl.system.windows.MSG.PT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void nhwnd(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memPutAddress
        // Доступ к полям: org.lwjgl.system.windows.MSG.HWND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nmessage(long arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: sun.misc.Unsafe.putInt
        // Доступ к полям: org.lwjgl.system.windows.MSG.UNSAFE, org.lwjgl.system.windows.MSG.MESSAGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nwParam(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memPutAddress
        // Доступ к полям: org.lwjgl.system.windows.MSG.WPARAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void nlParam(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memPutAddress
        // Доступ к полям: org.lwjgl.system.windows.MSG.LPARAM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void ntime(long arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: sun.misc.Unsafe.putInt
        // Доступ к полям: org.lwjgl.system.windows.MSG.UNSAFE, org.lwjgl.system.windows.MSG.TIME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void npt(long arg0, org.lwjgl.system.windows.POINT arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.windows.POINT.address, org.lwjgl.system.MemoryUtil.memCopy
        // Доступ к полям: org.lwjgl.system.windows.MSG.PT, org.lwjgl.system.windows.POINT.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
