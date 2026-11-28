package ru.vsu.cs.oop26.g14.polyakovskij_p_r.my_garbage_collector_emulation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MemoryBlock {
    private final int id_;
    private final int size_;
    private final List<MemoryBlock> references_ = new ArrayList<>();
    private boolean marked_;

    public MemoryBlock(int id, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Размер блока должен быть положительным");
        }
        id_ = id;
        size_ = size;
    }

    public List<MemoryBlock> getReferences() { return Collections.unmodifiableList(references_); }

    public void addReference(MemoryBlock target) {
        if (target == null) {
            throw new IllegalArgumentException("Ссылка не может быть null");
        }
        if (!references_.contains(target)) {
            references_.add(target);
        }
    }

    public void removeReference(MemoryBlock target) { references_.remove(target); }

    @Override
    public String toString() { return "Block#" + id_ + "(" + size_ + ")"; }

    public boolean isMarked() { return marked_; }
    public void mark() { marked_ = true; }
    public void unMark() { marked_ = false; }

    public int getId() { return id_; }
    public int getSize() { return size_; }
}
