package com.viaversion.viaversion.api.command;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/command/ViaCommandSender.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ViaCommandSender {

    // ========== МЕТОДЫ ==========

    public abstract boolean hasPermission(java.lang.String arg0);

    public abstract void sendMessage(java.lang.String arg0);

    public abstract java.util.UUID getUUID();

    public abstract java.lang.String getName();

}
