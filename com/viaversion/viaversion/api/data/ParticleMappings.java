package com.viaversion.viaversion.api.data;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/data/ParticleMappings.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ParticleMappings extends com.viaversion.viaversion.api.data.FullMappingsBase {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.ints.IntList itemParticleIds;
    private final com.viaversion.viaversion.libs.fastutil.ints.IntList blockParticleIds;

    // ========== МЕТОДЫ ==========

    public ParticleMappings(com.viaversion.viaversion.libs.gson.JsonArray arg0, com.viaversion.viaversion.libs.gson.JsonArray arg1, com.viaversion.viaversion.api.data.Mappings arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "block", "falling_dust", "block_marker" и еще 1
        // Вызовы методов: com.viaversion.viaversion.api.data.FullMappingsBase.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.<init>, com.viaversion.viaversion.api.data.ParticleMappings.addBlockParticle, com.viaversion.viaversion.api.data.ParticleMappings.addItemParticle
        // Доступ к полям: com.viaversion.viaversion.api.data.ParticleMappings.itemParticleIds, com.viaversion.viaversion.api.data.ParticleMappings.blockParticleIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addItemParticle(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.api.data.ParticleMappings.id, com.viaversion.viaversion.libs.fastutil.ints.IntList.add
        // Доступ к полям: com.viaversion.viaversion.api.data.ParticleMappings.itemParticleIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addBlockParticle(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.api.data.ParticleMappings.id, com.viaversion.viaversion.libs.fastutil.ints.IntList.add
        // Доступ к полям: com.viaversion.viaversion.api.data.ParticleMappings.blockParticleIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBlockParticle(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.contains
        // Доступ к полям: com.viaversion.viaversion.api.data.ParticleMappings.blockParticleIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isItemParticle(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.contains
        // Доступ к полям: com.viaversion.viaversion.api.data.ParticleMappings.itemParticleIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getBlockId() {
        // Байткод инструкций: 4
        // Строковые константы: "block"
        // Вызовы методов: com.viaversion.viaversion.api.data.ParticleMappings.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getFallingDustId() {
        // Байткод инструкций: 4
        // Строковые константы: "falling_dust"
        // Вызовы методов: com.viaversion.viaversion.api.data.ParticleMappings.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getItemId() {
        // Байткод инструкций: 4
        // Строковые константы: "item"
        // Вызовы методов: com.viaversion.viaversion.api.data.ParticleMappings.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
