package org.techhub.SpringJDBC;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("studService")
public class StudentServiceImpl implements StudentService{

	
	@Autowired
	StudentRepository studRepo;
	@Override
	public boolean isAddStudent(Model model) {
		// TODO Auto-generated method stub
		return studRepo.isAddStudent(model);
	}

	@Override
	public Optional<List<Model>> getAllModel() {
		// TODO Auto-generated method stub
		return studRepo.getAllStudent();
	}

	@Override
	public boolean isDeleteStudent(int id) {
		// TODO Auto-generated method stub
		return studRepo.isDeleteStudent(id);
	}

	@Override
	public Model getUpdateStudent(Model model) {
		// TODO Auto-generated method stub
		return studRepo.getUpdatedStudent(model);
	}
	
	
}
