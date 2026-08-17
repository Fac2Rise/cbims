package com.zaewe.cbims.repo;

import com.zaewe.cbims.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepo extends JpaRepository<Item, Long> {

}
