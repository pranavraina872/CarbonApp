package com.carbon.carbon.repository;

import com.carbon.carbon.entity.EnergyUsage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnergyUsageRepo extends JpaRepository<EnergyUsage, Long>
{
}
