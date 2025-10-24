package com.murion.Murion.Repository;

import com.murion.Murion.Entity.RssAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RssAlertRepository extends JpaRepository<RssAlert,Long> {

}
