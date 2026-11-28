package ru.vsu.cs.oop26.g14.polyakovskij_p_r.my_garbage_collector_emulation;

public class GarbageCollector implements HeapListener{
    private final Heap heap_;
    private GCStrategy strategy_;

    public GarbageCollector(Heap heap, GCStrategy strategy) {
        heap_ = heap;
        heap_.subscribe(this);
        strategy_ = strategy;
    }

    public void run() { strategy_.collect(heap_); }

    public void setStrategy(GCStrategy newStrategy) { strategy_ = newStrategy; }

    @Override
    public void heapOverflow() {
        run();
    }
}
