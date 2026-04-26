package com.viaversion.viaversion.api.protocol;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/protocol/ProtocolManager.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ProtocolManager {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion getServerProtocolVersion();

    public abstract com.viaversion.viaversion.api.protocol.Protocol getProtocol(java.lang.Class arg0);

    public com.viaversion.viaversion.api.protocol.Protocol getProtocol(com.viaversion.viaversion.api.protocol.version.ProtocolVersion arg0, com.viaversion.viaversion.api.protocol.version.ProtocolVersion arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getVersion, com.viaversion.viaversion.api.protocol.ProtocolManager.getProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.api.protocol.Protocol getProtocol(int arg0, int arg1);

    public abstract com.viaversion.viaversion.api.protocol.Protocol getBaseProtocol();

    public abstract com.viaversion.viaversion.api.protocol.Protocol getBaseProtocol(int arg0);

    public boolean isBaseProtocol(com.viaversion.viaversion.api.protocol.Protocol arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.isBaseProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract void registerProtocol(com.viaversion.viaversion.api.protocol.Protocol arg0, com.viaversion.viaversion.api.protocol.version.ProtocolVersion arg1, com.viaversion.viaversion.api.protocol.version.ProtocolVersion arg2);

    public abstract void registerProtocol(com.viaversion.viaversion.api.protocol.Protocol arg0, java.util.List arg1, int arg2);

    public abstract void registerBaseProtocol(com.viaversion.viaversion.api.protocol.Protocol arg0, com.google.common.collect.Range arg1);

    public abstract java.util.List getProtocolPath(int arg0, int arg1);

    public abstract com.viaversion.viaversion.api.protocol.packet.VersionedPacketTransformer createPacketTransformer(com.viaversion.viaversion.api.protocol.version.ProtocolVersion arg0, java.lang.Class arg1, java.lang.Class arg2);

    public abstract void setMaxPathDeltaIncrease(int arg0);

    public abstract int getMaxPathDeltaIncrease();

    public void setOnlyCheckLoweringPathEntries(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.api.protocol.ProtocolManager.setMaxPathDeltaIncrease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean onlyCheckLoweringPathEntries() {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.api.protocol.ProtocolManager.getMaxPathDeltaIncrease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract int getMaxProtocolPathSize();

    public abstract void setMaxProtocolPathSize(int arg0);

    public abstract java.util.SortedSet getSupportedVersions();

    public abstract boolean isWorkingPipe();

    public abstract void completeMappingDataLoading(java.lang.Class arg0) throws java.lang.Exception;

    public abstract boolean checkForMappingCompletion();

    public abstract void addMappingLoaderFuture(java.lang.Class arg0, java.lang.Runnable arg1);

    public abstract void addMappingLoaderFuture(java.lang.Class arg0, java.lang.Class arg1, java.lang.Runnable arg2);

    public abstract java.util.concurrent.CompletableFuture getMappingLoaderFuture(java.lang.Class arg0);

    public abstract com.viaversion.viaversion.api.protocol.packet.PacketWrapper createPacketWrapper(com.viaversion.viaversion.api.protocol.packet.PacketType arg0, io.netty.buffer.ByteBuf arg1, com.viaversion.viaversion.api.connection.UserConnection arg2);

    public abstract com.viaversion.viaversion.api.protocol.packet.PacketWrapper createPacketWrapper(int arg0, io.netty.buffer.ByteBuf arg1, com.viaversion.viaversion.api.connection.UserConnection arg2);

}
