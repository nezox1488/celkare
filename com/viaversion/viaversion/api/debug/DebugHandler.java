package com.viaversion.viaversion.api.debug;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/debug/DebugHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface DebugHandler {

    // ========== МЕТОДЫ ==========

    public abstract boolean enabled();

    public abstract void setEnabled(boolean arg0);

    public abstract void addPacketTypeNameToLog(java.lang.String arg0);

    public abstract void addPacketTypeToLog(com.viaversion.viaversion.api.protocol.packet.PacketType arg0);

    public abstract boolean removePacketTypeNameToLog(java.lang.String arg0);

    public abstract void clearPacketTypesToLog();

    public abstract boolean logPostPacketTransform();

    public abstract void setLogPostPacketTransform(boolean arg0);

    public abstract boolean shouldLog(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, com.viaversion.viaversion.api.protocol.packet.Direction arg1);

    public void enableAndLogIds(com.viaversion.viaversion.api.protocol.packet.PacketType[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.api.debug.DebugHandler.setEnabled, com.viaversion.viaversion.api.debug.DebugHandler.addPacketTypeToLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
