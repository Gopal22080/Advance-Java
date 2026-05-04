package com.example.demo.Repo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Categorys;

public interface CategoryRepo extends JpaRepository<Categorys, Integer> {

	
}
