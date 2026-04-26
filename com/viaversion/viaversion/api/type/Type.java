package com.viaversion.viaversion.api.type;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/Type.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Type implements com.viaversion.viaversion.api.type.ByteBufReader, com.viaversion.viaversion.api.type.ByteBufWriter {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.api.type.types.ByteType BYTE;
    public static final com.viaversion.viaversion.api.type.types.UnsignedByteType UNSIGNED_BYTE;
    public static final com.viaversion.viaversion.api.type.Type BYTE_ARRAY_PRIMITIVE;
    public static final com.viaversion.viaversion.api.type.Type OPTIONAL_BYTE_ARRAY_PRIMITIVE;
    public static final com.viaversion.viaversion.api.type.Type SHORT_BYTE_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type REMAINING_BYTES;
    public static final com.viaversion.viaversion.api.type.types.ShortType SHORT;
    public static final com.viaversion.viaversion.api.type.types.UnsignedShortType UNSIGNED_SHORT;
    public static final com.viaversion.viaversion.api.type.types.IntType INT;
    public static final com.viaversion.viaversion.api.type.types.FloatType FLOAT;
    public static final com.viaversion.viaversion.api.type.types.FloatType$OptionalFloatType OPTIONAL_FLOAT;
    public static final com.viaversion.viaversion.api.type.types.DoubleType DOUBLE;
    public static final com.viaversion.viaversion.api.type.types.LongType LONG;
    public static final com.viaversion.viaversion.api.type.Type LONG_ARRAY_PRIMITIVE;
    public static final com.viaversion.viaversion.api.type.types.BooleanType BOOLEAN;
    public static final com.viaversion.viaversion.api.type.Type COMPONENT;
    public static final com.viaversion.viaversion.api.type.Type OPTIONAL_COMPONENT;
    public static final com.viaversion.viaversion.api.type.Type STRING;
    public static final com.viaversion.viaversion.api.type.Type OPTIONAL_STRING;
    public static final com.viaversion.viaversion.api.type.Type STRING_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type UUID;
    public static final com.viaversion.viaversion.api.type.Type OPTIONAL_UUID;
    public static final com.viaversion.viaversion.api.type.Type UUID_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type UUID_INT_ARRAY;
    public static final com.viaversion.viaversion.api.type.types.VarIntType VAR_INT;
    public static final com.viaversion.viaversion.api.type.types.minecraft.OptionalVarIntType OPTIONAL_VAR_INT;
    public static final com.viaversion.viaversion.api.type.Type VAR_INT_ARRAY_PRIMITIVE;
    public static final com.viaversion.viaversion.api.type.types.VarLongType VAR_LONG;
    public static final com.viaversion.viaversion.api.type.Type BYTE_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type UNSIGNED_BYTE_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type BOOLEAN_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type INT_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type SHORT_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type UNSIGNED_SHORT_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type DOUBLE_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type LONG_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type FLOAT_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type VAR_INT_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type VAR_LONG_ARRAY;
    public static final com.viaversion.viaversion.api.type.types.VoidType NOTHING;
    public static final com.viaversion.viaversion.api.type.Type POSITION;
    public static final com.viaversion.viaversion.api.type.Type OPTIONAL_POSITION;
    public static final com.viaversion.viaversion.api.type.Type POSITION1_14;
    public static final com.viaversion.viaversion.api.type.Type OPTIONAL_POSITION_1_14;
    public static final com.viaversion.viaversion.api.type.Type ROTATION;
    public static final com.viaversion.viaversion.api.type.Type VECTOR;
    public static final com.viaversion.viaversion.api.type.Type NBT;
    public static final com.viaversion.viaversion.api.type.Type NBT_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type GLOBAL_POSITION;
    public static final com.viaversion.viaversion.api.type.Type OPTIONAL_GLOBAL_POSITION;
    public static final com.viaversion.viaversion.api.type.Type BLOCK_CHANGE_RECORD;
    public static final com.viaversion.viaversion.api.type.Type BLOCK_CHANGE_RECORD_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type VAR_LONG_BLOCK_CHANGE_RECORD;
    public static final com.viaversion.viaversion.api.type.Type VAR_LONG_BLOCK_CHANGE_RECORD_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type VILLAGER_DATA;
    public static final com.viaversion.viaversion.api.type.Type ITEM;
    public static final com.viaversion.viaversion.api.type.Type ITEM_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type PROFILE_KEY;
    public static final com.viaversion.viaversion.api.type.Type OPTIONAL_PROFILE_KEY;
    public static final com.viaversion.viaversion.api.type.Type PLAYER_MESSAGE_SIGNATURE;
    public static final com.viaversion.viaversion.api.type.Type OPTIONAL_PLAYER_MESSAGE_SIGNATURE;
    public static final com.viaversion.viaversion.api.type.Type PLAYER_MESSAGE_SIGNATURE_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type FLAT_ITEM;
    public static final com.viaversion.viaversion.api.type.Type FLAT_VAR_INT_ITEM;
    public static final com.viaversion.viaversion.api.type.Type FLAT_ITEM_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type FLAT_VAR_INT_ITEM_ARRAY;
    public static final com.viaversion.viaversion.api.type.Type FLAT_ITEM_ARRAY_VAR_INT;
    public static final com.viaversion.viaversion.api.type.Type FLAT_VAR_INT_ITEM_ARRAY_VAR_INT;
    private final java.lang.Class outputClass;
    private final java.lang.String typeName;

    // ========== МЕТОДЫ ==========

    protected Type(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Class.getSimpleName, com.viaversion.viaversion.api.type.Type.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Type(java.lang.String arg0, java.lang.Class arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.outputClass, com.viaversion.viaversion.api.type.Type.typeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class getOutputClass() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.outputClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getTypeName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.typeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class getBaseClass() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Строковые константы: "Type|"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.typeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
