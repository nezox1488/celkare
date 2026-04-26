package de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_7_6_10to1_8/entityreplacements/GuardianReplacement.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GuardianReplacement implements de.gerrygames.viarewind.replacement.EntityReplacement {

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

    public GuardianReplacement(int arg0, com.viaversion.viaversion.api.connection.UserConnection arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.spawn
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.datawatcher, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.entityId, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.user
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLocation(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.updateLocation
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.locX, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.locY, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.locZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void relMove(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.updateLocation
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.locX, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.locY, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.locZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setYawPitch(float arg0, float arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.updateLocation
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.yaw, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.pitch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHeadYaw(float arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.updateLocation
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.headYaw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateMetadata(java.util.List arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.List.removeIf, java.util.List.add
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.datawatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateLocation() {
        // Байткод инструкций: 100
        // Числовые константы: 32.0, 32.0, 32.0, 360.0, 256.0 и еще 4
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Byte.valueOf, de.gerrygames.viarewind.utils.PacketUtil.sendPacket и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.user, com.viaversion.viaversion.api.type.Type.INT, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.entityId, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.locX, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.locY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateMetadata() {
        // Байткод инструкций: 64
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.util.ArrayList.<init>, java.util.List.iterator и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.user, com.viaversion.viaversion.api.type.Type.INT, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.entityId, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.datawatcher, com.viaversion.viaversion.api.minecraft.entities.Entity1_10Types$EntityType.SQUID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void spawn() {
        // Байткод инструкций: 75
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Short.valueOf, java.lang.Byte.valueOf и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.user, com.viaversion.viaversion.api.type.Type.VAR_INT, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.entityId, com.viaversion.viaversion.api.type.Type.UNSIGNED_BYTE, com.viaversion.viaversion.api.type.Type.INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void despawn() {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, de.gerrygames.viarewind.utils.PacketUtil.sendPacket
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.user, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Types1_7_6_10.INT_ARRAY, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.entityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getEntityId() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.entityreplacements.GuardianReplacement.entityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean lambda$updateMetadata$0(com.viaversion.viaversion.api.minecraft.metadata.Metadata arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
