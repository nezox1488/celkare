package oshi.software.os.linux;

// Декомпилировано с демаппингом из: oshi/software/os/linux/LinuxHardwareAbstractionLayer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class LinuxHardwareAbstractionLayer implements oshi.hardware.HardwareAbstractionLayer {

    // ========== ПОЛЯ ==========
    private static final java.lang.String SEPARATOR = "\s+:\s";
    private oshi.hardware.Processor[] _processors;
    private oshi.hardware.Memory _memory;

    // ========== МЕТОДЫ ==========

    public LinuxHardwareAbstractionLayer() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: oshi.software.os.linux.LinuxHardwareAbstractionLayer._processors, oshi.software.os.linux.LinuxHardwareAbstractionLayer._memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public oshi.hardware.Memory getMemory() {
        // Байткод инструкций: 12
        // Вызовы методов: oshi.software.os.linux.proc.GlobalMemory.<init>
        // Доступ к полям: oshi.software.os.linux.LinuxHardwareAbstractionLayer._memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public oshi.hardware.Processor[] getProcessors() {
        // Байткод инструкций: 199
        // Строковые константы: "/proc/cpuinfo", "Problem with: /proc/cpuinfo", "\n" и еще 15
        // Вызовы методов: java.util.ArrayList.<init>, java.io.FileReader.<init>, java.util.Scanner.<init>, java.io.PrintStream.println, java.io.FileNotFoundException.getMessage и другие...
        // Доступ к полям: oshi.software.os.linux.LinuxHardwareAbstractionLayer._processors, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
