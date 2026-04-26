package oshi.software.os.windows;

// Декомпилировано с демаппингом из: oshi/software/os/windows/WindowsHardwareAbstractionLayer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WindowsHardwareAbstractionLayer implements oshi.hardware.HardwareAbstractionLayer {

    // ========== ПОЛЯ ==========
    private oshi.hardware.Processor[] _processors;
    private oshi.hardware.Memory _memory;

    // ========== МЕТОДЫ ==========

    public WindowsHardwareAbstractionLayer() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: oshi.software.os.windows.WindowsHardwareAbstractionLayer._processors, oshi.software.os.windows.WindowsHardwareAbstractionLayer._memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public oshi.hardware.Memory getMemory() {
        // Байткод инструкций: 12
        // Вызовы методов: oshi.software.os.windows.nt.GlobalMemory.<init>
        // Доступ к полям: oshi.software.os.windows.WindowsHardwareAbstractionLayer._memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public oshi.hardware.Processor[] getProcessors() {
        // Байткод инструкций: 77
        // Строковые константы: "HARDWARE\DESCRIPTION\System\Ce...", "HARDWARE\DESCRIPTION\System\Ce...", "HARDWARE\DESCRIPTION\System\Ce..." и еще 3
        // Вызовы методов: java.util.ArrayList.<init>, com.sun.jna.platform.win32.Advapi32Util.registryGetKeys, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: oshi.software.os.windows.WindowsHardwareAbstractionLayer._processors, com.sun.jna.platform.win32.WinReg.HKEY_LOCAL_MACHINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
