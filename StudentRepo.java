package org.snad.SpringBootDay2.Repository;

import java.util.List;

import org.snad.SpringBootDay2.dto.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

	List<Student> name(String name);
	
	List<Student> marks(int marks);
}
