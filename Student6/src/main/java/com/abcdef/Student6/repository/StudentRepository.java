package com.abcdef.Student6.repository;

import com.abcdef.Student6.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public interface StudentRepository extends JpaRepository <Student , String> {

}
