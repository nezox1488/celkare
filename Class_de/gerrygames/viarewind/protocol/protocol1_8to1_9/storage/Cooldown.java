package de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_8to1_9/storage/Cooldown.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Cooldown extends com.viaversion.viaversion.api.connection.StoredObject implements de.gerrygames.viarewind.utils.Tickable {

    // ========== ПОЛЯ ==========
    private double attackSpeed;
    private long lastHit;
    private final de.gerrygames.viarewind.api.ViaRewindConfig$CooldownIndicator cooldownIndicator;
    private java.util.UUID bossUUID;
    private boolean lastSend;
    private static final int max = 10;

    // ========== МЕТОДЫ ==========

    public Cooldown(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "Invalid cooldown-indicator set..."
        // Числовые константы: 4.0
        // Вызовы методов: com.viaversion.viaversion.api.connection.StoredObject.<init>, de.gerrygames.viarewind.ViaRewind.getConfig, de.gerrygames.viarewind.api.ViaRewindConfig.getCooldownIndicator, de.gerrygames.viarewind.ViaRewind.getPlatform, de.gerrygames.viarewind.api.ViaRewindPlatform.getLogger
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.attackSpeed, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.lastHit, de.gerrygames.viarewind.api.ViaRewindConfig$CooldownIndicator.DISABLED, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.cooldownIndicator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void tick() {
        // Байткод инструкций: 43
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.hasCooldown, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.hide, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.getUser, com.viaversion.viaversion.api.connection.UserConnection.get, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BlockPlaceDestroyTracker.isMining
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.lastSend, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.lastHit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void showCooldown() {
        // Байткод инструкций: 35
        // Строковые константы: ""
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.getTitle, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.sendTitle, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.sendActionBar, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.getCooldown, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.sendBossBar
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.cooldownIndicator, de.gerrygames.viarewind.api.ViaRewindConfig$CooldownIndicator.TITLE, de.gerrygames.viarewind.api.ViaRewindConfig$CooldownIndicator.ACTION_BAR, de.gerrygames.viarewind.api.ViaRewindConfig$CooldownIndicator.BOSS_BAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void hide() {
        // Байткод инструкций: 25
        // Строковые константы: "§r"
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.sendActionBar, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.hideTitle, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.hideBossBar
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.cooldownIndicator, de.gerrygames.viarewind.api.ViaRewindConfig$CooldownIndicator.ACTION_BAR, de.gerrygames.viarewind.api.ViaRewindConfig$CooldownIndicator.TITLE, de.gerrygames.viarewind.api.ViaRewindConfig$CooldownIndicator.BOSS_BAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void hideBossBar() {
        // Байткод инструкций: 31
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.getUser, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Integer.valueOf, de.gerrygames.viarewind.utils.PacketUtil.sendPacket
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.bossUUID, com.viaversion.viaversion.api.type.Type.UUID, com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendBossBar(float arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "{"text":"  "}"
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.getUser, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.util.UUID.randomUUID, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Integer.valueOf и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.bossUUID, com.viaversion.viaversion.api.type.Type.UUID, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viaversion.api.type.Type.FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void hideTitle() {
        // Байткод инструкций: 16
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.getUser, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, de.gerrygames.viarewind.utils.PacketUtil.sendPacket
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendTitle(java.lang.String arg0, java.lang.String arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 69
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.getUser, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, de.gerrygames.viarewind.utils.PacketUtil.sendPacket и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.INT, com.viaversion.viaversion.api.type.Type.STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendActionBar(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.getUser, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Byte.valueOf, de.gerrygames.viarewind.utils.PacketUtil.sendPacket
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viaversion.api.type.Type.BYTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasCooldown() {
        // Байткод инструкций: 31
        // Числовые константы: 1000.0, 1.5, 0.1, 1.1
        // Вызовы методов: java.lang.System.currentTimeMillis, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.restrain
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.lastHit, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.attackSpeed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double getCooldown() {
        // Байткод инструкций: 17
        // Числовые константы: 1000.0
        // Вызовы методов: java.lang.System.currentTimeMillis, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.restrain
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.lastHit, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.attackSpeed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double restrain(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private java.lang.String getTitle() {
        // Байткод инструкций: 55
        // Строковые константы: "?", "?", "§8" и еще 1
        // Числовые константы: 10.0
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.getCooldown, java.lang.Math.floor, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.cooldownIndicator, de.gerrygames.viarewind.api.ViaRewindConfig$CooldownIndicator.ACTION_BAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getAttackSpeed() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.attackSpeed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void setAttackSpeed(double arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.attackSpeed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAttackSpeed(double arg0, java.util.ArrayList arg1) {
        // Байткод инструкций: 118
        // Вызовы методов: java.util.ArrayList.size, java.util.ArrayList.get, com.viaversion.viaversion.util.Pair.getKey, java.lang.Byte.byteValue, com.viaversion.viaversion.util.Pair.getValue и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.attackSpeed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void hit() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.System.currentTimeMillis
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.lastHit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLastHit(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Cooldown.lastHit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
