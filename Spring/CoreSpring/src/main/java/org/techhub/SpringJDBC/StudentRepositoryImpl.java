package org.techhub.SpringJDBC;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Repository;

@Repository("studRepo")
public class StudentRepositoryImpl implements StudentRepository {

    @Autowired
    JdbcTemplate template;

    public boolean isAddStudent(Model model) {

        int value = template.update(
            "insert into sjdbcemp(empname, per) values(?, ?)",
            (PreparedStatement ps) -> {
                ps.setString(1, model.getName());
                ps.setFloat(2, model.getPer());
            });

        return value > 0;
    }

    public Optional<List<Model>> getAllStudent() {

        List<Model> studList = template.query(
            "select * from sjdbcemp",
            (rs, rowNum) -> new Model(
                rs.getInt(1),
                rs.getString(2),
                rs.getFloat(3)
            ));

        return Optional.of(studList);
    }

    public boolean isDeleteStudent(int id) {

        int value = template.update(
            "delete from sjdbcemp where sid=?",
            (PreparedStatement ps) -> ps.setInt(1, id)
        );

        return value > 0;
    }

    public Model getUpdatedStudent(Model model) {

        int value = template.update(
            "update sjdbcemp set empname=?, per=? where sid=?",
            (PreparedStatementSetter) ps -> {
                ps.setString(1, model.getName());
                ps.setFloat(2, model.getPer());
                ps.setInt(3, model.getId());
            }
        );

        if (value > 0) {
            return model;
        } else {
            return null;
        }
    }
}