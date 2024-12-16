package com.itm.space.reviewservice.repository;

import com.itm.space.reviewservice.domain.Slot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SlotRepository extends JpaRepository<Slot, UUID> {
}
