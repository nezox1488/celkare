package org.lwjgl.system.dyncall;

// Декомпилировано с демаппингом из: org/lwjgl/system/dyncall/DynCall.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DynCall {

    // ========== ПОЛЯ ==========
    public static final int DC_CALL_C_DEFAULT = 0;
    public static final int DC_CALL_C_ELLIPSIS = 100;
    public static final int DC_CALL_C_ELLIPSIS_VARARGS = 101;
    public static final int DC_CALL_C_X86_CDECL = 1;
    public static final int DC_CALL_C_X86_WIN32_STD = 2;
    public static final int DC_CALL_C_X86_WIN32_FAST_MS = 3;
    public static final int DC_CALL_C_X86_WIN32_FAST_GNU = 4;
    public static final int DC_CALL_C_X86_WIN32_THIS_MS = 5;
    public static final int DC_CALL_C_X86_WIN32_THIS_GNU = 6;
    public static final int DC_CALL_C_X64_WIN64 = 7;
    public static final int DC_CALL_C_X64_SYSV = 8;
    public static final int DC_CALL_C_PPC32_DARWIN = 9;
    public static final int DC_CALL_C_PPC32_OSX = 9;
    public static final int DC_CALL_C_ARM_ARM_EABI = 10;
    public static final int DC_CALL_C_ARM_THUMB_EABI = 11;
    public static final int DC_CALL_C_ARM_ARMHF = 30;
    public static final int DC_CALL_C_MIPS32_EABI = 12;
    public static final int DC_CALL_C_PPC32_SYSV = 13;
    public static final int DC_CALL_C_PPC32_LINUX = 13;
    public static final int DC_CALL_C_ARM_ARM = 14;
    public static final int DC_CALL_C_ARM_THUMB = 15;
    public static final int DC_CALL_C_MIPS32_O32 = 16;
    public static final int DC_CALL_C_MIPS64_N32 = 17;
    public static final int DC_CALL_C_MIPS64_N64 = 18;
    public static final int DC_CALL_C_X86_PLAN9 = 19;
    public static final int DC_CALL_C_SPARC32 = 20;
    public static final int DC_CALL_C_SPARC64 = 21;
    public static final int DC_CALL_C_ARM64 = 22;
    public static final int DC_CALL_C_PPC64 = 23;
    public static final int DC_CALL_C_PPC64_LINUX = 23;
    public static final int DC_CALL_SYS_DEFAULT = 200;
    public static final int DC_CALL_SYS_X86_INT80H_LINUX = 201;
    public static final int DC_CALL_SYS_X86_INT80H_BSD = 202;
    public static final int DC_CALL_SYS_PPC32 = 210;
    public static final int DC_CALL_SYS_PPC64 = 211;
    public static final int DC_ERROR_NONE = 0;
    public static final int DC_ERROR_UNSUPPORTED_MODE = -1;
    public static final int DC_TRUE = 1;
    public static final int DC_FALSE = 0;
    public static final char DC_SIGCHAR_VOID = 118;
    public static final char DC_SIGCHAR_BOOL = 66;
    public static final char DC_SIGCHAR_CHAR = 99;
    public static final char DC_SIGCHAR_UCHAR = 67;
    public static final char DC_SIGCHAR_SHORT = 115;
    public static final char DC_SIGCHAR_USHORT = 83;
    public static final char DC_SIGCHAR_INT = 105;
    public static final char DC_SIGCHAR_UINT = 73;
    public static final char DC_SIGCHAR_LONG = 106;
    public static final char DC_SIGCHAR_ULONG = 74;
    public static final char DC_SIGCHAR_LONGLONG = 108;
    public static final char DC_SIGCHAR_ULONGLONG = 76;
    public static final char DC_SIGCHAR_FLOAT = 102;
    public static final char DC_SIGCHAR_DOUBLE = 100;
    public static final char DC_SIGCHAR_POINTER = 112;
    public static final char DC_SIGCHAR_STRING = 90;
    public static final char DC_SIGCHAR_STRUCT = 84;
    public static final char DC_SIGCHAR_ENDARG = 41;

    // ========== МЕТОДЫ ==========

    protected DynCall() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long dcNewCallVM(long arg0);

    public static native void ndcFree(long arg0);

    public static void dcFree(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcFree
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcReset(long arg0);

    public static void dcReset(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcReset
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcMode(long arg0, int arg1);

    public static void dcMode(long arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcMode
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcArgBool(long arg0, int arg1);

    public static void dcArgBool(long arg0, boolean arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcArgBool
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcArgChar(long arg0, byte arg1);

    public static void dcArgChar(long arg0, byte arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcArgChar
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcArgShort(long arg0, short arg1);

    public static void dcArgShort(long arg0, short arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcArgShort
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcArgInt(long arg0, int arg1);

    public static void dcArgInt(long arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcArgInt
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcArgLong(long arg0, int arg1);

    public static void dcArgLong(long arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcArgLong
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcArgLongLong(long arg0, long arg1);

    public static void dcArgLongLong(long arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcArgLongLong
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcArgFloat(long arg0, float arg1);

    public static void dcArgFloat(long arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcArgFloat
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcArgDouble(long arg0, double arg1);

    public static void dcArgDouble(long arg0, double arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcArgDouble
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcArgPointer(long arg0, long arg1);

    public static void dcArgPointer(long arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcArgPointer
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcArgStruct(long arg0, long arg1, long arg2);

    public static void dcArgStruct(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcArgStruct
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcCallVoid(long arg0, long arg1);

    public static void dcCallVoid(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcCallVoid
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int ndcCallBool(long arg0, long arg1);

    public static boolean dcCallBool(long arg0, long arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcCallBool
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static native byte ndcCallChar(long arg0, long arg1);

    public static byte dcCallChar(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcCallChar
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native short ndcCallShort(long arg0, long arg1);

    public static short dcCallShort(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcCallShort
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int ndcCallInt(long arg0, long arg1);

    public static int dcCallInt(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcCallInt
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native int ndcCallLong(long arg0, long arg1);

    public static int dcCallLong(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcCallLong
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native long ndcCallLongLong(long arg0, long arg1);

    public static long dcCallLongLong(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcCallLongLong
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native float ndcCallFloat(long arg0, long arg1);

    public static float dcCallFloat(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcCallFloat
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static native double ndcCallDouble(long arg0, long arg1);

    public static double dcCallDouble(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcCallDouble
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static native long ndcCallPointer(long arg0, long arg1);

    public static long dcCallPointer(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcCallPointer
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void ndcCallStruct(long arg0, long arg1, long arg2, long arg3);

    public static void dcCallStruct(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcCallStruct
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native int ndcGetError(long arg0);

    public static int dcGetError(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcGetError
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static native long dcNewStruct(long arg0, int arg1);

    public static native void ndcStructField(long arg0, int arg1, int arg2, long arg3);

    public static void dcStructField(long arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcStructField
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcSubStruct(long arg0, long arg1, int arg2, long arg3);

    public static void dcSubStruct(long arg0, long arg1, int arg2, long arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcSubStruct
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native void ndcCloseStruct(long arg0);

    public static void dcCloseStruct(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcCloseStruct
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long ndcStructSize(long arg0);

    public static long dcStructSize(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcStructSize
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long ndcStructAlignment(long arg0);

    public static long dcStructAlignment(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcStructAlignment
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void ndcFreeStruct(long arg0);

    public static void dcFreeStruct(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.dyncall.DynCall.ndcFreeStruct
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long ndcDefineStruct(long arg0);

    public static long dcDefineStruct(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.dyncall.DynCall.ndcDefineStruct
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long dcDefineStruct(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.dyncall.DynCall.ndcDefineStruct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
