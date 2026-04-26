package com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.storage;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_19to1_19_1/storage/ChatRegistryStorage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ChatRegistryStorage implements com.viaversion.viaversion.api.connection.StorableObject {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap chatTypes;

    // ========== МЕТОДЫ ==========

    public ChatRegistryStorage() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.storage.ChatRegistryStorage.chatTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag chatType(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.isEmpty, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.data.MappingData.chatType, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.storage.ChatRegistryStorage.chatTypes, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.Protocol1_19To1_18_2.MAPPINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addChatType(int arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.storage.ChatRegistryStorage.chatTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.clear
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.storage.ChatRegistryStorage.chatTypes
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
