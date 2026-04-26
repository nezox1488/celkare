package oshi.software.os.windows.nt;

// Декомпилировано с демаппингом из: oshi/software/os/windows/nt/OSNativeSystemInfo.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class OSNativeSystemInfo {

    // ========== ПОЛЯ ==========
    private com.sun.jna.platform.win32.WinBase$SYSTEM_INFO _si;

    // ========== МЕТОДЫ ==========

    public OSNativeSystemInfo() {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, com.sun.jna.platform.win32.WinBase$SYSTEM_INFO.<init>, com.sun.jna.platform.win32.Kernel32.GetSystemInfo, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Kernel32.GetCurrentProcess
        // Доступ к полям: oshi.software.os.windows.nt.OSNativeSystemInfo._si, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OSNativeSystemInfo(com.sun.jna.platform.win32.WinBase$SYSTEM_INFO arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: oshi.software.os.windows.nt.OSNativeSystemInfo._si
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getNumberOfProcessors() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$DWORD.intValue
        // Доступ к полям: oshi.software.os.windows.nt.OSNativeSystemInfo._si, com.sun.jna.platform.win32.WinBase$SYSTEM_INFO.dwNumberOfProcessors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
