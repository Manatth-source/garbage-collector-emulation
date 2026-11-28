package ru.vsu.cs.oop26.g14.polyakovskij_p_r.my_garbage_collector_emulation;

import java.util.ArrayDeque;
import java.util.Queue;

public class MarkSweepStrategy implements GCStrategy {
    @Override
    public void collect(Heap heap) {
        Queue<MemoryBlock> queue = new ArrayDeque<>();

        for (MemoryBlock root : heap.getRoots()) {
            if (!root.isMarked()) {
                root.mark();
                queue.add(root);
            }
        }

        while (!queue.isEmpty()) {
            MemoryBlock current = queue.poll();
            for (MemoryBlock next : current.getReferences()) {
                if (!next.isMarked()) {
                    next.mark();
                    queue.add(next);
                }
            }
        }

        heap.sweep();
    }
}
