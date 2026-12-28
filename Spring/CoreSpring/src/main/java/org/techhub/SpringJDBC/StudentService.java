package org.techhub.SpringJDBC;
import java.util.List;
import java.util.Optional;
import org.techhub.SpringJDBC.Model;

public interface StudentService {

	public boolean isAddStudent(Model model);
	public Optional<List<Model>>getAllModel();
	public boolean isDeleteStudent(int id);
	public Model getUpdateStudent(Model model);
	
}
