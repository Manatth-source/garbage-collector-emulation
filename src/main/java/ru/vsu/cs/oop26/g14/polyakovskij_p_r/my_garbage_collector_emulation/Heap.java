package ru.vsu.cs.oop26.g14.polyakovskij_p_r.my_garbage_collector_emulation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Heap {
    private static final Heap instance_ = new Heap();
    private final List<MemoryBlock> memory_ = new ArrayList<>();
    private final List<MemoryBlock> roots_ = new ArrayList<>();
    private final List<HeapListener> listeners_ = new ArrayList<>();
    private static final int CAPACITY = 1000;
    private int nextId_ = 1;
    private Heap() {}

    public static Heap getInstance() { return instance_; }

    public MemoryBlock allocate(int size)
    {
        if (size <= 0)
            throw new IllegalArgumentException("Нельзя выделить отрицательный размер байт");

        if (getUsedMemory() + size > CAPACITY)
            notifyHeapOverflow();

        if (getUsedMemory() + size > CAPACITY)
            throw new HeapOverflowException("Куча переполнена");

        MemoryBlock newBlock = new MemoryBlock(nextId_++, size);
        memory_.add(newBlock);
        return newBlock;
    }

    public void sweep()
    {
        Iterator<MemoryBlock> it = memory_.iterator();
        while (it.hasNext()) {
            MemoryBlock block = it.next();
            if (block.isMarked()) {
                block.unMark();
            } else {
                it.remove();
            }
        }
    }

    public void addRoot(MemoryBlock root)
    {
        if (root == null)
            throw new IllegalArgumentException("Корень не может быть null");
        roots_.add(root);
    }

    public void removeRoot(MemoryBlock root)
    {
        roots_.remove(root);
    }

    public int getUsedMemory()
    {
        int sum = 0;
        for (MemoryBlock b : memory_) {
            sum += b.getSize();
        }
        return sum;
    }

    public List<MemoryBlock> getRoots() { return Collections.unmodifiableList(roots_); };

    public void subscribe(HeapListener listener) { listeners_.add(listener); }

    private void notifyHeapOverflow()
    {
        for (HeapListener l : new ArrayList<>(listeners_)) {
            l.heapOverflow();
        }
    }
}
