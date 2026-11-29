package csv;

import model.Department;
import model.Programme;
import model.ResearchProgramme;
import model.TaughtPostgradProgramme;
import model.UndergradProgramme;

/** Loads and saves programmes from csv/programmes.csv. */
public class ProgrammeRepository extends CsvRepository<Programme> {

    private final DepartmentRepository departments;

    /**
     * @param path the programmes CSV file
     * @param departments already-loaded departments
     */
    public ProgrammeRepository(String path, DepartmentRepository departments) {
        super(path);
        this.departments = departments;
    }

    /** Columns: code, name, type, durationYears, departmentCode */
    @Override
    protected Programme fromRow(String[] row) {
        Department d = departments.findById(row[4]);
        if (d == null) {
            throw new IllegalStateException("Unknown department " + row[4] + " in programmes.csv");
        }
        int years = Integer.parseInt(row[3]);                     // ← text "4" → number 4
        Programme p;                                              // ← declared as the abstract type
        switch (row[2]) {                                         // ← the type column picks the subclass
            case "Undergraduate":
                p = new UndergradProgramme(row[0], row[1], years, d);
                break;
            case "Taught Postgraduate":
                p = new TaughtPostgradProgramme(row[0], row[1], years, d);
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

    @Override
    protected String[] toRow(Programme p) {
        return new String[] {
            p.getCode(), p.getName(), p.getLevel(),               // ← POLYMORPHISM: each type answers itself
            String.valueOf(p.getDurationYears()), p.getDepartment().getCode()
        };
    }

    @Override
    protected String getHeader() {
        return "code,name,type,durationYears,departmentCode";
    }

    @Override
    protected String getId(Programme p) {
        return p.getCode();
    }
}
