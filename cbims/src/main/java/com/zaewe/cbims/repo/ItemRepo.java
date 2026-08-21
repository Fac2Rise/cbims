package com.zaewe.cbims.repo;

import com.zaewe.cbims.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ItemRepo extends JpaRepository<Item, Long> {

    Optional<Item> findByItemCode (String itemCode);
}
