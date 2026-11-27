package ru.vsu.cs.oop26.g14.polyakovskij_p_r.my_garbage_collector_emulation;

public interface GCStrategy {
    void collect(Heap heap);
}
