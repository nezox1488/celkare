package oshi.software.os.mac.local;

// Декомпилировано с демаппингом из: oshi/software/os/mac/local/GlobalMemory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class GlobalMemory implements oshi.hardware.Memory {

    // ========== ПОЛЯ ==========
    private long totalMemory;

    // ========== МЕТОДЫ ==========

    public GlobalMemory() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: oshi.software.os.mac.local.GlobalMemory.totalMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getAvailable() {
        // Байткод инструкций: 67
        // Строковые константы: "vm_stat", "Pages free:", ":\s+" и еще 6
        // Числовые константы: 4096
        // Вызовы методов: oshi.util.ExecutingCommand.runNative, java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.String.startsWith и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getTotal() {
        // Байткод инструкций: 17
        // Строковые константы: "sysctl -n hw.memsize"
        // Вызовы методов: oshi.util.ExecutingCommand.getFirstAnswer, java.lang.Long.<init>, java.lang.Long.longValue
        // Доступ к полям: oshi.software.os.mac.local.GlobalMemory.totalMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
