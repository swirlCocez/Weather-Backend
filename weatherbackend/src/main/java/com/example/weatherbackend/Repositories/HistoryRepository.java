package com.example.weatherbackend.Repositories;

import com.example.weatherbackend.Entities.SearchHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoryRepository extends JpaRepository<SearchHistory, Long> {

}
