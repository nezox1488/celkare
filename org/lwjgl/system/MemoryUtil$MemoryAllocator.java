package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/MemoryUtil$MemoryAllocator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface MemoryUtil$MemoryAllocator {

    // ========== МЕТОДЫ ==========

    public abstract long getMalloc();

    public abstract long getCalloc();

    public abstract long getRealloc();

    public abstract long getFree();

    public abstract long getAlignedAlloc();

    public abstract long getAlignedFree();

    public abstract long malloc(long arg0);

    public abstract long calloc(long arg0, long arg1);

    public abstract long realloc(long arg0, long arg1);

    public abstract void free(long arg0);

    public abstract long aligned_alloc(long arg0, long arg1);

    public abstract void aligned_free(long arg0);

}
