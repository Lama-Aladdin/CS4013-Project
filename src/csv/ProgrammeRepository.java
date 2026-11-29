package csv;

import model.Department;
import model.Programme;
import model.ResearchProgramme;
import model.TaughtPostgradProgramme;
import model.UndergradProgramme;

/**
 * Loads and saves programmes from csv/programmes.csv.
 * Columns: code, name, type, durationYears, departmentCode, dissertation.
 * The type column decides which kind of programme is created.
 */
public class ProgrammeRepository extends CsvRepository<Programme> {

    private final DepartmentRepository departments;

    /**
     * @param path the programmes CSV file
     * @param departments the already-loaded departments
     */
    public ProgrammeRepository(String path, DepartmentRepository departments) {
        super(path);
        this.departments = departments;
    }

    /**
     * Builds the right type of programme and adds it to its department.
     *
     * @param row the values code, name, type, durationYears, departmentCode, dissertation
     * @return the programme
     * @throws IllegalStateException if the department or programme type is unknown
     */
    @Override
    protected Programme fromRow(String[] row) {
        Department d = departments.findById(row[4]);
        if (d == null) {
            throw new IllegalStateException("Unknown department " + row[4] + " in programmes.csv");
        }
        int years = Integer.parseInt(row[3]);
        Programme p;
        switch (row[2]) {
            case "Undergraduate":
                p = new UndergradProgramme(row[0], row[1], years, d);
                break;
            case "Taught Postgraduate":
                p = new TaughtPostgradProgramme(row[0], row[1], years, d, row[5]);
                break;
            case "Research":
                p = new ResearchProgramme(row[0], row[1], years, d);
                break;
            default:
                throw new IllegalStateException("Unknown programme type " + row[2]);
        }
        d.addProgramme(p);
        return p;
    }

    /**
     * @param p the programme
     * @return the values code, name, type, durationYears, departmentCode, dissertation
     */
    @Override
    protected String[] toRow(Programme p) {
        String dissertation = (p instanceof TaughtPostgradProgramme)
                ? ((TaughtPostgradProgramme) p).getDissertation() : "";
        return new String[] {
            p.getCode(), p.getName(), p.getLevel(),
            String.valueOf(p.getDurationYears()), p.getDepartment().getCode(), dissertation
        };
    }

    /**
     * @return "code,name,type,durationYears,departmentCode,dissertation"
     */
    @Override
    protected String getHeader() {
        return "code,name,type,durationYears,departmentCode,dissertation";
    }

    /**
     * @param p the programme
     * @return the programme code
     */
    @Override
    protected String getId(Programme p) {
        return p.getCode();
    }
}
