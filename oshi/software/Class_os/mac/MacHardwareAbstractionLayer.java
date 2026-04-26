package oshi.software.os.mac;

// Декомпилировано с демаппингом из: oshi/software/os/mac/MacHardwareAbstractionLayer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class MacHardwareAbstractionLayer implements oshi.hardware.HardwareAbstractionLayer {

    // ========== ПОЛЯ ==========
    private oshi.hardware.Processor[] _processors;
    private oshi.hardware.Memory _memory;

    // ========== МЕТОДЫ ==========

    public MacHardwareAbstractionLayer() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public oshi.hardware.Processor[] getProcessors() {
        // Байткод инструкций: 40
        // Строковые константы: "sysctl -n hw.logicalcpu"
        // Вызовы методов: java.util.ArrayList.<init>, oshi.util.ExecutingCommand.getFirstAnswer, java.lang.Integer.<init>, java.lang.Integer.intValue, oshi.software.os.mac.local.CentralProcessor.<init>
        // Доступ к полям: oshi.software.os.mac.MacHardwareAbstractionLayer._processors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public oshi.hardware.Memory getMemory() {
        // Байткод инструкций: 12
        // Вызовы методов: oshi.software.os.mac.local.GlobalMemory.<init>
        // Доступ к полям: oshi.software.os.mac.MacHardwareAbstractionLayer._memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
