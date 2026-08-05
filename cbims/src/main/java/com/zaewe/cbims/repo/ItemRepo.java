package com.zaewe.cbims.repo;

import com.zaewe.cbims.model.item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepo extends JpaRepository<item, Long> {

}
