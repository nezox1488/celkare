package com.viaversion.viaversion.protocol;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocol/ProtocolManagerImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ProtocolManagerImpl implements com.viaversion.viaversion.api.protocol.ProtocolManager {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.api.protocol.Protocol BASE_PROTOCOL;
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap registryMap;
    private final java.util.Map protocols;
    private final java.util.Map pathCache;
    private final java.util.Set supportedVersions;
    private final java.util.List baseProtocols;
    private final java.util.List registerList;
    private final java.util.concurrent.locks.ReadWriteLock mappingLoaderLock;
    private java.util.Map mappingLoaderFutures;
    private java.util.concurrent.ThreadPoolExecutor mappingLoaderExecutor;
    private boolean mappingsLoaded;
    private com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion serverProtocolVersion;
    private int maxPathDeltaIncrease;
    private int maxProtocolPathSize;

    // ========== МЕТОДЫ ==========

    public ProtocolManagerImpl() {
        // Байткод инструкций: 75
        // Строковые константы: "Via-Mappingloader-%d"
        // Числовые константы: 45
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>, java.util.HashMap.<init>, java.util.concurrent.ConcurrentHashMap.<init>, java.util.HashSet.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.registryMap, com.viaversion.viaversion.protocol.ProtocolManagerImpl.protocols, com.viaversion.viaversion.protocol.ProtocolManagerImpl.pathCache, com.viaversion.viaversion.protocol.ProtocolManagerImpl.supportedVersions, com.viaversion.viaversion.protocol.ProtocolManagerImpl.baseProtocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerProtocols() {
        // Байткод инструкций: 293
        // Числовые константы: -2147483648
        // Вызовы методов: java.lang.Integer.valueOf, com.google.common.collect.Range.lessThan, com.viaversion.viaversion.protocol.ProtocolManagerImpl.registerBaseProtocol, com.viaversion.viaversion.protocols.base.BaseProtocol1_7.<init>, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getVersion и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.BASE_PROTOCOL, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_16, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_9, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_8, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_9_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerProtocol(com.viaversion.viaversion.api.protocol.Protocol arg0, com.viaversion.viaversion.api.protocol.version.ProtocolVersion arg1, com.viaversion.viaversion.api.protocol.version.ProtocolVersion arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getVersion, java.lang.Integer.valueOf, java.util.Collections.singletonList, com.viaversion.viaversion.protocol.ProtocolManagerImpl.registerProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerProtocol(com.viaversion.viaversion.api.protocol.Protocol arg0, java.util.List arg1, int arg2) {
        // Байткод инструкций: 90
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.initialize, java.util.Map.isEmpty, java.util.Map.clear, java.lang.Object.getClass, java.util.Map.put и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.pathCache, com.viaversion.viaversion.protocol.ProtocolManagerImpl.protocols, com.viaversion.viaversion.protocol.ProtocolManagerImpl.registryMap, com.viaversion.viaversion.protocol.ProtocolManagerImpl.registerList, com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerBaseProtocol(com.viaversion.viaversion.api.protocol.Protocol arg0, com.google.common.collect.Range arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "Protocol is not a base protoco..."
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.isBaseProtocol, com.google.common.base.Preconditions.checkArgument, com.viaversion.viaversion.api.protocol.Protocol.initialize, com.viaversion.viaversion.util.Pair.<init>, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.baseProtocols, com.viaversion.viaversion.protocol.ProtocolManagerImpl.registerList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void refreshVersions() {
        // Байткод инструкций: 64
        // Вызовы методов: java.util.Set.clear, com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion.lowestSupportedVersion, java.lang.Integer.valueOf, java.util.Set.add, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getProtocols и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.supportedVersions, com.viaversion.viaversion.protocol.ProtocolManagerImpl.serverProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getProtocolPath(int arg0, int arg1) {
        // Байткод инструкций: 75
        // Вызовы методов: com.viaversion.viaversion.protocol.ProtocolPathKeyImpl.<init>, java.util.Map.get, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectLinkedOpenHashMap.<init>, com.viaversion.viaversion.protocol.ProtocolManagerImpl.getProtocolPath, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectSortedMap.size и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.pathCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.packet.VersionedPacketTransformer createPacketTransformer(com.viaversion.viaversion.api.protocol.version.ProtocolVersion arg0, java.lang.Class arg1, java.lang.Class arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectSortedMap getProtocolPath(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectSortedMap arg0, int arg1, int arg2) {
        // Байткод инструкций: 109
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectSortedMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectSortedMap.put, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.int2ObjectEntrySet, com.viaversion.viaversion.libs.fastutil.objects.ObjectSet.iterator и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.maxProtocolPathSize, com.viaversion.viaversion.protocol.ProtocolManagerImpl.registryMap, com.viaversion.viaversion.protocol.ProtocolManagerImpl.maxPathDeltaIncrease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.Protocol getProtocol(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.protocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.Protocol getProtocol(int arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.registryMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.Protocol getBaseProtocol(int arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "No Base Protocol for "
        // Вызовы методов: com.google.common.collect.Lists.reverse, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.util.Pair.key
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.baseProtocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion getServerProtocolVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.serverProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setServerProtocol(com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion.lowestSupportedVersion
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.serverProtocolVersion, us.myles.ViaVersion.api.protocol.ProtocolRegistry.SERVER_PROTOCOL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isWorkingPipe() {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.values, com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion.supportedVersions
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.registryMap, com.viaversion.viaversion.protocol.ProtocolManagerImpl.serverProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.SortedSet getSupportedVersions() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.TreeSet.<init>, java.util.Collections.unmodifiableSortedSet
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.supportedVersions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMaxPathDeltaIncrease(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Math.max
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.maxPathDeltaIncrease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxPathDeltaIncrease() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.maxPathDeltaIncrease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxProtocolPathSize() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.maxProtocolPathSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxProtocolPathSize(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.maxProtocolPathSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.protocol.Protocol getBaseProtocol() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.BASE_PROTOCOL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void completeMappingDataLoading(java.lang.Class arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.protocol.ProtocolManagerImpl.getMappingLoaderFuture, java.util.concurrent.CompletableFuture.get
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingsLoaded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean checkForMappingCompletion() {
        // Байткод инструкций: 66
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.readLock, java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock, java.util.Map.values, java.util.Collection.iterator и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderLock, com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingsLoaded, com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderFutures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void addMappingLoaderFuture(java.lang.Class arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.concurrent.CompletableFuture.runAsync, com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderThrowable, java.util.concurrent.CompletableFuture.exceptionally, java.util.concurrent.locks.ReadWriteLock.writeLock, java.util.concurrent.locks.Lock.lock
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderExecutor, com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderLock, com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderFutures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addMappingLoaderFuture(java.lang.Class arg0, java.lang.Class arg1, java.lang.Runnable arg2) {
        // Байткод инструкций: 41
        // Вызовы методов: com.viaversion.viaversion.protocol.ProtocolManagerImpl.getMappingLoaderFuture, java.util.concurrent.CompletableFuture.whenCompleteAsync, com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderThrowable, java.util.concurrent.CompletableFuture.exceptionally, java.util.concurrent.locks.ReadWriteLock.writeLock
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderExecutor, com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderLock, com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderFutures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.concurrent.CompletableFuture getMappingLoaderFuture(java.lang.Class arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.readLock, java.util.concurrent.locks.Lock.lock, java.util.Map.get, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderLock, com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingsLoaded, com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderFutures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.packet.PacketWrapper createPacketWrapper(com.viaversion.viaversion.api.protocol.packet.PacketType arg0, io.netty.buffer.ByteBuf arg1, com.viaversion.viaversion.api.connection.UserConnection arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.packet.PacketWrapper createPacketWrapper(int arg0, io.netty.buffer.ByteBuf arg1, com.viaversion.viaversion.api.connection.UserConnection arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onServerLoaded() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getProviders
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.registerList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shutdownLoaderExecutor() {
        // Байткод инструкций: 34
        // Строковые константы: "Finished mapping loading, shut..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger, java.util.logging.Logger.info, java.util.concurrent.ThreadPoolExecutor.shutdown
        // Доступ к полям: com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingsLoaded, com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderExecutor, com.viaversion.viaversion.protocol.ProtocolManagerImpl.mappingLoaderFutures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.function.Function mappingLoaderThrowable(java.lang.Class arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$mappingLoaderThrowable$2(java.lang.Class arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "Error during mapping loading o..."
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Class.getSimpleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$addMappingLoaderFuture$1(java.lang.Runnable arg0, java.lang.Void arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Runnable.run
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap lambda$registerProtocol$0(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
