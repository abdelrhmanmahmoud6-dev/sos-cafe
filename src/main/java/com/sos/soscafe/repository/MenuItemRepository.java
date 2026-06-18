package com.sos.soscafe.repository;


import com.sos.soscafe.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, String> {
    // السطر ده بيخلي الجافا تعمل كل العمليات (إضافة، تعديل، حذف) تلقائياً
}