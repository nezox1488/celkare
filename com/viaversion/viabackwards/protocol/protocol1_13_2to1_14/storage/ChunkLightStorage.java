package com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.storage;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_13_2to1_14/storage/ChunkLightStorage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ChunkLightStorage extends com.viaversion.viaversion.api.connection.StoredObject {

    // ========== ПОЛЯ ==========
    public static final byte[] FULL_LIGHT;
    public static final byte[] EMPTY_LIGHT;
    private static java.lang.reflect.Constructor fastUtilLongObjectHashMap;
    private final java.util.Map storedLight;

    // ========== МЕТОДЫ ==========

    public ChunkLightStorage(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.connection.StoredObject.<init>, com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.storage.ChunkLightStorage.createLongObjectMap
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.storage.ChunkLightStorage.storedLight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStoredLight(byte[][] arg0, byte[][] arg1, int arg2, int arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.storage.ChunkLightStorage.getChunkSectionIndex, java.lang.Long.valueOf, com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.storage.ChunkLightStorage$ChunkLight.<init>, java.util.Map.put
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.storage.ChunkLightStorage.storedLight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.storage.ChunkLightStorage$ChunkLight getStoredLight(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.storage.ChunkLightStorage.getChunkSectionIndex, java.lang.Long.valueOf, java.util.Map.get
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.storage.ChunkLightStorage.storedLight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.storage.ChunkLightStorage.storedLight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unloadChunk(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.storage.ChunkLightStorage.getChunkSectionIndex, java.lang.Long.valueOf, java.util.Map.remove
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.storage.ChunkLightStorage.storedLight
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

    private java.util.Map createLongObjectMap() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.reflect.Constructor.newInstance, java.lang.ReflectiveOperationException.printStackTrace, java.util.HashMap.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_13_2to1_14.storage.ChunkLightStorage.fastUtilLongObjectHashMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
