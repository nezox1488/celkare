package com.viaversion.viaversion.protocols.protocol1_19to1_18_2.data;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_19to1_18_2/data/MappingData.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class MappingData extends com.viaversion.viaversion.api.data.MappingDataBase {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap defaultChatTypes;

    // ========== МЕТОДЫ ==========

    public MappingData() {
        // Байткод инструкций: 11
        // Строковые константы: "1.18", "1.19"
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataBase.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.data.MappingData.defaultChatTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void loadExtras(com.viaversion.viaversion.libs.gson.JsonObject arg0, com.viaversion.viaversion.libs.gson.JsonObject arg1, com.viaversion.viaversion.libs.gson.JsonObject arg2) {
        // Байткод инструкций: 43
        // Строковые константы: "chat-types-1.19.nbt", "values", "id"
        // Вызовы методов: com.viaversion.viaversion.api.data.MappingDataLoader.getResource, com.viaversion.viaversion.api.minecraft.nbt.BinaryTagIO.readCompressedInputStream, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.data.MappingData.defaultChatTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag chatType(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.data.MappingData.defaultChatTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
