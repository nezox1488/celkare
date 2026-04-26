package oshi.software.os.linux;

// Декомпилировано с демаппингом из: oshi/software/os/linux/LinuxOperatingSystem.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class LinuxOperatingSystem implements oshi.software.os.OperatingSystem {

    // ========== ПОЛЯ ==========
    private oshi.software.os.OperatingSystemVersion _version;
    private java.lang.String _family;

    // ========== МЕТОДЫ ==========

    public LinuxOperatingSystem() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: oshi.software.os.linux.LinuxOperatingSystem._version, oshi.software.os.linux.LinuxOperatingSystem._family
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFamily() {
        // Байткод инструкций: 56
        // Строковые константы: "/etc/os-release", "", "\n" и еще 4
        // Вызовы методов: java.io.FileReader.<init>, java.util.Scanner.<init>, java.util.Scanner.useDelimiter, java.util.Scanner.hasNext, java.util.Scanner.next и другие...
        // Доступ к полям: oshi.software.os.linux.LinuxOperatingSystem._family
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getManufacturer() {
        // Байткод инструкций: 2
        // Строковые константы: "GNU/Linux"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public oshi.software.os.OperatingSystemVersion getVersion() {
        // Байткод инструкций: 12
        // Вызовы методов: oshi.software.os.linux.proc.OSVersionInfoEx.<init>
        // Доступ к полям: oshi.software.os.linux.LinuxOperatingSystem._version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 31
        // Строковые константы: " ", " "
        // Вызовы методов: java.lang.StringBuilder.<init>, oshi.software.os.linux.LinuxOperatingSystem.getManufacturer, java.lang.StringBuilder.append, oshi.software.os.linux.LinuxOperatingSystem.getFamily, oshi.software.os.linux.LinuxOperatingSystem.getVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
