package org.lwjgl.system.macosx;

// Декомпилировано с демаппингом из: org/lwjgl/system/macosx/CoreFoundation.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CoreFoundation {

    // ========== ПОЛЯ ==========
    public static final byte TRUE = 1;
    public static final byte FALSE = 0;
    public static final int kCFStringEncodingMacRoman = 0;
    public static final int kCFStringEncodingWindowsLatin1 = 1280;
    public static final int kCFStringEncodingISOLatin1 = 513;
    public static final int kCFStringEncodingNextStepLatin = 2817;
    public static final int kCFStringEncodingASCII = 1536;
    public static final int kCFStringEncodingUnicode = 256;
    public static final int kCFStringEncodingUTF8 = 134217984;
    public static final int kCFStringEncodingNonLossyASCII = 3071;
    public static final int kCFStringEncodingUTF16 = 256;
    public static final int kCFStringEncodingUTF16BE = 268435712;
    public static final int kCFStringEncodingUTF16LE = 335544576;
    public static final int kCFStringEncodingUTF32 = 201326848;
    public static final int kCFStringEncodingUTF32BE = 402653440;
    public static final int kCFStringEncodingUTF32LE = 469762304;
    public static final int kCFURLPOSIXPathStyle = 0;
    public static final int kCFURLHFSPathStyle = 1;
    public static final int kCFURLWindowsPathStyle = 2;
    public static final long kCFAllocatorDefault;
    public static final long kCFAllocatorSystemDefault;
    public static final long kCFAllocatorMalloc;
    public static final long kCFAllocatorMallocZone;
    public static final long kCFAllocatorNull;
    public static final long kCFAllocatorUseContext;

    // ========== МЕТОДЫ ==========

    protected CoreFoundation() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native long kCFAllocatorDefault();

    private static native long kCFAllocatorSystemDefault();

    private static native long kCFAllocatorMalloc();

    private static native long kCFAllocatorMallocZone();

    private static native long kCFAllocatorNull();

    private static native long kCFAllocatorUseContext();

    public static native long nCFRetain(long arg0);

    public static long CFRetain(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.macosx.CoreFoundation.nCFRetain
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native void nCFRelease(long arg0);

    public static void CFRelease(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.macosx.CoreFoundation.nCFRelease
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static native long nCFBundleCreate(long arg0, long arg1);

    public static long CFBundleCreate(long arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.macosx.CoreFoundation.nCFBundleCreate
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nCFBundleGetBundleWithIdentifier(long arg0);

    public static long CFBundleGetBundleWithIdentifier(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.macosx.CoreFoundation.nCFBundleGetBundleWithIdentifier
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nCFBundleGetFunctionPointerForName(long arg0, long arg1);

    public static long CFBundleGetFunctionPointerForName(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.macosx.CoreFoundation.nCFBundleGetFunctionPointerForName
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nCFStringCreateWithCString(long arg0, long arg1, int arg2);

    public static long CFStringCreateWithCString(long arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.CoreFoundation.nCFStringCreateWithCString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nCFStringCreateWithCStringNoCopy(long arg0, long arg1, int arg2, long arg3);

    public static long CFStringCreateWithCStringNoCopy(long arg0, java.nio.ByteBuffer arg1, int arg2, long arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.macosx.CoreFoundation.nCFStringCreateWithCStringNoCopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static native long nCFURLCreateWithFileSystemPath(long arg0, long arg1, long arg2, boolean arg3);

    public static long CFURLCreateWithFileSystemPath(long arg0, long arg1, long arg2, boolean arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.macosx.CoreFoundation.nCFURLCreateWithFileSystemPath
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
