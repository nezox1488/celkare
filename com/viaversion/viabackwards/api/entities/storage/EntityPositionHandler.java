package com.viaversion.viabackwards.api.entities.storage;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/entities/storage/EntityPositionHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityPositionHandler {

    // ========== ПОЛЯ ==========
    public static final double RELATIVE_MOVE_FACTOR = 4096.0;
    private final com.viaversion.viabackwards.api.rewriters.EntityRewriterBase entityRewriter;
    private final java.lang.Class storageClass;
    private final java.util.function.Supplier storageSupplier;
    private boolean warnedForMissingEntity;

    // ========== МЕТОДЫ ==========

    public EntityPositionHandler(com.viaversion.viabackwards.api.rewriters.EntityRewriterBase arg0, java.lang.Class arg1, java.util.function.Supplier arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viabackwards.api.entities.storage.EntityPositionHandler.entityRewriter, com.viaversion.viabackwards.api.entities.storage.EntityPositionHandler.storageClass, com.viaversion.viabackwards.api.entities.storage.EntityPositionHandler.storageSupplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cacheEntityPosition(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, boolean arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Double.doubleValue, com.viaversion.viabackwards.api.entities.storage.EntityPositionHandler.cacheEntityPosition
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.DOUBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cacheEntityPosition(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, double arg1, double arg2, double arg3, boolean arg4, boolean arg5) throws java.lang.Exception {
        // Байткод инструкций: 129
        // Строковые константы: "Stored entity with id ", " missing at position: ", " - " и еще 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Integer.intValue, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.tracker, com.viaversion.viaversion.api.data.entity.EntityTracker.entityData и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viabackwards.api.entities.storage.EntityPositionHandler.entityRewriter, com.viaversion.viabackwards.api.entities.storage.EntityPositionHandler.storageClass, com.viaversion.viabackwards.api.entities.storage.EntityPositionHandler.warnedForMissingEntity, com.viaversion.viabackwards.api.entities.storage.EntityPositionHandler.storageSupplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viabackwards.api.entities.storage.EntityPositionStorage getStorage(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "Untracked entity with id ", " in "
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.tracker, com.viaversion.viaversion.api.data.entity.EntityTracker.entityData, com.viaversion.viaversion.api.data.entity.StoredEntityData.get, com.viaversion.viabackwards.ViaBackwards.getPlatform, com.viaversion.viabackwards.api.ViaBackwardsPlatform.getLogger
        // Доступ к полям: com.viaversion.viabackwards.api.entities.storage.EntityPositionHandler.entityRewriter, com.viaversion.viabackwards.api.entities.storage.EntityPositionHandler.storageClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void writeFacingAngles(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6) {
        // Байткод инструкций: 76
        // Числовые константы: 3.141592653589793, 180.0, 360.0, 3.141592653589793, 180.0 и еще 4
        // Вызовы методов: java.lang.Math.sqrt, java.lang.Math.atan2, java.lang.Math.asin, java.lang.Byte.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.BYTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeFacingDegrees(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6) {
        // Байткод инструкций: 66
        // Числовые константы: 3.141592653589793, 180.0, 360.0, 3.141592653589793, 180.0
        // Вызовы методов: java.lang.Math.sqrt, java.lang.Math.atan2, java.lang.Math.asin, java.lang.Float.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
