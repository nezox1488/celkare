package de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_8to1_9/storage/BossBarStorage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BossBarStorage extends com.viaversion.viaversion.api.connection.StoredObject {

    // ========== ПОЛЯ ==========
    private java.util.Map bossBars;

    // ========== МЕТОДЫ ==========

    public BossBarStorage(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.connection.StoredObject.<init>, java.util.HashMap.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BossBarStorage.bossBars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.util.UUID arg0, java.lang.String arg1, float arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BossBarStorage.getUser, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.<init>, com.viaversion.viaversion.api.connection.UserConnection.get, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.PlayerPosition.getPosX, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.PlayerPosition.getPosY
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BossBarStorage.bossBars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(java.util.UUID arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Map.remove, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.hide
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BossBarStorage.bossBars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateLocation() {
        // Байткод инструкций: 13
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BossBarStorage.getUser, com.viaversion.viaversion.api.connection.UserConnection.get, java.util.Map.values, java.util.Collection.forEach
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BossBarStorage.bossBars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changeWorld() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.values, java.util.Collection.forEach
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BossBarStorage.bossBars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateHealth(java.util.UUID arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.get, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.setHealth
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BossBarStorage.bossBars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateTitle(java.util.UUID arg0, java.lang.String arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.get, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.setTitle
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BossBarStorage.bossBars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$changeWorld$1(de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.hide, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.show
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$updateLocation$0(de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.PlayerPosition arg0, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.PlayerPosition.getPosX, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.PlayerPosition.getPosY, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.PlayerPosition.getPosZ, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.PlayerPosition.getYaw, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.PlayerPosition.getPitch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
