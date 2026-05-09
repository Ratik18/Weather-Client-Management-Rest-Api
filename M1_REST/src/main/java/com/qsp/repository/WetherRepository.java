package com.qsp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.qsp.entity.WeatherReposrt;

@Repository
public interface WetherRepository extends JpaRepository<WeatherReposrt, Integer> {
//	@Query(value = "select max(id) from weather_reposrt", nativeQuery = true)
//	Integer findMaxId();
}
