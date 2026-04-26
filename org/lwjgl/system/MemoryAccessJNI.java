package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/MemoryAccessJNI.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MemoryAccessJNI {

    // ========== ПОЛЯ ==========
    static final long malloc;
    static final long calloc;
    static final long realloc;
    static final long free;
    static final long aligned_alloc;
    static final long aligned_free;

    // ========== МЕТОДЫ ==========

    private MemoryAccessJNI() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static native int getPointerSize();

    private static native long malloc();

    private static native long calloc();

    private static native long realloc();

    private static native long free();

    private static native long aligned_alloc();

    private static native long aligned_free();

    static native byte ngetByte(long arg0);

    static byte getByte(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryAccessJNI.ngetByte
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static native short ngetShort(long arg0);

    static short getShort(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryAccessJNI.ngetShort
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static native int ngetInt(long arg0);

    static int getInt(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryAccessJNI.ngetInt
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static native long ngetLong(long arg0);

    static long getLong(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryAccessJNI.ngetLong
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static native float ngetFloat(long arg0);

    static float getFloat(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryAccessJNI.ngetFloat
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static native double ngetDouble(long arg0);

    static double getDouble(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryAccessJNI.ngetDouble
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static native long ngetAddress(long arg0);

    static long getAddress(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryAccessJNI.ngetAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static native void nputByte(long arg0, byte arg1);

    static void putByte(long arg0, byte arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryAccessJNI.nputByte
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static native void nputShort(long arg0, short arg1);

    static void putShort(long arg0, short arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryAccessJNI.nputShort
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static native void nputInt(long arg0, int arg1);

    static void putInt(long arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryAccessJNI.nputInt
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static native void nputLong(long arg0, long arg1);

    static void putLong(long arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryAccessJNI.nputLong
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static native void nputFloat(long arg0, float arg1);

    static void putFloat(long arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryAccessJNI.nputFloat
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static native void nputDouble(long arg0, double arg1);

    static void putDouble(long arg0, double arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryAccessJNI.nputDouble
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static native void nputAddress(long arg0, long arg1);

    static void putAddress(long arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryAccessJNI.nputAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
