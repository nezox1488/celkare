package com.viaversion.viaversion.protocols.protocol1_9to1_8.storage;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9to1_8/storage/InventoryTracker.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class InventoryTracker implements com.viaversion.viaversion.api.connection.StorableObject {

    // ========== ПОЛЯ ==========
    private java.lang.String inventory;
    private final java.util.Map windowItemCache;
    private int itemIdInCursor;
    private boolean dragging;

    // ========== МЕТОДЫ ==========

    public InventoryTracker() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.windowItemCache, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.itemIdInCursor, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.dragging
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getInventory() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.inventory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInventory(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.inventory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resetInventory(short arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Short.valueOf, java.util.Map.remove
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.inventory, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.itemIdInCursor, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.dragging, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.windowItemCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getItemId(short arg0, short arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Short.valueOf, java.util.Map.get, java.lang.Integer.valueOf, java.util.Map.getOrDefault, java.lang.Integer.intValue
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.windowItemCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setItemId(short arg0, short arg1, int arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Short.valueOf, java.util.Map.computeIfAbsent, java.lang.Integer.valueOf, java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.itemIdInCursor, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.windowItemCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleWindowClick(com.viaversion.viaversion.api.connection.UserConnection arg0, short arg1, byte arg2, short arg3, byte arg4) {
        // Байткод инструкций: 163
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.getEntityTracker, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.setSecondHand, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.getItemId, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.setItemId, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.syncShieldWithSword и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.itemIdInCursor, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.dragging
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.Map lambda$setItemId$0(java.lang.Short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.HashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
