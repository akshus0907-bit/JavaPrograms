package org.techhub.SpringJDBC;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {
	public boolean isAddStudent(Model model);
	public Optional <List<Model>>getAllStudent();
	public boolean isDeleteStudent(int id);
	public Model getUpdatedStudent(Model model);

}
