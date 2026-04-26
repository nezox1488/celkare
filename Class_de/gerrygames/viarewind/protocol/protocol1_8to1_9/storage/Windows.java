package de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_8to1_9/storage/Windows.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Windows extends com.viaversion.viaversion.api.connection.StoredObject {

    // ========== ПОЛЯ ==========
    private java.util.HashMap types;
    private java.util.HashMap brewingItems;

    // ========== МЕТОДЫ ==========

    public Windows(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.api.connection.StoredObject.<init>, java.util.HashMap.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Windows.types, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Windows.brewingItems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String get(short arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Short.valueOf, java.util.HashMap.get
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Windows.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(short arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Short.valueOf, java.util.HashMap.put
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Windows.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(short arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Short.valueOf, java.util.HashMap.remove
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Windows.types, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Windows.brewingItems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item[] getBrewingItems(short arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Short.valueOf, java.util.HashMap.computeIfAbsent
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Windows.brewingItems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void updateBrewingStand(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.item.Item arg1, short arg2) {
        // Байткод инструкций: 98
        // Строковые константы: "minecraft:brewing_stand", "[{"translate":"container.brewi...", " ","color":"dark_red"},{"trans..."
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.minecraft.item.Item.amount, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Short.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.UNSIGNED_BYTE, com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viaversion.api.type.Type.BYTE, com.viaversion.viaversion.api.type.Type.SHORT, com.viaversion.viaversion.api.type.Type.ITEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.viaversion.viaversion.api.minecraft.item.Item[] lambda$getBrewingItems$0(java.lang.Short arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.DataItem.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
