package com.example.currconv.repository;
import com.example.currconv.model.ConversionHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoryRepository extends JpaRepository<ConversionHistory, Long> {

}
