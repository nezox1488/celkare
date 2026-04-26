package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/Headers.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Headers implements java.lang.Iterable {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object get(java.lang.Object arg0);

    public abstract java.lang.Object get(java.lang.Object arg0, java.lang.Object arg1);

    public abstract java.lang.Object getAndRemove(java.lang.Object arg0);

    public abstract java.lang.Object getAndRemove(java.lang.Object arg0, java.lang.Object arg1);

    public abstract java.util.List getAll(java.lang.Object arg0);

    public abstract java.util.List getAllAndRemove(java.lang.Object arg0);

    public abstract java.lang.Boolean getBoolean(java.lang.Object arg0);

    public abstract boolean getBoolean(java.lang.Object arg0, boolean arg1);

    public abstract java.lang.Byte getByte(java.lang.Object arg0);

    public abstract byte getByte(java.lang.Object arg0, byte arg1);

    public abstract java.lang.Character getChar(java.lang.Object arg0);

    public abstract char getChar(java.lang.Object arg0, char arg1);

    public abstract java.lang.Short getShort(java.lang.Object arg0);

    public abstract short getShort(java.lang.Object arg0, short arg1);

    public abstract java.lang.Integer getInt(java.lang.Object arg0);

    public abstract int getInt(java.lang.Object arg0, int arg1);

    public abstract java.lang.Long getLong(java.lang.Object arg0);

    public abstract long getLong(java.lang.Object arg0, long arg1);

    public abstract java.lang.Float getFloat(java.lang.Object arg0);

    public abstract float getFloat(java.lang.Object arg0, float arg1);

    public abstract java.lang.Double getDouble(java.lang.Object arg0);

    public abstract double getDouble(java.lang.Object arg0, double arg1);

    public abstract java.lang.Long getTimeMillis(java.lang.Object arg0);

    public abstract long getTimeMillis(java.lang.Object arg0, long arg1);

    public abstract java.lang.Boolean getBooleanAndRemove(java.lang.Object arg0);

    public abstract boolean getBooleanAndRemove(java.lang.Object arg0, boolean arg1);

    public abstract java.lang.Byte getByteAndRemove(java.lang.Object arg0);

    public abstract byte getByteAndRemove(java.lang.Object arg0, byte arg1);

    public abstract java.lang.Character getCharAndRemove(java.lang.Object arg0);

    public abstract char getCharAndRemove(java.lang.Object arg0, char arg1);

    public abstract java.lang.Short getShortAndRemove(java.lang.Object arg0);

    public abstract short getShortAndRemove(java.lang.Object arg0, short arg1);

    public abstract java.lang.Integer getIntAndRemove(java.lang.Object arg0);

    public abstract int getIntAndRemove(java.lang.Object arg0, int arg1);

    public abstract java.lang.Long getLongAndRemove(java.lang.Object arg0);

    public abstract long getLongAndRemove(java.lang.Object arg0, long arg1);

    public abstract java.lang.Float getFloatAndRemove(java.lang.Object arg0);

    public abstract float getFloatAndRemove(java.lang.Object arg0, float arg1);

    public abstract java.lang.Double getDoubleAndRemove(java.lang.Object arg0);

    public abstract double getDoubleAndRemove(java.lang.Object arg0, double arg1);

    public abstract java.lang.Long getTimeMillisAndRemove(java.lang.Object arg0);

    public abstract long getTimeMillisAndRemove(java.lang.Object arg0, long arg1);

    public abstract boolean contains(java.lang.Object arg0);

    public abstract boolean contains(java.lang.Object arg0, java.lang.Object arg1);

    public abstract boolean containsObject(java.lang.Object arg0, java.lang.Object arg1);

    public abstract boolean containsBoolean(java.lang.Object arg0, boolean arg1);

    public abstract boolean containsByte(java.lang.Object arg0, byte arg1);

    public abstract boolean containsChar(java.lang.Object arg0, char arg1);

    public abstract boolean containsShort(java.lang.Object arg0, short arg1);

    public abstract boolean containsInt(java.lang.Object arg0, int arg1);

    public abstract boolean containsLong(java.lang.Object arg0, long arg1);

    public abstract boolean containsFloat(java.lang.Object arg0, float arg1);

    public abstract boolean containsDouble(java.lang.Object arg0, double arg1);

    public abstract boolean containsTimeMillis(java.lang.Object arg0, long arg1);

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract java.util.Set names();

    public abstract io.netty.handler.codec.Headers add(java.lang.Object arg0, java.lang.Object arg1);

    public abstract io.netty.handler.codec.Headers add(java.lang.Object arg0, java.lang.Iterable arg1);

    public abstract io.netty.handler.codec.Headers add(java.lang.Object arg0, java.lang.Object[] arg1);

    public abstract io.netty.handler.codec.Headers addObject(java.lang.Object arg0, java.lang.Object arg1);

    public abstract io.netty.handler.codec.Headers addObject(java.lang.Object arg0, java.lang.Iterable arg1);

    public abstract io.netty.handler.codec.Headers addObject(java.lang.Object arg0, java.lang.Object[] arg1);

    public abstract io.netty.handler.codec.Headers addBoolean(java.lang.Object arg0, boolean arg1);

    public abstract io.netty.handler.codec.Headers addByte(java.lang.Object arg0, byte arg1);

    public abstract io.netty.handler.codec.Headers addChar(java.lang.Object arg0, char arg1);

    public abstract io.netty.handler.codec.Headers addShort(java.lang.Object arg0, short arg1);

    public abstract io.netty.handler.codec.Headers addInt(java.lang.Object arg0, int arg1);

    public abstract io.netty.handler.codec.Headers addLong(java.lang.Object arg0, long arg1);

    public abstract io.netty.handler.codec.Headers addFloat(java.lang.Object arg0, float arg1);

    public abstract io.netty.handler.codec.Headers addDouble(java.lang.Object arg0, double arg1);

    public abstract io.netty.handler.codec.Headers addTimeMillis(java.lang.Object arg0, long arg1);

    public abstract io.netty.handler.codec.Headers add(io.netty.handler.codec.Headers arg0);

    public abstract io.netty.handler.codec.Headers set(java.lang.Object arg0, java.lang.Object arg1);

    public abstract io.netty.handler.codec.Headers set(java.lang.Object arg0, java.lang.Iterable arg1);

    public abstract io.netty.handler.codec.Headers set(java.lang.Object arg0, java.lang.Object[] arg1);

    public abstract io.netty.handler.codec.Headers setObject(java.lang.Object arg0, java.lang.Object arg1);

    public abstract io.netty.handler.codec.Headers setObject(java.lang.Object arg0, java.lang.Iterable arg1);

    public abstract io.netty.handler.codec.Headers setObject(java.lang.Object arg0, java.lang.Object[] arg1);

    public abstract io.netty.handler.codec.Headers setBoolean(java.lang.Object arg0, boolean arg1);

    public abstract io.netty.handler.codec.Headers setByte(java.lang.Object arg0, byte arg1);

    public abstract io.netty.handler.codec.Headers setChar(java.lang.Object arg0, char arg1);

    public abstract io.netty.handler.codec.Headers setShort(java.lang.Object arg0, short arg1);

    public abstract io.netty.handler.codec.Headers setInt(java.lang.Object arg0, int arg1);

    public abstract io.netty.handler.codec.Headers setLong(java.lang.Object arg0, long arg1);

    public abstract io.netty.handler.codec.Headers setFloat(java.lang.Object arg0, float arg1);

    public abstract io.netty.handler.codec.Headers setDouble(java.lang.Object arg0, double arg1);

    public abstract io.netty.handler.codec.Headers setTimeMillis(java.lang.Object arg0, long arg1);

    public abstract io.netty.handler.codec.Headers set(io.netty.handler.codec.Headers arg0);

    public abstract io.netty.handler.codec.Headers setAll(io.netty.handler.codec.Headers arg0);

    public abstract boolean remove(java.lang.Object arg0);

    public abstract io.netty.handler.codec.Headers clear();

    public abstract java.util.Iterator iterator();

}
