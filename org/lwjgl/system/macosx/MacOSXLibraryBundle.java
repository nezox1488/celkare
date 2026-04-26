package org.lwjgl.system.macosx;

// Декомпилировано с демаппингом из: org/lwjgl/system/macosx/MacOSXLibraryBundle.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MacOSXLibraryBundle extends org.lwjgl.system.macosx.MacOSXLibrary {

    // ========== МЕТОДЫ ==========

    public MacOSXLibraryBundle(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.system.macosx.MacOSXLibrary.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.lwjgl.system.macosx.MacOSXLibraryBundle getWithIdentifier(java.lang.String arg0) {
        // Байткод инструкций: 88
        // Строковые константы: "Failed to retrieve bundle with..."
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackPush, org.lwjgl.system.MemoryStack.ASCII, org.lwjgl.system.macosx.MacOSXLibraryBundle.CString2CFString, org.lwjgl.system.macosx.CoreFoundation.CFBundleGetBundleWithIdentifier, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.macosx.MacOSXLibraryBundle create(java.lang.String arg0) {
        // Байткод инструкций: 109
        // Строковые константы: "Failed to create bundle: "
        // Числовые константы: 134217984
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackPush, org.lwjgl.system.MemoryStack.UTF8, org.lwjgl.system.macosx.MacOSXLibraryBundle.CString2CFString, org.lwjgl.system.macosx.CoreFoundation.CFURLCreateWithFileSystemPath, org.lwjgl.system.Checks.check и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPath() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getFunctionAddress(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.lwjgl.system.macosx.MacOSXLibraryBundle.CString2CFString, org.lwjgl.system.macosx.MacOSXLibraryBundle.address, org.lwjgl.system.macosx.CoreFoundation.CFBundleGetFunctionPointerForName, org.lwjgl.system.macosx.CoreFoundation.CFRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long CString2CFString(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.macosx.CoreFoundation.CFStringCreateWithCStringNoCopy, org.lwjgl.system.Checks.check
        // Доступ к полям: org.lwjgl.system.macosx.CoreFoundation.kCFAllocatorNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void free() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.system.macosx.MacOSXLibraryBundle.address, org.lwjgl.system.macosx.CoreFoundation.CFRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void $closeResource(java.lang.Throwable arg0, java.lang.AutoCloseable arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.AutoCloseable.close, java.lang.Throwable.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
