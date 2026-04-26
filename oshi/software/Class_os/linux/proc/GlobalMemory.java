package oshi.software.os.linux.proc;

// Декомпилировано с демаппингом из: oshi/software/os/linux/proc/GlobalMemory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class GlobalMemory implements oshi.hardware.Memory {

    // ========== ПОЛЯ ==========
    private long totalMemory;

    // ========== МЕТОДЫ ==========

    public GlobalMemory() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: oshi.software.os.linux.proc.GlobalMemory.totalMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getAvailable() {
        // Байткод инструкций: 77
        // Строковые константы: "/proc/meminfo", "\n", "MemFree:" и еще 4
        // Числовые константы: 1024
        // Вызовы методов: java.io.FileReader.<init>, java.util.Scanner.<init>, java.util.Scanner.useDelimiter, java.util.Scanner.hasNext, java.util.Scanner.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getTotal() {
        // Байткод инструкций: 77
        // Строковые константы: "/proc/meminfo", "\n", "MemTotal:" и еще 2
        // Числовые константы: 1024
        // Вызовы методов: java.io.FileReader.<init>, java.util.Scanner.<init>, java.util.Scanner.useDelimiter, java.util.Scanner.hasNext, java.util.Scanner.next и другие...
        // Доступ к полям: oshi.software.os.linux.proc.GlobalMemory.totalMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
