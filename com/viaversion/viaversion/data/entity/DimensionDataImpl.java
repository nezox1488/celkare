package com.viaversion.viaversion.data.entity;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/data/entity/DimensionDataImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class DimensionDataImpl implements com.viaversion.viaversion.api.data.entity.DimensionData {

    // ========== ПОЛЯ ==========
    private final int minY;
    private final int height;

    // ========== МЕТОДЫ ==========

    public DimensionDataImpl(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.data.entity.DimensionDataImpl.minY, com.viaversion.viaversion.data.entity.DimensionDataImpl.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DimensionDataImpl(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 57
        // Строковые константы: "height", "height missing in dimension da...", "min_y" и еще 1
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.NumberTag.asInt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.viaversion.viaversion.data.entity.DimensionDataImpl.height, com.viaversion.viaversion.data.entity.DimensionDataImpl.minY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int minY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.data.entity.DimensionDataImpl.minY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int height() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.data.entity.DimensionDataImpl.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "DimensionData{minY=", ", height="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.data.entity.DimensionDataImpl.minY, com.viaversion.viaversion.data.entity.DimensionDataImpl.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
