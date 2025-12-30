package com.LLD_Parking_lot.repositories;

import com.LLD_Parking_lot.models.Gate;

import java.util.HashMap;
import java.util.Optional;

public class GateRepository {
    private HashMap<Long, Gate> gates = new HashMap<>();

    public Optional<Gate> getGateById(Long id) {
        return Optional.of(gates.get(id));
    }
}
