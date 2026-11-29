package csv;

import model.Module;

/**
 * Loads and saves modules from csv/modules.csv.
 * Columns: code, title, credits, semester, lecturer.
 *
 * @author Hugh
 */
public class ModuleRepository extends CsvRepository<Module> {

    public ModuleRepository(String path) {
        super(path);
    }

    @Override
    protected Module fromRow(String[] row) {
        return new Module(
            row[0],
            row[1],
            Integer.parseInt(row[2]),
            Integer.parseInt(row[3]),
            row[4]
        );
    }

    @Override
    protected String[] toRow(Module m) {
        return new String[] {
            m.getCode(),
            m.getTitle(),
            String.valueOf(m.getCredits()),
            String.valueOf(m.getSemester()),
            m.getLecturer()
        };
    }

    @Override
    protected String getHeader() {
        return "code,title,credits,semester,lecturer";
    }

    @Override
    protected String getId(Module m) {
        return m.getCode();
    }
}
