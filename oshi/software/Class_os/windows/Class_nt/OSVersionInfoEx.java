package oshi.software.os.windows.nt;

// Декомпилировано с демаппингом из: oshi/software/os/windows/nt/OSVersionInfoEx.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class OSVersionInfoEx implements oshi.software.os.OperatingSystemVersion {

    // ========== ПОЛЯ ==========
    private com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX _versionInfo;

    // ========== МЕТОДЫ ==========

    public OSVersionInfoEx() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.<init>, com.sun.jna.platform.win32.Kernel32.GetVersionEx, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: oshi.software.os.windows.nt.OSVersionInfoEx._versionInfo, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMajor() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$DWORD.intValue
        // Доступ к полям: oshi.software.os.windows.nt.OSVersionInfoEx._versionInfo, com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.dwMajorVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMinor() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$DWORD.intValue
        // Доступ к полям: oshi.software.os.windows.nt.OSVersionInfoEx._versionInfo, com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.dwMinorVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBuildNumber() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$DWORD.intValue
        // Доступ к полям: oshi.software.os.windows.nt.OSVersionInfoEx._versionInfo, com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.dwBuildNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPlatformId() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$DWORD.intValue
        // Доступ к полям: oshi.software.os.windows.nt.OSVersionInfoEx._versionInfo, com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.dwPlatformId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getServicePack() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Native.toString
        // Доступ к полям: oshi.software.os.windows.nt.OSVersionInfoEx._versionInfo, com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.szCSDVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getSuiteMask() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$WORD.intValue
        // Доступ к полям: oshi.software.os.windows.nt.OSVersionInfoEx._versionInfo, com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.wSuiteMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getProductType() {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.windows.nt.OSVersionInfoEx._versionInfo, com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.wProductType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 366
        // Строковые константы: "8.1", "Server 2012 R2", "8" и еще 23
        // Вызовы методов: oshi.software.os.windows.nt.OSVersionInfoEx.getPlatformId, oshi.software.os.windows.nt.OSVersionInfoEx.getMajor, oshi.software.os.windows.nt.OSVersionInfoEx.getMinor, oshi.software.os.windows.nt.OSVersionInfoEx.getProductType, com.sun.jna.platform.win32.User32.GetSystemMetrics и другие...
        // Доступ к полям: com.sun.jna.platform.win32.User32.INSTANCE, com.sun.jna.platform.win32.WinReg.HKEY_LOCAL_MACHINE, oshi.software.os.windows.nt.OSVersionInfoEx._versionInfo, com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.wServicePackMajor, com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.szCSDVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public OSVersionInfoEx(com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: oshi.software.os.windows.nt.OSVersionInfoEx._versionInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
