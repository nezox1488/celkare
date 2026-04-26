package org.lwjgl.system.linux;

// Декомпилировано с демаппингом из: org/lwjgl/system/linux/DynamicLinkLoader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DynamicLinkLoader {

    // ========== ПОЛЯ ==========
    public static final int RTLD_LAZY = 1;
    public static final int RTLD_NOW = 2;
    public static final int RTLD_BINDING_MASK = 3;
    public static final int RTLD_NOLOAD = 4;
    public static final int RTLD_DEEPBIND = 8;
    public static final int RTLD_GLOBAL = 256;
    public static final int RTLD_LOCAL = 0;
    public static final int RTLD_NODELETE = 4096;

    // ========== МЕТОДЫ ==========

    protected DynamicLinkLoader() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long ndlopen(long arg0, int arg1);

    public static long dlopen(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1Safe, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.linux.DynamicLinkLoader.ndlopen
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long dlopen(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCIISafe, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.linux.DynamicLinkLoader.ndlopen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long ndlerror();

    public static java.lang.String dlerror() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.linux.DynamicLinkLoader.ndlerror, org.lwjgl.system.MemoryUtil.memASCIISafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static native long ndlsym(long arg0, long arg1);

    public static long dlsym(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.linux.DynamicLinkLoader.ndlsym
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long dlsym(long arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native int ndlclose(long arg0);

    public static int dlclose(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.linux.DynamicLinkLoader.ndlclose
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
