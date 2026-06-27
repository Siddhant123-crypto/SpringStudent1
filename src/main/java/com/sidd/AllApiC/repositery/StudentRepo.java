package com.sidd.AllApiC.repositery;

import com.sidd.AllApiC.entity.Student;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepo
        extends JpaRepository<Student,Long> {
    @Query(
            value=
                    "select * from student where active=true",
            nativeQuery=true
    )
    List<Student> getActiveStudent();
    @Transactional
    @Modifying
    @Query(
            value=
                    "update student set active=false where id=:id and active=true",
            nativeQuery=true
    )
    void softDelete(
            @Param("id")
            long id
    );
}
