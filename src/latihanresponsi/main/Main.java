/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihanresponsi.main;

import latihanresponsi.model.ConnectorDB;
import latihanresponsi.views.PanelRecruitment;

/**
 *
 * @author Orions29
 */
public class Main {
    public static void main(String[] args) {
        // Ngetest KOneksi DB
        ConnectorDB.getConnection();
        javax.swing.JFrame frame = new javax.swing.JFrame("Aplikasi Recruitment");
        frame.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
        PanelRecruitment apalah = new PanelRecruitment();
        frame.add(apalah);
//        Ngatur otomatis ukuran kek flexbox lah
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
