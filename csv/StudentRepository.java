package csv;

import model.Student;

public class StudentRepository extends CsvRepository<Student>{

    public StudentRepository(String path){
        super(path);
    }

    @Override
    protected Student fromRow(String[] row){
        return new Student(row[0], row[1], row[2]);
    }

    @Override
    protected String[] toRow(Student s){
        return new String[] { 
          s.getId(), s.getName(), s.getEmail()
        };
    }

    @Override
    protected String getHeader() {
        return "id,name,email";
    }

    @Override
    protected String getId(Student s) {
        return s.getId();
    }
}
