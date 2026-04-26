package com.sun.prism.d3d;

// Декомпилировано с демаппингом из: com/sun/prism/d3d/D3DDriverInformation.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class D3DDriverInformation {

    // ========== ПОЛЯ ==========
    public java.lang.String deviceName;
    public java.lang.String deviceDescription;
    public java.lang.String driverName;
    public java.lang.String warningMessage;
    public int product;
    public int version;
    public int subVersion;
    public int buildID;
    public int psVersionMajor;
    public int psVersionMinor;
    public int maxSamples;
    public int vendorID;
    public int deviceID;
    public int subSysId;
    public int osMajorVersion;
    public int osMinorVersion;
    public int osBuildNumber;

    // ========== МЕТОДЫ ==========

    D3DDriverInformation() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.prism.d3d.D3DDriverInformation.maxSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getDriverVersion() {
        // Байткод инструкций: 29
        // Строковые константы: "%d.%d.%d.%d"
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format
        // Доступ к полям: com.sun.prism.d3d.D3DDriverInformation.product, com.sun.prism.d3d.D3DDriverInformation.version, com.sun.prism.d3d.D3DDriverInformation.subVersion, com.sun.prism.d3d.D3DDriverInformation.buildID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDeviceID() {
        // Байткод инструкций: 23
        // Строковые константы: "ven_%04X, dev_%04X, subsys_%08..."
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format
        // Доступ к полям: com.sun.prism.d3d.D3DDriverInformation.vendorID, com.sun.prism.d3d.D3DDriverInformation.deviceID, com.sun.prism.d3d.D3DDriverInformation.subSysId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getOsVersion() {
        // Байткод инструкций: 41
        // Строковые константы: "Windows Vista", "Windows 7", "Windows 8.0" и еще 4
        // Доступ к полям: com.sun.prism.d3d.D3DDriverInformation.osMajorVersion, com.sun.prism.d3d.D3DDriverInformation.osMinorVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
