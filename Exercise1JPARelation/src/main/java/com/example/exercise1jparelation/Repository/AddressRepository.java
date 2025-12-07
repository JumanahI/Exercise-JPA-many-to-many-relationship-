package com.example.exercise1jparelation.Repository;

import com.example.exercise1jparelation.Model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address ,Integer> {

    Address findAddressById(Integer id);
}
