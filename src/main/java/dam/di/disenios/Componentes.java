package dam.di.disenios;

import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTable;

/**
 * Componentes
 * Clase para crear los diseños de algunos componentes y acciones
 */
public class Componentes {

    /**
     * Metodo para crear un texto por defecto en un textField y se borra cuando se
     * escribe sobre él
     * 
     * @param campo      campo TextField al que aplicar el diseño
     * @param textoAyuda texto de ayuda que aparecerá
     */
    public static void ponerPlaceholder(JTextField campo, String textoAyuda) {
        campo.setText(textoAyuda);
        campo.setForeground(Color.decode(ColorDisenio.GRIS_TEXTO_PLACEHOLDER));

        // Evento al entrar o salir del campo
        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                // Si tiene el texto de ayuda, lo borra y cambia el color al blanco
                if (campo.getText().equals(textoAyuda)) {
                    campo.setText("");
                    campo.setForeground(Color.decode(ColorDisenio.BLANCO));
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                // Si el usuario sale y lo dejó vacío, vuelve a poner la ayuda
                if (campo.getText().isEmpty()) {
                    campo.setForeground(Color.decode(ColorDisenio.GRIS_TEXTO_PLACEHOLDER));
                    campo.setText(textoAyuda);
                }
            }
        });
    }

    /**
     * Metodo para crear un texto por defecto en un PasswordField y se borra cuando
     * se escribe sobre él
     * 
     * @param campo
     * @param textoAyuda
     */
    public static void ponerPlaceholder(JPasswordField campo, String textoAyuda) {
        campo.setText(textoAyuda);
        campo.setForeground(Color.decode(ColorDisenio.GRIS_TEXTO_PLACEHOLDER));

        // Evento al entrar o salir del campo
        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                // Si tiene el texto de ayuda, lo borra y cambia el color a BLANCO
                if (new String(campo.getPassword()).equals(textoAyuda)) {
                    campo.setText("");
                    campo.setForeground(Color.decode(ColorDisenio.BLANCO));
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                // Si el usuario sale y lo dejó vacío, vuelve a poner la ayuda
                if (new String(campo.getPassword()).isEmpty()) {
                    campo.setForeground(Color.decode(ColorDisenio.GRIS_TEXTO_PLACEHOLDER));
                    campo.setText(textoAyuda);
                }
            }
        });
    }

    /**
     * Método que aplica un borde que simula un neon, se aplicará en los focus de
     * los passwordfield y textfield
     * 
     * @param original borde original del componente
     * @param campo    componente al que aplicar el borde
     * @return devuelve el borde neon
     */
    private static Border crearBordeNeon(Border original, Component campo) {
        Color neon = Color.decode(ColorDisenio.AZUL_NEON);
        Insets insets = original.getBorderInsets(campo);
        // Guardo 2 o 0 en la variable medidasBorde, según si el tema es Nimbus o no
        int medidasBorde = "Nimbus".equals(UIManager.getLookAndFeel().getName()) ? 2 : 0;
        // Mismos insets totales que el borde original para que el campo no cambia de
        // tamaño
        return BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(medidasBorde, medidasBorde, medidasBorde, medidasBorde),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(neon, 1),
                        BorderFactory.createEmptyBorder(insets.top - medidasBorde - 1, insets.left - medidasBorde - 1,
                                insets.bottom - medidasBorde - 1, insets.right - medidasBorde - 1)));
    }

    /**
     * Aplica a todos los componentes los colores del programa
     *
     * @param contenedor El contenedor raíz donde se aplicara el estilo
     */
    public static void aplicarTema(Container contenedor) {
        // Recorre todos los elementos directos dentro del contenedor actual
        for (Component componente : contenedor.getComponents()) {

            // Aplica el color de fondo base a los paneles
            if (componente instanceof JPanel) {
                componente.setBackground(Color.decode(ColorDisenio.GRIS_BASE));

                // Aplica el color de texto a los labels
            } else if (componente instanceof JLabel) {
                componente.setForeground(Color.decode(ColorDisenio.GRIS_LABELS));

                // Aplica fondo y letra a los botones
            } else if (componente instanceof JButton) {
                componente.setBackground(Color.decode(ColorDisenio.NEGRO));
                componente.setForeground(Color.decode(ColorDisenio.BLANCO));

                // Aplica el tema al textfield y passwordfield
            } else if (componente instanceof JTextField) {
                final JTextField CAMPO = (JTextField) componente;
                CAMPO.setBackground(Color.decode(ColorDisenio.GRIS_TEXTFIELD));
                CAMPO.setForeground(Color.decode(ColorDisenio.BLANCO));
                CAMPO.setCaretColor(Color.decode(ColorDisenio.BLANCO));

                // Evita duplicar el listener si se vuelve a llamar a aplicarTema
                if (CAMPO.getClientProperty("temaFocus") == null) {
                    CAMPO.putClientProperty("temaFocus", Boolean.TRUE);

                    final Border BORDE_ORIGINAL = CAMPO.getBorder();
                    final Border BORDE_NEON = crearBordeNeon(BORDE_ORIGINAL, CAMPO);

                    CAMPO.addFocusListener(new java.awt.event.FocusAdapter() {
                        @Override
                        public void focusGained(java.awt.event.FocusEvent e) {
                            CAMPO.setBorder(BORDE_NEON);
                        }

                        @Override
                        public void focusLost(java.awt.event.FocusEvent e) {
                            CAMPO.setBorder(BORDE_ORIGINAL);
                        }
                    });
                }
                // Aplica el tema a los checkbox y radio buttons
            } else if (componente instanceof JCheckBox || componente instanceof JRadioButton) {
                AbstractButton check = (AbstractButton) componente;
                check.setOpaque(false);
                check.setForeground(Color.decode(ColorDisenio.BLANCO));
                check.setFocusPainted(false);

                // Aplica el tema a los radio buttons
            } else if (componente instanceof JRadioButton) {
                JRadioButton radio = (JRadioButton) componente;
                radio.setOpaque(false);
                radio.setContentAreaFilled(false);
                radio.setForeground(Color.decode(ColorDisenio.BLANCO));
                radio.setFocusPainted(false);

                // Aplica el tema al comboBox
            } else if (componente instanceof JComboBox) {
                JComboBox<?> combo = (JComboBox<?>) componente;
                combo.setBackground(Color.decode(ColorDisenio.GRIS_TEXTFIELD));
                combo.setForeground(Color.decode(ColorDisenio.BLANCO));

                // Para la lista desplegable (fondo, texto y selección)
                combo.setRenderer(new DefaultListCellRenderer() {
                    @Override
                    public Component getListCellRendererComponent(JList<?> lista, Object valor,
                            int indice, boolean isSeleccionado, boolean tieneFocus) {
                        super.getListCellRendererComponent(lista, valor, indice, isSeleccionado, tieneFocus);

                        if (isSeleccionado) {
                            setBackground(Color.decode(ColorDisenio.AZUL_SELECCION));
                            setForeground(Color.decode(ColorDisenio.BLANCO));
                        } else {
                            setBackground(Color.decode(ColorDisenio.GRIS_COMO_BOX));
                            setForeground(Color.decode(ColorDisenio.NEGRO));
                        }

                        return this;
                    }
                });

                // Aplica el tema oscuro a la barra de menú
            } else if (componente instanceof javax.swing.JMenuBar) {
                javax.swing.JMenuBar barra = (javax.swing.JMenuBar) componente;
                barra.setBackground(Color.decode(ColorDisenio.GRIS_TEXTFIELD));
                barra.setBorder(
                        javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode(ColorDisenio.NEGRO)));

                // Pone el texto blanco a cada opción del menú
                for (int i = 0; i < barra.getMenuCount(); i++) {
                    javax.swing.JMenu menu = barra.getMenu(i);
                    if (menu != null) {
                        menu.setForeground(Color.decode(ColorDisenio.BLANCO));
                    }
                }

                // Aplica el tema a la tabla y su cabecera
            } else if (componente instanceof JTable) {
                JTable tabla = (JTable) componente;
                tabla.setForeground(Color.decode(ColorDisenio.BLANCO));
                tabla.setGridColor(Color.decode(ColorDisenio.BLANCO));
                tabla.setSelectionBackground(Color.decode(ColorDisenio.AZUL_SELECCION));
                tabla.setSelectionForeground(Color.decode(ColorDisenio.BLANCO));

                // Alterna el color entre filas pares e impares
                DefaultTableCellRenderer renderCebra = new DefaultTableCellRenderer() {
                    @Override
                    public Component getTableCellRendererComponent(JTable tabla, Object valor,
                            boolean isSeleccionado, boolean tieneFocus, int fila, int columna) {
                        Component celda = super.getTableCellRendererComponent(
                                tabla, valor, isSeleccionado, tieneFocus, fila, columna);

                        // No esta seleccionado le aplica el tema normal
                        if (!isSeleccionado) {
                            // FIla par
                            if (fila % 2 == 0) {
                                celda.setBackground(Color.decode(ColorDisenio.GRIS_FILAS_PAR));
                                // fila impar
                            } else {
                                celda.setBackground(Color.decode(ColorDisenio.GRIS_FILAS_INPAR));
                            }
                            celda.setForeground(Color.decode(ColorDisenio.BLANCO));
                        }
                        setHorizontalAlignment(SwingConstants.CENTER);
                        return celda;
                    }
                };
                tabla.setDefaultRenderer(String.class, renderCebra);

                // Diseño a cabecera
                if (tabla.getTableHeader() != null) {
                    tabla.getTableHeader().setBackground(Color.decode(ColorDisenio.GRIS));
                    tabla.getTableHeader().setForeground(Color.decode(ColorDisenio.BLANCO));
                }
            }

            // Aplica el tema al borde con título (TitledBorder).
            if (componente instanceof JComponent) {
                Border borde = ((JComponent) componente).getBorder();

                // Si el borde es compuesto, se revisan sus dos partes (exterior e interior)
                Border[] tipoDeBorder = { borde, null, null };
                if (borde instanceof CompoundBorder) {
                    tipoDeBorder[1] = ((CompoundBorder) borde).getOutsideBorder();
                    tipoDeBorder[2] = ((CompoundBorder) borde).getInsideBorder();
                }

                for (Border tipo : tipoDeBorder) {
                    if (tipo instanceof TitledBorder) {
                        TitledBorder titulo = (TitledBorder) tipo;
                        titulo.setTitleColor(Color.decode(ColorDisenio.BLANCO)); // color del texto del título
                        titulo.setBorder(BorderFactory.createLineBorder(Color.decode(ColorDisenio.GRIS))); // línea del
                                                                                                           // marco
                    }
                }
                componente.repaint();
            }

            // Si el componente actual tiene otros elementos dentro, se llama de nuevo al
            // método para decorar también sus componentes hijos
            if (componente instanceof Container) {
                aplicarTema((Container) componente);
            }
        }
    }

}
