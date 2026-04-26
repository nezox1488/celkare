package baritone.utils.type;

// Декомпилировано с демаппингом из: baritone/utils/type/VarInt.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class VarInt {

    // ========== ПОЛЯ ==========
    private final int size;
    private final int value;
    private final byte[] serialized;

    // ========== МЕТОДЫ ==========

    public final int getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.utils.type.VarInt.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static byte[] serialize0(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayList.<init>, it.unimi.dsi.fastutil.bytes.ByteList.add, it.unimi.dsi.fastutil.bytes.ByteList.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getSize() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.utils.type.VarInt.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public VarInt(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, baritone.utils.type.VarInt.serialize0
        // Доступ к полям: baritone.utils.type.VarInt.value, baritone.utils.type.VarInt.serialized, baritone.utils.type.VarInt.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static baritone.utils.type.VarInt read(byte[] arg0, int arg1) {
        // Байткод инструкций: 45
        // Строковые константы: "VarInt size cannot exceed 5 by..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, baritone.utils.type.VarInt.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.utils.type.VarInt read(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.utils.type.VarInt.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final byte[] serialize() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.utils.type.VarInt.serialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
