package com.invyra.core.item.repository;
import com.invyra.core.item.model.ItemEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<ItemEntity, Long> {

}