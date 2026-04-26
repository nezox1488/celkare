package com.viaversion.viaversion.protocol;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocol/ServerProtocolVersionRange.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ServerProtocolVersionRange implements com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion {

    // ========== ПОЛЯ ==========
    private final int lowestSupportedVersion;
    private final int highestSupportedVersion;
    private final com.viaversion.viaversion.libs.fastutil.ints.IntSortedSet supportedVersions;

    // ========== МЕТОДЫ ==========

    public ServerProtocolVersionRange(int arg0, int arg1, com.viaversion.viaversion.libs.fastutil.ints.IntSortedSet arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.protocol.ServerProtocolVersionRange.lowestSupportedVersion, com.viaversion.viaversion.protocol.ServerProtocolVersionRange.highestSupportedVersion, com.viaversion.viaversion.protocol.ServerProtocolVersionRange.supportedVersions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int lowestSupportedVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocol.ServerProtocolVersionRange.lowestSupportedVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int highestSupportedVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocol.ServerProtocolVersionRange.highestSupportedVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSortedSet supportedVersions() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocol.ServerProtocolVersionRange.supportedVersions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
