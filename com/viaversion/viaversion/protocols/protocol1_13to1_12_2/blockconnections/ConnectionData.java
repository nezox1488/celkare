package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/blockconnections/ConnectionData.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ConnectionData {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.api.minecraft.BlockChangeRecord1_8[] EMPTY_RECORDS;
    public static com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.providers.BlockConnectionProvider blockConnectionProvider;
    static com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap idToKey;
    static com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap keyToId;
    static com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap connectionHandlerMap;
    static com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap blockConnectionData;
    static com.viaversion.viaversion.libs.fastutil.ints.IntSet occludingStates;

    // ========== МЕТОДЫ ==========

    public ConnectionData() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void update(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1) {
        // Байткод инструкций: 73
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.BlockFace.values, com.viaversion.viaversion.api.minecraft.Position.getRelative, com.viaversion.viaversion.api.minecraft.Position.x, com.viaversion.viaversion.api.minecraft.Position.y, com.viaversion.viaversion.api.minecraft.Position.z и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.blockConnectionProvider, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.connectionHandlerMap, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.BLOCK_CHANGE, com.viaversion.viaversion.api.type.Type.POSITION, com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void updateChunkSectionNeighbours(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 228
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.Math.abs, com.viaversion.viaversion.api.minecraft.Position.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.updateBlock, java.util.List.isEmpty и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.MULTI_BLOCK_CHANGE, com.viaversion.viaversion.api.type.Type.INT, com.viaversion.viaversion.api.type.Type.BLOCK_CHANGE_RECORD_ARRAY, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.EMPTY_RECORDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void updateBlock(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, java.util.List arg2) {
        // Байткод инструкций: 41
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Position.x, com.viaversion.viaversion.api.minecraft.Position.y, com.viaversion.viaversion.api.minecraft.Position.z, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.providers.BlockConnectionProvider.getBlockData, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.getConnectionHandler
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.blockConnectionProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void updateBlockStorage(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.needStoreBlocks, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.isWelcome, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.providers.BlockConnectionProvider.storeBlock, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.providers.BlockConnectionProvider.removeBlock
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.blockConnectionProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void clearBlockStorage(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.needStoreBlocks, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.providers.BlockConnectionProvider.clearStorage
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.blockConnectionProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean needStoreBlocks() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.providers.BlockConnectionProvider.storesBlocks
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.blockConnectionProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void connectBlocks(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.chunks.Chunk arg1) {
        // Байткод инструкций: 111
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.Chunk.getX, com.viaversion.viaversion.api.minecraft.chunks.Chunk.getZ, com.viaversion.viaversion.api.minecraft.chunks.Chunk.getSections, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.palette, com.viaversion.viaversion.api.minecraft.chunks.DataPalette.size и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void init() {
        // Байткод инструкций: 328
        // Строковые константы: "Loading block connection mappi...", "mapping-1.13.json", "blockstates" и еще 6
        // Числовые константы: 0.99, 0.99
        // Вызовы методов: com.viaversion.viaversion.api.Via.getConfig, com.viaversion.viaversion.api.configuration.ViaVersionConfig.isServersideBlockConnections, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger, java.util.logging.Logger.info и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.idToKey, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.keyToId, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.connectionHandlerMap, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.blockConnectionData, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isWelcome(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.containsKey
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.blockConnectionData, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.connectionHandlerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean connects(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.containsKey
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.connectionHandlerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int connect(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.Position arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler.connect
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.connectionHandlerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionHandler getConnectionHandler(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.connectionHandlerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getId(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.getOrDefault
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.keyToId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String getKey(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.ConnectionData.idToKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
