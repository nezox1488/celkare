package oshi.software.os.mac;

// Декомпилировано с демаппингом из: oshi/software/os/mac/MacOperatingSystem.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class MacOperatingSystem implements oshi.software.os.OperatingSystem {

    // ========== ПОЛЯ ==========
    private java.lang.String _family;
    private oshi.software.os.OperatingSystemVersion _version;

    // ========== МЕТОДЫ ==========

    public MacOperatingSystem() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: oshi.software.os.mac.MacOperatingSystem._version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public oshi.software.os.OperatingSystemVersion getVersion() {
        // Байткод инструкций: 12
        // Вызовы методов: oshi.software.os.mac.local.OSVersionInfoEx.<init>
        // Доступ к полям: oshi.software.os.mac.MacOperatingSystem._version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFamily() {
        // Байткод инструкций: 11
        // Строковые константы: "sw_vers -productName"
        // Вызовы методов: oshi.util.ExecutingCommand.getFirstAnswer
        // Доступ к полям: oshi.software.os.mac.MacOperatingSystem._family
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getManufacturer() {
        // Байткод инструкций: 2
        // Строковые константы: "Apple"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 31
        // Строковые константы: " ", " "
        // Вызовы методов: java.lang.StringBuilder.<init>, oshi.software.os.mac.MacOperatingSystem.getManufacturer, java.lang.StringBuilder.append, oshi.software.os.mac.MacOperatingSystem.getFamily, oshi.software.os.mac.MacOperatingSystem.getVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
