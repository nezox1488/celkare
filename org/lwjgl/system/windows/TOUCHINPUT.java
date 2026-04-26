package org.lwjgl.system.windows;

// Декомпилировано с демаппингом из: org/lwjgl/system/windows/TOUCHINPUT.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class TOUCHINPUT extends org.lwjgl.system.Struct implements org.lwjgl.system.NativeResource {

    // ========== ПОЛЯ ==========
    public static final int SIZEOF;
    public static final int ALIGNOF;
    public static final int field189;
    public static final int field190;
    public static final int HSOURCE;
    public static final int DWID;
    public static final int DWFLAGS;
    public static final int DWMASK;
    public static final int DWTIME;
    public static final int DWEXTRAINFO;
    public static final int CXCONTACT;
    public static final int CYCONTACT;

    // ========== МЕТОДЫ ==========

    public TOUCHINPUT(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.windows.TOUCHINPUT.__checkContainer, org.lwjgl.system.Struct.<init>
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int sizeof() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int x() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.address, org.lwjgl.system.windows.TOUCHINPUT.nx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int y() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.address, org.lwjgl.system.windows.TOUCHINPUT.ny
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long hSource() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.address, org.lwjgl.system.windows.TOUCHINPUT.nhSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int dwID() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.address, org.lwjgl.system.windows.TOUCHINPUT.ndwID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int dwFlags() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.address, org.lwjgl.system.windows.TOUCHINPUT.ndwFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int dwMask() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.address, org.lwjgl.system.windows.TOUCHINPUT.ndwMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int dwTime() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.address, org.lwjgl.system.windows.TOUCHINPUT.ndwTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long dwExtraInfo() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.address, org.lwjgl.system.windows.TOUCHINPUT.ndwExtraInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int cxContact() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.address, org.lwjgl.system.windows.TOUCHINPUT.ncxContact
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int cyContact() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.address, org.lwjgl.system.windows.TOUCHINPUT.ncyContact
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT malloc() {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemAllocChecked, org.lwjgl.system.windows.TOUCHINPUT.wrap
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT calloc() {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemCallocChecked, org.lwjgl.system.windows.TOUCHINPUT.wrap
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT create() {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.BufferUtils.createByteBuffer, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.windows.TOUCHINPUT.wrap
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT create(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT createSafe(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT$Buffer malloc(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.__checkMalloc, org.lwjgl.system.MemoryUtil.nmemAllocChecked, org.lwjgl.system.windows.TOUCHINPUT.wrap
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT$Buffer calloc(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil.nmemCallocChecked, org.lwjgl.system.windows.TOUCHINPUT.wrap
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT$Buffer create(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.__create, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.windows.TOUCHINPUT.wrap
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT$Buffer create(long arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT$Buffer createSafe(long arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.windows.TOUCHINPUT.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT mallocStack() {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.windows.TOUCHINPUT.mallocStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT callocStack() {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.windows.TOUCHINPUT.callocStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT mallocStack(org.lwjgl.system.MemoryStack arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryStack.nmalloc, org.lwjgl.system.windows.TOUCHINPUT.wrap
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.ALIGNOF, org.lwjgl.system.windows.TOUCHINPUT.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT callocStack(org.lwjgl.system.MemoryStack arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.MemoryStack.ncalloc, org.lwjgl.system.windows.TOUCHINPUT.wrap
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.ALIGNOF, org.lwjgl.system.windows.TOUCHINPUT.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT$Buffer mallocStack(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.windows.TOUCHINPUT.mallocStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT$Buffer callocStack(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.windows.TOUCHINPUT.callocStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT$Buffer mallocStack(int arg0, org.lwjgl.system.MemoryStack arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.MemoryStack.nmalloc, org.lwjgl.system.windows.TOUCHINPUT.wrap
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.ALIGNOF, org.lwjgl.system.windows.TOUCHINPUT.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.windows.TOUCHINPUT$Buffer callocStack(int arg0, org.lwjgl.system.MemoryStack arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryStack.ncalloc, org.lwjgl.system.windows.TOUCHINPUT.wrap
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.ALIGNOF, org.lwjgl.system.windows.TOUCHINPUT.SIZEOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int method32(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.UNSAFE, org.lwjgl.system.windows.TOUCHINPUT.X
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int method33(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.UNSAFE, org.lwjgl.system.windows.TOUCHINPUT.Y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long nhSource(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memGetAddress
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.HSOURCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int ndwID(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.UNSAFE, org.lwjgl.system.windows.TOUCHINPUT.DWID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int ndwFlags(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.UNSAFE, org.lwjgl.system.windows.TOUCHINPUT.DWFLAGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int ndwMask(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.UNSAFE, org.lwjgl.system.windows.TOUCHINPUT.DWMASK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int ndwTime(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.UNSAFE, org.lwjgl.system.windows.TOUCHINPUT.DWTIME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long ndwExtraInfo(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memGetAddress
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.DWEXTRAINFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int ncxContact(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.UNSAFE, org.lwjgl.system.windows.TOUCHINPUT.CXCONTACT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int ncyContact(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: sun.misc.Unsafe.getInt
        // Доступ к полям: org.lwjgl.system.windows.TOUCHINPUT.UNSAFE, org.lwjgl.system.windows.TOUCHINPUT.CYCONTACT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
