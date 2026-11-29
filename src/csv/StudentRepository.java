package csv;

import model.Student;

/**
 * Loads and saves students from csv/students.csv.
 * Columns: id, name, email.
 */
public class StudentRepository extends CsvRepository<Student>{

    /**
     * @param path the students CSV file
     */
    public StudentRepository(String path){
        super(path);
    }

    /**
     * @param row the values id, name, email
     * @return the student
     */
    @Override
    protected Student fromRow(String[] row){
        return new Student(row[0], row[1], row[2]);
    }

    /**
     * @param s the student
     * @return the values id, name, email
     */
    @Override
    protected String[] toRow(Student s){
        return new String[] { 
          s.getId(), s.getName(), s.getEmail()
        };
    }

    /**
     * @return "id,name,email"
     */
    @Override
    protected String getHeader() {
        return "id,name,email";
    }

    /**
     * @param s the student
     * @return the student's ID
     */
    @Override
    protected String getId(Student s) {
        return s.getId();
    }
}
