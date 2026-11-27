package ru.vsu.cs.oop26.g14.polyakovskij_p_r.my_garbage_collector_emulation;

public class GarbageCollector {
    private GCStrategy strategy_;
    private final Heap heap_;

    public GarbageCollector(Heap heap, GCStrategy strategy) {
        heap_ = heap;
        strategy_ = strategy;
    }

    public void run() { strategy_.collect(heap_); }
}
