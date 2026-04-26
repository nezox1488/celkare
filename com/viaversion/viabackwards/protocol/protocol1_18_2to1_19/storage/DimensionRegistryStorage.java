package com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.storage;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_18_2to1_19/storage/DimensionRegistryStorage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class DimensionRegistryStorage implements com.viaversion.viaversion.api.connection.StorableObject {

    // ========== ПОЛЯ ==========
    private final java.util.Map dimensions;
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap chatTypes;

    // ========== МЕТОДЫ ==========

    public DimensionRegistryStorage() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.storage.DimensionRegistryStorage.dimensions, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.storage.DimensionRegistryStorage.chatTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag dimension(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.clone
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.storage.DimensionRegistryStorage.dimensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addDimension(java.lang.String arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.storage.DimensionRegistryStorage.dimensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag chatType(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.isEmpty, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.data.BackwardsMappings.chatType, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.storage.DimensionRegistryStorage.chatTypes, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.Protocol1_18_2To1_19.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addChatType(int arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.storage.DimensionRegistryStorage.chatTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.clear, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.clear
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.storage.DimensionRegistryStorage.dimensions, com.viaversion.viabackwards.protocol.protocol1_18_2to1_19.storage.DimensionRegistryStorage.chatTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean clearOnServerSwitch() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
