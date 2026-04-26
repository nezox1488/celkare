package com.viaversion.viabackwards.api.rewriters;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/rewriters/LegacySoundRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class LegacySoundRewriter extends com.viaversion.viaversion.api.rewriter.RewriterBase {

    // ========== ПОЛЯ ==========
    protected final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap soundRewrites;

    // ========== МЕТОДЫ ==========

    protected LegacySoundRewriter(com.viaversion.viabackwards.api.BackwardsProtocol arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.api.rewriter.RewriterBase.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter.soundRewrites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter$SoundData added(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Числовые константы: -1.0
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter.added
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter$SoundData added(int arg0, int arg1, float arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter$SoundData.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter.soundRewrites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter$SoundData removed(int arg0) {
        // Байткод инструкций: 16
        // Числовые константы: -1.0
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter$SoundData.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter.soundRewrites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int handleSounds(int arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter$SoundData.getReplacementSound, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.int2ObjectEntrySet, com.viaversion.viaversion.libs.fastutil.objects.ObjectSet.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter.soundRewrites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasPitch(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter$SoundData.isChangePitch
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter.soundRewrites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float handlePitch(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter$SoundData.getNewPitch
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.LegacySoundRewriter.soundRewrites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
