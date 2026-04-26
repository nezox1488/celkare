package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Kernel32Util.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class Kernel32Util implements com.sun.jna.platform.win32.WinDef {

    // ========== МЕТОДЫ ==========

    public Kernel32Util() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getComputerName() {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Kernel32.GetComputerName, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.Native.toString
        // Доступ к полям: com.sun.jna.platform.win32.WinBase.MAX_COMPUTERNAME_LENGTH, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String formatMessageFromHR(com.sun.jna.platform.win32.WinNT$HRESULT arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "w32.ascii"
        // Вызовы методов: com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.platform.win32.WinNT$HRESULT.intValue, com.sun.jna.platform.win32.Kernel32.FormatMessage, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.LastErrorException.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String formatMessageFromLastErrorCode(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.win32.W32Errors.HRESULT_FROM_WIN32, com.sun.jna.platform.win32.Kernel32Util.formatMessageFromHR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getTempPath() {
        // Байткод инструкций: 25
        // Числовые константы: 260
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$DWORD.<init>, com.sun.jna.platform.win32.WinDef$DWORD.intValue, com.sun.jna.platform.win32.Kernel32.GetTempPath, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void deleteFile(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.jna.platform.win32.Kernel32.DeleteFile, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String[] getLogicalDriveStrings() {
        // Байткод инструкций: 85
        // Строковые константы: "", ""
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$DWORD.<init>, com.sun.jna.platform.win32.Kernel32.GetLogicalDriveStrings, com.sun.jna.platform.win32.WinDef$DWORD.intValue, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getFileAttributes(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.jna.platform.win32.Kernel32.GetFileAttributes, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
