package com.viaversion.viaversion.bukkit.providers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/providers/BukkitInventoryQuickMoveProvider.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BukkitInventoryQuickMoveProvider extends com.viaversion.viaversion.protocols.protocol1_12to1_11_1.providers.InventoryQuickMoveProvider {

    // ========== ПОЛЯ ==========
    private final java.util.Map updateTasks;
    private final boolean supported;
    private java.lang.Class windowClickPacketClass;
    private java.lang.Object clickTypeEnum;
    private java.lang.reflect.Method nmsItemMethod;
    private java.lang.reflect.Method craftPlayerHandle;
    private java.lang.reflect.Field connection;
    private java.lang.reflect.Method packetMethod;

    // ========== МЕТОДЫ ==========

    public BukkitInventoryQuickMoveProvider() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_12to1_11_1.providers.InventoryQuickMoveProvider.<init>, java.util.concurrent.ConcurrentHashMap.<init>, com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.isSupported, com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.setupReflection
        // Доступ к полям: com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.updateTasks, com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.supported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean registerQuickMoveAction(short arg0, short arg1, short arg2, com.viaversion.viaversion.api.connection.UserConnection arg3) {
        // Байткод инструкций: 82
        // Вызовы методов: com.viaversion.viaversion.api.Via.getAPI, com.viaversion.viaversion.api.ViaAPI.getServerVersion, com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion.lowestSupportedVersion, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getVersion, com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.supported, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_8, com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.updateTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object buildWindowClickPacket(org.bukkit.entity.Player arg0, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.storage.ItemTransaction arg1) {
        // Байткод инструкций: 196
        // Строковые константы: "Too many inventory slots: slot...", " invSlotCount: ", " invType: " и еще 10
        // Вызовы методов: org.bukkit.entity.Player.getOpenInventory, com.viaversion.viaversion.protocols.protocol1_12to1_11_1.storage.ItemTransaction.getSlotId, org.bukkit.inventory.InventoryView.getTopInventory, org.bukkit.inventory.Inventory.getType, com.viaversion.viaversion.api.Via.getAPI и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.supported, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_8, org.bukkit.event.inventory.InventoryType.BREWING, com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.windowClickPacketClass, com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.nmsItemMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean sendPacketToServer(org.bukkit.entity.Player arg0, java.lang.Object arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.reflect.Field.get, java.lang.ReflectiveOperationException.printStackTrace
        // Доступ к полям: com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.craftPlayerHandle, com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.connection, com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.packetMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void onTaskExecuted(java.util.UUID arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.updateTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setupReflection() {
        // Байткод инструкций: 115
        // Строковые константы: "PacketPlayInWindowClick", "InventoryClickType", "inventory.CraftItemStack" и еще 11
        // Вызовы методов: com.viaversion.viaversion.bukkit.util.NMSUtil.nms, com.viaversion.viaversion.api.Via.getAPI, com.viaversion.viaversion.api.ViaAPI.getServerVersion, com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion.lowestSupportedVersion, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getVersion и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.supported, com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.windowClickPacketClass, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_9, com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.clickTypeEnum, com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.nmsItemMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isSupported() {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.api.Via.getAPI, com.viaversion.viaversion.api.ViaAPI.getServerVersion, com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion.lowestSupportedVersion, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getVersion
        // Доступ к полям: com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_8, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_11_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
