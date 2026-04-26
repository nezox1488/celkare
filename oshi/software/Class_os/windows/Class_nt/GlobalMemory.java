package oshi.software.os.windows.nt;

// Декомпилировано с демаппингом из: oshi/software/os/windows/nt/GlobalMemory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class GlobalMemory implements oshi.hardware.Memory {

    // ========== ПОЛЯ ==========
    com.sun.jna.platform.win32.WinBase$MEMORYSTATUSEX _memory;

    // ========== МЕТОДЫ ==========

    public GlobalMemory() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, com.sun.jna.platform.win32.WinBase$MEMORYSTATUSEX.<init>, com.sun.jna.platform.win32.Kernel32.GlobalMemoryStatusEx, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: oshi.software.os.windows.nt.GlobalMemory._memory, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getAvailable() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$DWORDLONG.longValue
        // Доступ к полям: oshi.software.os.windows.nt.GlobalMemory._memory, com.sun.jna.platform.win32.WinBase$MEMORYSTATUSEX.ullAvailPhys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getTotal() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$DWORDLONG.longValue
        // Доступ к полям: oshi.software.os.windows.nt.GlobalMemory._memory, com.sun.jna.platform.win32.WinBase$MEMORYSTATUSEX.ullTotalPhys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
