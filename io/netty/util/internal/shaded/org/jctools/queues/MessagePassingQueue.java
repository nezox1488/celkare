package io.netty.util.internal.shaded.org.jctools.queues;

// Декомпилировано с демаппингом из: io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface MessagePassingQueue {

    // ========== ПОЛЯ ==========
    public static final int UNBOUNDED_CAPACITY = -1;

    // ========== МЕТОДЫ ==========

    public abstract boolean offer(java.lang.Object arg0);

    public abstract java.lang.Object poll();

    public abstract java.lang.Object peek();

    public abstract int size();

    public abstract void clear();

    public abstract boolean isEmpty();

    public abstract int capacity();

    public abstract boolean relaxedOffer(java.lang.Object arg0);

    public abstract java.lang.Object relaxedPoll();

    public abstract java.lang.Object relaxedPeek();

    public abstract int drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0);

    public abstract int fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0);

    public abstract int drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0, int arg1);

    public abstract int fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0, int arg1);

    public abstract void drain(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Consumer arg0, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy arg1, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition arg2);

    public abstract void fill(io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$Supplier arg0, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$WaitStrategy arg1, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue$ExitCondition arg2);

}
