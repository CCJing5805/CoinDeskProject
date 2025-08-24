package org.example.coindeskdemo.repository;

import org.example.coindeskdemo.model.CurrencyId;
import org.example.coindeskdemo.model.CurrencyPo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CurrencyRepository extends JpaRepository<CurrencyPo, CurrencyId> {
}
