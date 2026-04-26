package oshi.software.os.mac.local;

// Декомпилировано с демаппингом из: oshi/software/os/mac/local/OSVersionInfoEx.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class OSVersionInfoEx implements oshi.software.os.OperatingSystemVersion {

    // ========== ПОЛЯ ==========
    private java.lang.String _version;
    private java.lang.String _codeName;
    private java.lang.String version;
    private java.lang.String _buildNumber;

    // ========== МЕТОДЫ ==========

    public OSVersionInfoEx() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: oshi.software.os.mac.local.OSVersionInfoEx._version, oshi.software.os.mac.local.OSVersionInfoEx._codeName, oshi.software.os.mac.local.OSVersionInfoEx.version, oshi.software.os.mac.local.OSVersionInfoEx._buildNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getVersion() {
        // Байткод инструкций: 11
        // Строковые константы: "sw_vers -productVersion"
        // Вызовы методов: oshi.util.ExecutingCommand.getFirstAnswer
        // Доступ к полям: oshi.software.os.mac.local.OSVersionInfoEx._version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setVersion(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.mac.local.OSVersionInfoEx._version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getCodeName() {
        // Байткод инструкций: 184
        // Строковые константы: "10.0", "10.0.", "Cheetah" и еще 30
        // Вызовы методов: oshi.software.os.mac.local.OSVersionInfoEx.getVersion, java.lang.String.equals, java.lang.String.startsWith и другие...
        // Доступ к полям: oshi.software.os.mac.local.OSVersionInfoEx._codeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCodeName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.mac.local.OSVersionInfoEx._codeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getBuildNumber() {
        // Байткод инструкций: 11
        // Строковые константы: "sw_vers -buildVersion"
        // Вызовы методов: oshi.util.ExecutingCommand.getFirstAnswer
        // Доступ к полям: oshi.software.os.mac.local.OSVersionInfoEx._buildNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBuildNumber(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: oshi.software.os.mac.local.OSVersionInfoEx._buildNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: " (", ") build "
        // Вызовы методов: java.lang.StringBuilder.<init>, oshi.software.os.mac.local.OSVersionInfoEx.getVersion, java.lang.StringBuilder.append, oshi.software.os.mac.local.OSVersionInfoEx.getCodeName, oshi.software.os.mac.local.OSVersionInfoEx.getBuildNumber
        // Доступ к полям: oshi.software.os.mac.local.OSVersionInfoEx.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
