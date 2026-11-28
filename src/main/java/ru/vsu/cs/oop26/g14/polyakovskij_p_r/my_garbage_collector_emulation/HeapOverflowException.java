package ru.vsu.cs.oop26.g14.polyakovskij_p_r.my_garbage_collector_emulation;

public class HeapOverflowException extends RuntimeException {
    public HeapOverflowException(String message) {
        super(message);
    }
}
