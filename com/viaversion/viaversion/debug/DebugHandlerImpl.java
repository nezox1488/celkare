package com.viaversion.viaversion.debug;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/debug/DebugHandlerImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class DebugHandlerImpl implements com.viaversion.viaversion.api.debug.DebugHandler {

    // ========== ПОЛЯ ==========
    private final java.util.Set packetTypesToLog;
    private final com.viaversion.viaversion.libs.fastutil.ints.IntSet clientboundPacketIdsToLog;
    private final com.viaversion.viaversion.libs.fastutil.ints.IntSet serverboundPacketIdsToLog;
    private boolean logPostPacketTransform;
    private boolean enabled;

    // ========== МЕТОДЫ ==========

    public DebugHandlerImpl() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.<init>
        // Доступ к полям: com.viaversion.viaversion.debug.DebugHandlerImpl.packetTypesToLog, com.viaversion.viaversion.debug.DebugHandlerImpl.clientboundPacketIdsToLog, com.viaversion.viaversion.debug.DebugHandlerImpl.serverboundPacketIdsToLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean enabled() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.debug.DebugHandlerImpl.enabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEnabled(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.debug.DebugHandlerImpl.enabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addPacketTypeNameToLog(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Set.add
        // Доступ к полям: com.viaversion.viaversion.debug.DebugHandlerImpl.packetTypesToLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addPacketTypeToLog(com.viaversion.viaversion.api.protocol.packet.PacketType arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketType.direction, com.viaversion.viaversion.api.protocol.packet.PacketType.getId, com.viaversion.viaversion.libs.fastutil.ints.IntSet.add
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.Direction.SERVERBOUND, com.viaversion.viaversion.debug.DebugHandlerImpl.serverboundPacketIdsToLog, com.viaversion.viaversion.debug.DebugHandlerImpl.clientboundPacketIdsToLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean removePacketTypeNameToLog(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Set.remove
        // Доступ к полям: com.viaversion.viaversion.debug.DebugHandlerImpl.packetTypesToLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clearPacketTypesToLog() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Set.clear
        // Доступ к полям: com.viaversion.viaversion.debug.DebugHandlerImpl.packetTypesToLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean logPostPacketTransform() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.debug.DebugHandlerImpl.logPostPacketTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setLogPostPacketTransform(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.debug.DebugHandlerImpl.logPostPacketTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean shouldLog(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, com.viaversion.viaversion.api.protocol.packet.Direction arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.Set.isEmpty, com.viaversion.viaversion.libs.fastutil.ints.IntSet.isEmpty, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.getPacketType, com.viaversion.viaversion.api.protocol.packet.PacketType.getName, java.util.Set.contains
        // Доступ к полям: com.viaversion.viaversion.debug.DebugHandlerImpl.packetTypesToLog, com.viaversion.viaversion.debug.DebugHandlerImpl.serverboundPacketIdsToLog, com.viaversion.viaversion.debug.DebugHandlerImpl.clientboundPacketIdsToLog, com.viaversion.viaversion.api.protocol.packet.Direction.SERVERBOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
