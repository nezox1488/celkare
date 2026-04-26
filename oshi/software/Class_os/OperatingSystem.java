package oshi.software.os;

// Декомпилировано с демаппингом из: oshi/software/os/OperatingSystem.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface OperatingSystem {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getFamily();

    public abstract java.lang.String getManufacturer();

    public abstract oshi.software.os.OperatingSystemVersion getVersion();

}
