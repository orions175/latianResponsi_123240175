package latihanresponsi.model.recruit;

import latihanresponsi.model.recruit.ModelRecruit;
import javax.swing.table.AbstractTableModel;
import java.util.List;

/**
 * Sebenarnya fungsi class ini satu si cuma buat Jtable aja di panel nanti
 * @author Orions29
 */
public class ModelTable extends AbstractTableModel {

    private final List<ModelRecruit> listMahasiswa;
    private final String[] columnNames = {"Name", "Path", "Writing", "Coding", "Interview", "Score", "Status"};

    public ModelTable(List<ModelRecruit> listMahasiswa) {
        this.listMahasiswa = listMahasiswa;
    }

    @Override
    public int getRowCount() {
        return listMahasiswa.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ModelRecruit m = listMahasiswa.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return m.getNama();
            case 1:
                return m.getPath();
            case 2:
                return m.getWriting();
            case 3:
                return m.getCoding();
            case 4:
                return m.getInterview();
            case 5:
                return m.getScore();
            case 6:
                return m.getStatus();
            default:
                return null;
        }
    }
}
