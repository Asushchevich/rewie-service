package com.itm.space.reviewservice.repository;

import com.itm.space.reviewservice.domain.Slot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SlotsEntityRepository extends JpaRepository<Slot, UUID> {

}