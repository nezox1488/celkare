package com.viaversion.viaversion.api.protocol.version;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/protocol/version/BlockedProtocolVersions.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface BlockedProtocolVersions {

    // ========== МЕТОДЫ ==========

    public abstract boolean contains(int arg0);

    public abstract int blocksBelow();

    public abstract int blocksAbove();

    public abstract com.viaversion.viaversion.libs.fastutil.ints.IntSet singleBlockedVersions();

}
