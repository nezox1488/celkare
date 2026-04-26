package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/storage/BlockConnectionStorage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BlockConnectionStorage implements com.viaversion.viaversion.api.connection.StorableObject {

    // ========== ПОЛЯ ==========
    private static final short[] REVERSE_BLOCK_MAPPINGS;
    private static java.lang.reflect.Constructor fastUtilLongObjectHashMap;
    private final java.util.Map blockStorage;

    // ========== МЕТОДЫ ==========

    public BlockConnectionStorage() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.createLongObjectMap
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.blockStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void store(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 57
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.getChunkSectionIndex, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.getChunkSection, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.encodeBlockPos, com.viaversion.viaversion.util.Pair.key, com.viaversion.viaversion.util.Pair.value и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.REVERSE_BLOCK_MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int get(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 49
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.getChunkSectionIndex, java.lang.Long.valueOf, java.util.Map.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.encodeBlockPos, com.viaversion.viaversion.util.Pair.value
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.blockStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 96
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.getChunkSectionIndex, java.lang.Long.valueOf, java.util.Map.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.encodeBlockPos, com.viaversion.viaversion.util.Pair.value и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.blockStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.blockStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unloadChunk(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.unloadSection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unloadSection(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.getChunkSectionIndex, java.lang.Long.valueOf, java.util.Map.remove
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.blockStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.util.Pair getChunkSection(long arg0, boolean arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.get, com.viaversion.viaversion.util.Pair.<init>, java.util.Map.put, com.viaversion.viaversion.util.Pair.value
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.blockStorage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long getChunkSectionIndex(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 25
        // Числовые константы: 67108863, 4095, 67108863
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long getChunkSectionIndex(com.viaversion.viaversion.api.minecraft.Position arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Position.x, com.viaversion.viaversion.api.minecraft.Position.y, com.viaversion.viaversion.api.minecraft.Position.z, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.getChunkSectionIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private short encodeBlockPos(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short encodeBlockPos(com.viaversion.viaversion.api.minecraft.Position arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Position.x, com.viaversion.viaversion.api.minecraft.Position.y, com.viaversion.viaversion.api.minecraft.Position.z, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.encodeBlockPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.util.Map createLongObjectMap() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.reflect.Constructor.newInstance, java.lang.ReflectiveOperationException.printStackTrace, java.util.HashMap.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.fastUtilLongObjectHashMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
