package com.viaversion.viaversion.protocol;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocol/BlockedProtocolVersionsImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BlockedProtocolVersionsImpl implements com.viaversion.viaversion.api.protocol.version.BlockedProtocolVersions {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.ints.IntSet singleBlockedVersions;
    private final int blocksBelow;
    private final int blocksAbove;

    // ========== МЕТОДЫ ==========

    public BlockedProtocolVersionsImpl(com.viaversion.viaversion.libs.fastutil.ints.IntSet arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.protocol.BlockedProtocolVersionsImpl.singleBlockedVersions, com.viaversion.viaversion.protocol.BlockedProtocolVersionsImpl.blocksBelow, com.viaversion.viaversion.protocol.BlockedProtocolVersionsImpl.blocksAbove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(int arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSet.contains
        // Доступ к полям: com.viaversion.viaversion.protocol.BlockedProtocolVersionsImpl.blocksBelow, com.viaversion.viaversion.protocol.BlockedProtocolVersionsImpl.blocksAbove, com.viaversion.viaversion.protocol.BlockedProtocolVersionsImpl.singleBlockedVersions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int blocksBelow() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocol.BlockedProtocolVersionsImpl.blocksBelow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int blocksAbove() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocol.BlockedProtocolVersionsImpl.blocksAbove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSet singleBlockedVersions() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocol.BlockedProtocolVersionsImpl.singleBlockedVersions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
