package ru.vsu.cs.oop26.g14.polyakovskij_p_r.my_garbage_collector_emulation;

import java.util.ArrayList;
import java.util.List;

public class Heap {
    private static final Heap instance_ = new Heap();
    private final List<MemoryBlock> memory_ = new ArrayList<>();
    private Heap() {}

    public static Heap getInstance() { return instance_; }
}
