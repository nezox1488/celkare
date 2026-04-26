package com.viaversion.viaversion.api.protocol.version;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/protocol/version/ServerProtocolVersion.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ServerProtocolVersion {

    // ========== МЕТОДЫ ==========

    public abstract int lowestSupportedVersion();

    public abstract int highestSupportedVersion();

    public abstract com.viaversion.viaversion.libs.fastutil.ints.IntSortedSet supportedVersions();

    public boolean isKnown() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion.lowestSupportedVersion, com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion.highestSupportedVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
