/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
/**
 *
 * @author ASUS TUF
 */
public class BukuTableModel extends AbstractTableModel {

       private static final String[] KOLOM = {"Kode", "Judul", "Penulis", "Tahun", "Stok"};
    private List<Buku> data = new ArrayList<>();

    public void setData(List<Buku> data) {
        this.data = new ArrayList<>(data);
        fireTableDataChanged();
    }

    public Buku getBukuAt(int baris) {
        if (baris < 0 || baris >= data.size()) {
            return null;
        }
        return data.get(baris);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int column) {
        return KOLOM[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Buku b = data.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> b.kode();
            case 1 -> b.judul();
            case 2 -> b.penulis();
            case 3 -> b.tahun();
            case 4 -> b.stok();
            default -> "";
        };
    }
}
