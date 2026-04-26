package com.viaversion.viaversion.protocol;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocol/ProtocolPipelineImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ProtocolPipelineImpl extends com.viaversion.viaversion.api.protocol.AbstractSimpleProtocol implements com.viaversion.viaversion.api.protocol.ProtocolPipeline {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.connection.UserConnection userConnection;
    private java.util.List protocolList;
    private java.util.Set protocolSet;

    // ========== МЕТОДЫ ==========

    public ProtocolPipelineImpl(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractSimpleProtocol.<init>, com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.setPipeline, com.viaversion.viaversion.protocol.ProtocolPipelineImpl.registerPackets
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolPipelineImpl.userConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.concurrent.CopyOnWriteArrayList.<init>, java.util.concurrent.ConcurrentHashMap.<init>, com.google.common.collect.Sets.newSetFromMap, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getProtocolManager
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolPipelineImpl.protocolList, com.viaversion.viaversion.protocol.ProtocolPipelineImpl.protocolSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "ProtocolPipeline can only be i..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(com.viaversion.viaversion.api.protocol.Protocol arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.add, java.lang.Object.getClass, java.util.Set.add, com.viaversion.viaversion.api.protocol.Protocol.init, com.viaversion.viaversion.api.protocol.Protocol.isBaseProtocol
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolPipelineImpl.protocolList, com.viaversion.viaversion.protocol.ProtocolPipelineImpl.protocolSet, com.viaversion.viaversion.protocol.ProtocolPipelineImpl.userConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.util.Collection arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.List.addAll, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.api.protocol.Protocol.init
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolPipelineImpl.protocolList, com.viaversion.viaversion.protocol.ProtocolPipelineImpl.userConnection, com.viaversion.viaversion.protocol.ProtocolPipelineImpl.protocolSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveBaseProtocolsToTail() {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.api.protocol.Protocol.isBaseProtocol, java.util.ArrayList.<init>
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolPipelineImpl.protocolList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(com.viaversion.viaversion.api.protocol.packet.Direction arg0, com.viaversion.viaversion.api.protocol.packet.State arg1, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg2) throws java.lang.Exception {
        // Байткод инструкций: 64
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.getId, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.debugHandler, com.viaversion.viaversion.api.debug.DebugHandler.enabled, com.viaversion.viaversion.api.debug.DebugHandler.logPostPacketTransform и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolPipelineImpl.protocolList, com.viaversion.viaversion.api.protocol.packet.Direction.CLIENTBOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void logPacket(com.viaversion.viaversion.api.protocol.packet.Direction arg0, com.viaversion.viaversion.api.protocol.packet.State arg1, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg2, int arg3) {
        // Байткод инструкций: 78
        // Строковые константы: " ", "", "{0}{1} {2}: {3} ({4}) -> {5} (..."
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getProtocolVersion, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viaversion.api.connection.ProtocolInfo.getUsername и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolPipelineImpl.userConnection, java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Set.contains
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolPipelineImpl.protocolSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.protocol.Protocol getProtocol(java.lang.Class arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Object.getClass
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolPipelineImpl.protocolList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List pipes() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolPipelineImpl.protocolList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasNonBaseProtocols() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.api.protocol.Protocol.isBaseProtocol
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolPipelineImpl.protocolList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void cleanPipes() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocol.ProtocolPipelineImpl.registerPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
