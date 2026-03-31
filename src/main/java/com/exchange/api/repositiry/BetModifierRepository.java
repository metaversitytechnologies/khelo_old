package com.exchange.api.repositiry;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.exchange.api.bean.BetModifier;

public interface BetModifierRepository extends MongoRepository<BetModifier,String> {
    Optional<BetModifier> findBySubAdminId(int subAdminId);
    Optional<BetModifier> findById(String id);
    List<BetModifier> findBySubAdminIdIn(List<Integer> SubAdminId);

    BetModifier findAllBySubAdminId(int subAdminId);

    BetModifier findByUserId(String userId);
}