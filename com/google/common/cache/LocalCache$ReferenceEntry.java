package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$ReferenceEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract interface LocalCache$ReferenceEntry {

    // ========== МЕТОДЫ ==========

    public abstract com.google.common.cache.LocalCache$ValueReference getValueReference();

    public abstract void setValueReference(com.google.common.cache.LocalCache$ValueReference arg0);

    public abstract com.google.common.cache.LocalCache$ReferenceEntry getNext();

    public abstract int getHash();

    public abstract java.lang.Object getKey();

    public abstract long getAccessTime();

    public abstract void setAccessTime(long arg0);

    public abstract com.google.common.cache.LocalCache$ReferenceEntry getNextInAccessQueue();

    public abstract void setNextInAccessQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0);

    public abstract com.google.common.cache.LocalCache$ReferenceEntry getPreviousInAccessQueue();

    public abstract void setPreviousInAccessQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0);

    public abstract long getWriteTime();

    public abstract void setWriteTime(long arg0);

    public abstract com.google.common.cache.LocalCache$ReferenceEntry getNextInWriteQueue();

    public abstract void setNextInWriteQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0);

    public abstract com.google.common.cache.LocalCache$ReferenceEntry getPreviousInWriteQueue();

    public abstract void setPreviousInWriteQueue(com.google.common.cache.LocalCache$ReferenceEntry arg0);

}
