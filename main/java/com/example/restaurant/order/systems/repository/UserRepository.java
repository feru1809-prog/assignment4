package com.example.restaurant.order.systems.repository;

import com.example.restaurant.order.systems.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface UserRepository {
}
package com.example.restaurant.order.systems.repository;
import com.example.restaurant.order.systems.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface UserRepository extends JpaRepository<User,Long> {
}