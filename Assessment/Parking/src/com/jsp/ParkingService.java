package com.jsp;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class ParkingService {

    public static List<Integer> freeSpots(int capacity, List<Integer> occupied) {
        List<Integer> free = new ArrayList<>();
        if (capacity <= 0) {
            return free;
        }

        Set<Integer> filled = (occupied != null) ? new HashSet<>(occupied) : new HashSet<>();

        for (int i = 1; i <= capacity; i++) {
            if (!filled.contains(i)) {
                free.add(i);
            }
        }
        
        return free;
    }
}