package oshi;

// Декомпилировано с демаппингом из: oshi/SystemInfo.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SystemInfo {

    // ========== ПОЛЯ ==========
    private oshi.software.os.OperatingSystem _os;
    private oshi.hardware.HardwareAbstractionLayer _hardware;
    private oshi.PlatformEnum currentPlatformEnum;

    // ========== МЕТОДЫ ==========

    public SystemInfo() {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Object.<init>, com.sun.jna.Platform.isWindows, com.sun.jna.Platform.isLinux, com.sun.jna.Platform.isMac
        // Доступ к полям: oshi.SystemInfo._os, oshi.SystemInfo._hardware, oshi.PlatformEnum.WINDOWS, oshi.SystemInfo.currentPlatformEnum, oshi.PlatformEnum.LINUX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public oshi.software.os.OperatingSystem getOperatingSystem() {
        // Байткод инструкций: 47
        // Строковые константы: "Operating system not supported..."
        // Вызовы методов: oshi.PlatformEnum.ordinal, oshi.software.os.windows.WindowsOperatingSystem.<init>, oshi.software.os.linux.LinuxOperatingSystem.<init>, oshi.software.os.mac.MacOperatingSystem.<init>, java.lang.StringBuilder.<init>
        // Доступ к полям: oshi.SystemInfo._os, oshi.SystemInfo$1.$SwitchMap$oshi$PlatformEnum, oshi.SystemInfo.currentPlatformEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public oshi.hardware.HardwareAbstractionLayer getHardware() {
        // Байткод инструкций: 47
        // Строковые константы: "Operating system not supported..."
        // Вызовы методов: oshi.PlatformEnum.ordinal, oshi.software.os.windows.WindowsHardwareAbstractionLayer.<init>, oshi.software.os.linux.LinuxHardwareAbstractionLayer.<init>, oshi.software.os.mac.MacHardwareAbstractionLayer.<init>, java.lang.StringBuilder.<init>
        // Доступ к полям: oshi.SystemInfo._hardware, oshi.SystemInfo$1.$SwitchMap$oshi$PlatformEnum, oshi.SystemInfo.currentPlatformEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
