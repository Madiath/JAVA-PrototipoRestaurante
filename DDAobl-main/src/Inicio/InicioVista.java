/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Inicio;

import vistasCliente.vistaDispositivo;
import vistasGestor.loginGestor;

/**
 *
 * @author Lenovo
 */
public class InicioVista extends javax.swing.JFrame {

    /**
     * Creates new form InicioVista
     */
    public InicioVista() {
        initComponents();
         setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnAMenuGestor = new javax.swing.JButton();
        btnAMenuCliente = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnAMenuGestor.setText("GESTOR");
        btnAMenuGestor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAMenuGestorActionPerformed(evt);
            }
        });

        btnAMenuCliente.setText("CLIENTE");
        btnAMenuCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAMenuClienteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(82, 82, 82)
                .addComponent(btnAMenuGestor)
                .addGap(48, 48, 48)
                .addComponent(btnAMenuCliente)
                .addContainerGap(124, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(114, 114, 114)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAMenuGestor)
                    .addComponent(btnAMenuCliente))
                .addContainerGap(163, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAMenuClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAMenuClienteActionPerformed
        generarVistaCliente();       
    }//GEN-LAST:event_btnAMenuClienteActionPerformed

    private void btnAMenuGestorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAMenuGestorActionPerformed
      generarVistaGestor();
    }//GEN-LAST:event_btnAMenuGestorActionPerformed

 
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAMenuCliente;
    private javax.swing.JButton btnAMenuGestor;
    // End of variables declaration//GEN-END:variables

    private void generarVistaCliente() {
        vistaDispositivo v = new vistaDispositivo();
        v.setVisible(true);
        
    }

    private void generarVistaGestor() {
        loginGestor v = new loginGestor();
        v.setVisible(true);
    }
}
