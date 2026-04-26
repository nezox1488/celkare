package de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_7_6_10to1_8/storage/WorldBorder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class WorldBorder extends com.viaversion.viaversion.api.connection.StoredObject implements de.gerrygames.viarewind.utils.Tickable {

    // ========== ПОЛЯ ==========
    private double x;
    private double z;
    private double oldDiameter;
    private double newDiameter;
    private long lerpTime;
    private long lerpStartTime;
    private int portalTeleportBoundary;
    private int warningTime;
    private int warningBlocks;
    private boolean init;
    private final int VIEW_DISTANCE = 16;

    // ========== МЕТОДЫ ==========

    public WorldBorder(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.api.connection.StoredObject.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.init, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.VIEW_DISTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void tick() {
        // Байткод инструкций: 8
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.isInit, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.sendPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendPackets() {
        // Байткод инструкций: 283
        // Строковые константы: "fireworksSpark"
        // Числовые константы: 2.0, 16.0, 256.0, 2.0, 2.0 и еще 2
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.getUser, com.viaversion.viaversion.api.connection.UserConnection.get, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.getSize, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder$Side.values, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder$Side.access$000 и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.z, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.x, com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viaversion.api.type.Type.FLOAT, com.viaversion.viaversion.api.type.Type.INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isInit() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.init
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void init(double arg0, double arg1, double arg2, double arg3, long arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 28
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.x, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.z, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.oldDiameter, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.newDiameter, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.lerpTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getX() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getZ() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void setCenter(double arg0, double arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.x, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getOldDiameter() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.oldDiameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getNewDiameter() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.newDiameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long getLerpTime() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.lerpTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void lerpSize(double arg0, double arg1, long arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.System.currentTimeMillis
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.oldDiameter, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.newDiameter, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.lerpTime, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.lerpStartTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSize(double arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.oldDiameter, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.newDiameter, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.lerpTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getSize() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.System.currentTimeMillis
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.lerpTime, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.newDiameter, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.lerpStartTime, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.oldDiameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int getPortalTeleportBoundary() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.portalTeleportBoundary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setPortalTeleportBoundary(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.portalTeleportBoundary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWarningTime() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.warningTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setWarningTime(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.warningTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWarningBlocks() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.warningBlocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setWarningBlocks(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.WorldBorder.warningBlocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
