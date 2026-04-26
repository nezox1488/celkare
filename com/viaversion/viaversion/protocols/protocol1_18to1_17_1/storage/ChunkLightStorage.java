package com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_18to1_17_1/storage/ChunkLightStorage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ChunkLightStorage implements com.viaversion.viaversion.api.connection.StorableObject {

    // ========== ПОЛЯ ==========
    private final java.util.Map lightPackets;
    private final java.util.Set loadedChunks;

    // ========== МЕТОДЫ ==========

    public ChunkLightStorage() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.HashSet.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.lightPackets, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.loadedChunks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void storeLight(int arg0, int arg1, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage$ChunkLight arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.getChunkSectionIndex, java.lang.Long.valueOf, java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.lightPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage$ChunkLight removeLight(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.getChunkSectionIndex, java.lang.Long.valueOf, java.util.Map.remove
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.lightPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage$ChunkLight getLight(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.getChunkSectionIndex, java.lang.Long.valueOf, java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.lightPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addLoadedChunk(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.getChunkSectionIndex, java.lang.Long.valueOf, java.util.Set.add
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.loadedChunks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isLoaded(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.getChunkSectionIndex, java.lang.Long.valueOf, java.util.Set.contains
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.loadedChunks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.getChunkSectionIndex, java.lang.Long.valueOf, java.util.Map.remove, java.util.Set.remove
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.lightPackets, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.loadedChunks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Set.clear, java.util.Map.clear
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.loadedChunks, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.storage.ChunkLightStorage.lightPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long getChunkSectionIndex(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Числовые константы: 67108863, 67108863
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
