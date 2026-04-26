package oshi.software.os.windows;

// Декомпилировано с демаппингом из: oshi/software/os/windows/WindowsOperatingSystem.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WindowsOperatingSystem implements oshi.software.os.OperatingSystem {

    // ========== ПОЛЯ ==========
    private oshi.software.os.OperatingSystemVersion _version;

    // ========== МЕТОДЫ ==========

    public WindowsOperatingSystem() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: oshi.software.os.windows.WindowsOperatingSystem._version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public oshi.software.os.OperatingSystemVersion getVersion() {
        // Байткод инструкций: 12
        // Вызовы методов: oshi.software.os.windows.nt.OSVersionInfoEx.<init>
        // Доступ к полям: oshi.software.os.windows.WindowsOperatingSystem._version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFamily() {
        // Байткод инструкций: 2
        // Строковые константы: "Windows"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getManufacturer() {
        // Байткод инструкций: 2
        // Строковые константы: "Microsoft"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 31
        // Строковые константы: " ", " "
        // Вызовы методов: java.lang.StringBuilder.<init>, oshi.software.os.windows.WindowsOperatingSystem.getManufacturer, java.lang.StringBuilder.append, oshi.software.os.windows.WindowsOperatingSystem.getFamily, oshi.software.os.windows.WindowsOperatingSystem.getVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
