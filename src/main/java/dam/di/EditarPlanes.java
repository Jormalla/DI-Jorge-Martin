/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package dam.di;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import dam.di.config.Config;
import dam.di.disenios.ColorDisenio;
import dam.di.disenios.Componentes;
import dam.di.exceptions.ArchivoCorruptoException;

/**
 *
 * @author A
 */
public class EditarPlanes extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger
            .getLogger(EditarPlanes.class.getName());

    /**
     * Creates new form EditarPlanes
     */
    public EditarPlanes(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        Componentes.aplicarTema(this);
        btnCerrar.setBackground(java.awt.Color.decode(ColorDisenio.GRIS));
        cargarPlanes();
    }

    /**
     * Método que carga los planes económicos
     */
    public void cargarPlanes() {
        Path archivo = Config.RUTA_PLANES;
        try {
            // Comprueba si existe la ruta - la crea si no
            if (!Files.exists(archivo) || !Files.isRegularFile(archivo)) {
                Files.createDirectories(archivo.getParent());
                Files.createFile(archivo);
                // Escribe la cabecera en el csv
                List<String> lineas = new ArrayList<>();
                lineas.add(Config.CABECERA_PLANES);
                lineas.add(String.valueOf(Config.PRECIO_DIARIO_DEFAULT) + ";"
                        + String.valueOf(Config.PRECIO_SEMANAL_DEFAULT) + ";" +
                        String.valueOf(Config.PRECIO_MENSUAL_DEFAULT));
                Files.write(archivo, lineas, StandardCharsets.UTF_8);
            }

            // Lee el csv
            List<String> texto = Files.readAllLines(archivo, StandardCharsets.UTF_8);

            // ERROR - El archivo existe pero está completamente vacío (no tiene ni
            // cabecera)
            if (texto.isEmpty()) {
                throw new ArchivoCorruptoException("Error al cargar planes.csv: El archivo está vacío");
            }

            String[] CABECERA = texto.get(0).split(";", -1);
            // ERROR - No tiene la cabecera esperada
            if (CABECERA.length != Config.NUM_COLUMNAS_PLANES) {
                throw new ArchivoCorruptoException("Error al cargar planes.csv: No tiene la cabecera esperada");
            }

            if (texto.size() > Config.MAX_FILAS_PLANES) {
                throw new ArchivoCorruptoException(
                        "Error al cargar planes.csv: El archivo contiene filas innecesarias");
            }

            // Comienza a ver el contenido del csv
            String[] columnas;
            // Recorre el resto del csv
            for (int i = 1; i < Config.MAX_FILAS_PLANES; i++) {
                columnas = texto.get(i).split(";", -1);
                // Comprueba que tenga el número de columnas esperado - Si no, es que está vacío
                // y escribe el contenido default
                if (columnas.length != Config.NUM_COLUMNAS_PLANES) {
                    List<String> lineas = new ArrayList<>();
                    lineas.add(Config.CABECERA_PLANES);
                    lineas.add(String.valueOf(Config.PRECIO_DIARIO_DEFAULT) + ";"
                            + String.valueOf(Config.PRECIO_SEMANAL_DEFAULT) + ";" +
                            String.valueOf(Config.PRECIO_MENSUAL_DEFAULT));
                    Files.write(archivo, lineas, StandardCharsets.UTF_8);
                } else {

                    // Para comprobar que sean números double - si no, van a la exception
                    for (String columna : columnas) {
                        if (Double.parseDouble(columna.trim()) < 0) {
                            throw new ArchivoCorruptoException(
                                    "Error al cargar planes.csv: Uno o más datos tienen valor negativo");
                        }
                    }
                }

                // Pone en los textField el plan que había
                tfPlanDiario.setText(columnas[0]);
                tfPlanSemanal.setText(columnas[1]);
                tfPlanMensual.setText(columnas[2]);
            }

            // EXCEPTIONS
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Error al cargar planes.csv: Uno o mas planes poseen valores no numéricos",
                    Config.MSG_TITULO_ERROR, JOptionPane.ERROR_MESSAGE);
            dispose();
        } catch (ArchivoCorruptoException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    Config.MSG_TITULO_ERROR, JOptionPane.ERROR_MESSAGE);
            dispose();
        } catch (IOException exc) {
            JOptionPane.showMessageDialog(this,
                    Config.MSG_ERROR_PERMISOS_DIRECTORIOS,
                    Config.MSG_TITULO_ERROR, JOptionPane.ERROR_MESSAGE);
            dispose();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        zonaTitulo = new javax.swing.JPanel();
        lbTitulo = new javax.swing.JLabel();
        zonaPlanes = new javax.swing.JPanel();
        lbDiario = new javax.swing.JLabel();
        tfPlanDiario = new javax.swing.JTextField();
        lbSemanal = new javax.swing.JLabel();
        tfPlanSemanal = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        tfPlanMensual = new javax.swing.JTextField();
        zonaBotones = new javax.swing.JPanel();
        btnCerrar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        zonaTitulo.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 10));

        lbTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lbTitulo.setText("PLANES");
        zonaTitulo.add(lbTitulo);

        getContentPane().add(zonaTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 26, 432, 70));

        zonaPlanes.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 50, 40, 50));
        zonaPlanes.setLayout(new java.awt.GridLayout(3, 2, 0, 10));

        lbDiario.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbDiario.setText("DIARIO:");
        zonaPlanes.add(lbDiario);

        tfPlanDiario.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tfPlanDiario.addActionListener(this::tfPlanDiarioActionPerformed);
        zonaPlanes.add(tfPlanDiario);

        lbSemanal.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lbSemanal.setText("SEMANAL:");
        zonaPlanes.add(lbSemanal);

        tfPlanSemanal.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        zonaPlanes.add(tfPlanSemanal);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("MENSUAL:");
        zonaPlanes.add(jLabel3);

        tfPlanMensual.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        zonaPlanes.add(tfPlanMensual);

        getContentPane().add(zonaPlanes, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 96, 432, 180));

        java.awt.FlowLayout flowLayout1 = new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT);
        flowLayout1.setAlignOnBaseline(true);
        zonaBotones.setLayout(flowLayout1);

        btnCerrar.setText("Cerrar");
        btnCerrar.addActionListener(this::btnCerrarActionPerformed);
        zonaBotones.add(btnCerrar);

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);
        zonaBotones.add(btnGuardar);

        getContentPane().add(zonaBotones, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 275, 432, 70));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tfPlanDiarioActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_tfPlanDiarioActionPerformed
        // TODO add your handling code here:
    }// GEN-LAST:event_tfPlanDiarioActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnCerrarActionPerformed
        int respuesta = JOptionPane.showConfirmDialog(this,
                Config.MSG_CERRAR_PLANES,
                Config.MSG_TITULO_CONFIRMAR, JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (respuesta == JOptionPane.YES_OPTION) {
            dispose();
        }
    }// GEN-LAST:event_btnCerrarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnGuardarActionPerformed
        try {
            if (Double.parseDouble(tfPlanDiario.getText()) < 0) {
                throw new NumberFormatException();
            }
            if (Double.parseDouble(tfPlanSemanal.getText()) < 0) {
                throw new NumberFormatException();
            }
            if (Double.parseDouble(tfPlanMensual.getText()) < 0) {
                throw new NumberFormatException();
            }

            Path archivo = Config.RUTA_PLANES;
            // Escribe la cabecera en el csv
            List<String> lineas = new ArrayList<>();
            lineas.add(Config.CABECERA_PLANES);
            lineas.add(tfPlanDiario.getText() + ";"
                    + tfPlanSemanal.getText() + ";" +
                    tfPlanMensual.getText());
            Files.write(archivo, lineas, StandardCharsets.UTF_8);

            // MENSAJE DE GUARDADO CORRECTAMENTE
            JOptionPane.showMessageDialog(this,
                    Config.MSG_PLANES_GUARDADOS,
                    Config.MSG_TITULO_EXITO, JOptionPane.INFORMATION_MESSAGE);
            dispose();

            // Exception
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Los valores deben ser numéricos y no negativos",
                    Config.MSG_TITULO_ERROR, JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    Config.MSG_ERROR_PERMISOS_DIRECTORIOS,
                    Config.MSG_TITULO_ERROR, JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_btnGuardarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        // <editor-fold defaultstate="collapsed" desc=" Look and feel setting code
        // (optional) ">
        /*
         * If Nimbus (introduced in Java SE 6) is not available, stay with the default
         * look and feel.
         * For details see
         * http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        // </editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                EditarPlanes dialog = new EditarPlanes(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel lbDiario;
    private javax.swing.JLabel lbSemanal;
    private javax.swing.JLabel lbTitulo;
    private javax.swing.JTextField tfPlanDiario;
    private javax.swing.JTextField tfPlanMensual;
    private javax.swing.JTextField tfPlanSemanal;
    private javax.swing.JPanel zonaBotones;
    private javax.swing.JPanel zonaPlanes;
    private javax.swing.JPanel zonaTitulo;
    // End of variables declaration//GEN-END:variables
}
