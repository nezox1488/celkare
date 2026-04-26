package de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_8to1_9/entityreplacement/ShulkerBulletReplacement.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ShulkerBulletReplacement implements de.gerrygames.viarewind.replacement.EntityReplacement {

    // ========== ПОЛЯ ==========
    private int entityId;
    private java.util.List datawatcher;
    private double locX;
    private double locY;
    private double locZ;
    private float yaw;
    private float pitch;
    private float headYaw;
    private com.viaversion.viaversion.api.connection.UserConnection user;

    // ========== МЕТОДЫ ==========

    public ShulkerBulletReplacement(int arg0, com.viaversion.viaversion.api.connection.UserConnection arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.spawn
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.datawatcher, de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.entityId, de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.user
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLocation(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.updateLocation
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.locX, de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.locY, de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.locZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void relMove(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.updateLocation
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.locX, de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.locY, de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.locZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setYawPitch(float arg0, float arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.updateLocation
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.yaw, de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.pitch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHeadYaw(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.headYaw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateMetadata(java.util.List arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateLocation() {
        // Байткод инструкций: 105
        // Числовые константы: 32.0, 32.0, 32.0, 360.0, 256.0 и еще 4
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Byte.valueOf, java.lang.Boolean.valueOf и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.user, com.viaversion.viaversion.api.type.Type.VAR_INT, de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.entityId, com.viaversion.viaversion.api.type.Type.INT, de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.locX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void spawn() {
        // Байткод инструкций: 54
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Byte.valueOf, de.gerrygames.viarewind.utils.PacketUtil.sendPacket и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.user, com.viaversion.viaversion.api.type.Type.VAR_INT, de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.entityId, com.viaversion.viaversion.api.type.Type.BYTE, com.viaversion.viaversion.api.type.Type.INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void despawn() {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, de.gerrygames.viarewind.utils.PacketUtil.sendPacket
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.user, com.viaversion.viaversion.api.type.Type.VAR_INT_ARRAY_PRIMITIVE, de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.entityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getEntityId() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.entityreplacement.ShulkerBulletReplacement.entityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
