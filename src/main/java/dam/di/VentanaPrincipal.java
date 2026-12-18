/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package dam.di;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import dam.di.config.Config;
import dam.di.disenios.ColorDisenio;
import dam.di.disenios.Componentes;
import dam.di.entidades.Cliente;
import dam.di.entidades.Trabajador;
import dam.di.enums.Plan;
import dam.di.exceptions.ArchivoCorruptoException;
import dam.di.exceptions.ValorNoValidoException;
import dam.di.gestores.GestorClientes;
import dam.di.gestores.GestorSesion;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 *
 * @author DAM
 */
public class VentanaPrincipal extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger
            .getLogger(VentanaPrincipal.class.getName());

    private List<Cliente> clientes = new ArrayList<>();
    private GestorClientes gestor = new GestorClientes();
    private int filaPulsada = -1;
    private Trabajador trabajador;

    /**
     * Creates new form VentanaPrincipal
     */
    public VentanaPrincipal() {
        initComponents();

        // ===== Pregunta antes de cerrar en la x =====
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                GestorSesion.salirDelPrograma(VentanaPrincipal.this);
            }
        });

        this.setExtendedState(JFrame.MAXIMIZED_BOTH); // Para que se abra en pantalla completa por defecto
        clienteMenu.requestFocusInWindow(); // quito el foco del buscador y lo pongo en el menu

        // ======= DETECTA EL CLICK EN LA TABLA ======
        tablaClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                tablaClientesMouseClicked(evt);
            }

            // Para los botones eliminar de la tabla, detecta si se mantiene pulsado el
            // raton
            @Override
            public void mousePressed(MouseEvent evt) {
                // Si se pulsa sobre la columna Eliminar, recuerda en qué fila
                if (tablaClientes.columnAtPoint(evt.getPoint()) == Config.COL_BORRAR) {
                    filaPulsada = tablaClientes.rowAtPoint(evt.getPoint());
                    tablaClientes.repaint(); // vuelve a colorear el boton de la tabla para que se vea oscuro
                }
            }

            // Detecta si el raton dejo de pulsarse para los botones de eliminar
            @Override
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                // Al soltar el ratón, el botón vuelve a su color normal
                filaPulsada = -1;
                tablaClientes.repaint();
            }
        });

        // ========== Centrar contenidos tabla, incluyendo titulos ========= //

        ((DefaultTableCellRenderer) tablaClientes.getTableHeader().getDefaultRenderer())
                .setHorizontalAlignment(SwingConstants.CENTER);

        // Cambia el tamaño de la cabecera
        tablaClientes.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 18));

        // Le añade un boton eliminar en la ultima columna
        configurarBotonEliminar();

        setLocationRelativeTo(null);
        // Aplico el tema
        Componentes.aplicarTema(this);
        Componentes.ponerPlaceholder(tfbuscador, Config.PLACEHOLDER_BUSCADOR_CLIENTES);

        // Cambio el botón salir a color rojo
        btnSalir.setBackground(Color.decode(ColorDisenio.ROJO));
        try {
            // Carga los clientes
            clientes = gestor.cargarClientes();
            tfClientesTotales.setText(Config.MSG_CLIENTES_TOTALES + " " + clientes.size());
            completarTabla(clientes);

            // ====== activo la detección de las teclas y las aplico al buscador========= //
            tfbuscador.addKeyListener(new java.awt.event.KeyAdapter() {
                @Override
                public void keyReleased(KeyEvent evt) {
                    filtrarClientes();
                }
            });

            // ERROR - LA APLICACIÓN NO TIENE PERMISOS
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, Config.MSG_ERROR_PERMISOS_DIRECTORIOS,
                    Config.MSG_TITULO_ERROR, JOptionPane.ERROR_MESSAGE);
            System.err.println(e.getMessage());
            System.exit(0);
            // ERROR - EL ARCHIVO ESTÁ CORRUPTO
        } catch (ArchivoCorruptoException | ValorNoValidoException ex) {
            JOptionPane.showMessageDialog(this, Config.MSG_CLIENTES_CORRUPTO,
                    Config.MSG_TITULO_ERROR, JOptionPane.ERROR_MESSAGE);
            System.err.println(ex.getMessage());
            System.exit(0);
        }

    }

    // Segundo constructor para cargar al trabajador de la sesión
    public VentanaPrincipal(Trabajador trabajador) {
        this();
        this.trabajador = trabajador;
        // Oculto el menú si el trabajador no es jefe
        jefeMenu.setVisible(this.trabajador.isJefe());
    }

    /**
     * Método que permite filtrar los clientes escritos en el buscador. Solo se
     * visualizan los que coinciden
     */
    private void filtrarClientes() {
        String textoBuscador = tfbuscador.getText().trim().toLowerCase();

        // Si está vacío o tiene el texto por defecto, muestra todos
        if (textoBuscador.isEmpty() || textoBuscador.equals(Config.PLACEHOLDER_BUSCADOR_CLIENTES.toLowerCase())) {
            completarTabla(clientes);
            return;
        }

        // Mira a ver si coinciden nombre y apellidos
        List<Cliente> clientesFiltrados = new ArrayList<>();
        for (Cliente cliente : clientes) {
            if ((cliente.getNombre().toLowerCase() + " " + cliente.getApellidos().toLowerCase())
                    .contains(textoBuscador)) {
                clientesFiltrados.add(cliente);
            }
        }

        // Completa la tabla de nuevo pero ahora con las coincidencias
        completarTabla(clientesFiltrados);
    }

    /**
     * Método propio de la clase para cargar los clientes en la propia tabla
     * 
     * @param clientes lista de clientes
     */
    private void completarTabla(List<Cliente> clientes) {
        DefaultTableModel modelo = (DefaultTableModel) tablaClientes.getModel();
        modelo.setRowCount(0); // quita la fila vacía que crea NetBeans
        for (Cliente cliente : clientes) {
            modelo.addRow(new Object[] {
                    cliente.getNombre(),
                    cliente.getApellidos(),
                    cliente.getDni(),
                    cliente.getPlan().name(),
                    cliente.isPendiente() ? "POR PAGAR" : "PAGADO",
                    cliente.isActivo() ? "ACTIVO" : "INACTIVO",
                    false, // botón choiceBox para ver
                    "" // se hara uso del metodo configurarBotonEliminar
            });
        }
    }

    // ==== CREA EL BOTÓN ROJO ELIMINAR EN CADA FILA DE LA TABLA ===== //
    /**
     * Método para crear un boton en cada fila para eliminar
     */
    private void configurarBotonEliminar() {
        // En la columna de borrar, cada celda se pone un botón
        tablaClientes.getColumnModel().getColumn(Config.COL_BORRAR).setCellRenderer(
                (tabla, valor, seleccionadaFila, seleccionadaCelda, filaDeLaCelda, columnaDeLaCelda) -> {
                    JButton boton = new JButton("Eliminar"); // botón con el texto

                    // Si es la fila pulsada, usa un rojo más oscuro
                    Color rojo = Color.decode(ColorDisenio.ROJO);
                    Color rojoOscuro = Color.decode(ColorDisenio.ROJO_OSCURO);
                    boton.setBackground(filaDeLaCelda == filaPulsada ? rojoOscuro : rojo);

                    boton.setForeground(Color.decode(ColorDisenio.BLANCO)); // letras blancas
                    boton.setFont(new Font("Segoe UI", Font.BOLD, 14)); // Cambia la fuente del botón
                    return boton; // la celda muestra este botón
                });
    }

    // ============ CLIC EN LA TABLA ============ //
    private void tablaClientesMouseClicked(java.awt.event.MouseEvent evt) {
        // Fila y columna donde se ha hecho clic
        int fila = tablaClientes.rowAtPoint(evt.getPoint());
        int columna = tablaClientes.columnAtPoint(evt.getPoint());

        // Compruebo que no se haya hecho click en una zona vacía (obtiene el valor -1)
        if (fila < 0) {
            return;
        }

        // Guarda los datos de la tabla
        DefaultTableModel datosTabla = (DefaultTableModel) tablaClientes.getModel();

        // ===== CLIC EN LA CASILLA - PARA EDITAR =====
        if (columna == Config.COL_EDITAR) {
            boolean yaMarcada = (boolean) datosTabla.getValueAt(fila, Config.COL_EDITAR);
            // Pone true solo en la fila pulsada y false en las demás, para que solo haya 1.
            // Si ya estaba marcada, la desmarca
            for (int i = 0; i < datosTabla.getRowCount(); i++) {
                datosTabla.setValueAt(i == fila && !yaMarcada, i, Config.COL_EDITAR);
            }

            // ===== CLIC EN LA PAPELERA - PARA ELIMINAR =====
        } else if (columna == Config.COL_BORRAR) {
            String dniSeleccionado = (String) datosTabla.getValueAt(fila, Config.COL_DNI); // Columna del dni
            Cliente clienteAEliminar = null;

            // Compara dnis y escoge al que coincida con el dni
            for (Cliente cliente : clientes) {
                if (cliente.getDni().equals(dniSeleccionado)) {
                    clienteAEliminar = cliente;
                    break;
                }
            }

            // Hay un cliente seleccionado - pregunta para eliminarlo
            if (clienteAEliminar != null) {
                int respuesta = JOptionPane.showConfirmDialog(this,
                        "¿Deseas eliminar a " + clienteAEliminar.getNombre() + " " + clienteAEliminar.getApellidos()
                                + "?\nEste cambio es irreversible",
                        Config.MSG_TITULO_CONFIRMAR, JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

                // Acepta eliminarlo - se elimina
                if (respuesta == JOptionPane.YES_OPTION) {
                    try {
                        clientes.remove(clienteAEliminar);
                        gestor.guardarClientes(clientes);
                        tfClientesTotales.setText(Config.MSG_CLIENTES_TOTALES + " " + clientes.size());
                        filtrarClientes(); // Reconstruye la tabla manteniendo el texto buscado

                        // Borra todas las fotos que tenga
                        try (DirectoryStream<Path> stream = Files.newDirectoryStream(Config.RUTA_FOTOS_CLIENTES,
                                clienteAEliminar.getDni() + ".*")) {
                            for (Path archivo : stream) {
                                Files.deleteIfExists(archivo);
                            }
                        }
                    } catch (IOException e) {
                        JOptionPane.showMessageDialog(this, Config.MSG_ERROR_PERMISOS_DIRECTORIOS,
                                Config.MSG_TITULO_ERROR, JOptionPane.ERROR_MESSAGE);
                        System.err.println(e.getMessage());
                    }
                }
            }
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        zonaTabla = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaClientes = new javax.swing.JTable();
        tfClientesTotales = new javax.swing.JLabel();
        zonaNorte = new javax.swing.JPanel();
        tfbuscador = new javax.swing.JTextField();
        zonaBotones = new javax.swing.JPanel();
        btnSalir = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();
        barraMenu = new javax.swing.JMenuBar();
        programaMenu = new javax.swing.JMenu();
        cerrarSesionSubMenu = new javax.swing.JMenuItem();
        salirSubMenu = new javax.swing.JMenuItem();
        clienteMenu = new javax.swing.JMenu();
        nuevoSubMenu = new javax.swing.JMenuItem();
        detalleClienteSubMenu = new javax.swing.JMenuItem();
        ingresosMenu = new javax.swing.JMenu();
        planesSubMenu = new javax.swing.JMenuItem();
        estadisticasSubMenu = new javax.swing.JMenuItem();
        jefeMenu = new javax.swing.JMenu();
        gestionarTrabajadoresSubMenu = new javax.swing.JMenuItem();
        ayudaMenu = new javax.swing.JMenu();
        infoSubMenu = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("STEM - GYM - Ventana principal");

        zonaTabla.setLayout(new java.awt.BorderLayout());

        tablaClientes.setBackground(new java.awt.Color(102, 102, 102));
        tablaClientes.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        tablaClientes.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        tablaClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Nombre", "Apellidos", "DNI", "Plan", "Estado del pago", "Activo", "", ""
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Boolean.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaClientes.setRowHeight(30);
        jScrollPane1.setViewportView(tablaClientes);
        if (tablaClientes.getColumnModel().getColumnCount() > 0) {
            tablaClientes.getColumnModel().getColumn(6).setMaxWidth(50);
            tablaClientes.getColumnModel().getColumn(7).setMinWidth(100);
            tablaClientes.getColumnModel().getColumn(7).setMaxWidth(100);
        }

        zonaTabla.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        tfClientesTotales.setText("CLIENTES TOTALES: ");
        zonaTabla.add(tfClientesTotales, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(zonaTabla, java.awt.BorderLayout.CENTER);

        zonaNorte.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 50, 1));

        tfbuscador.setColumns(30);
        tfbuscador.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        tfbuscador.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        tfbuscador.setText("Buscar Cliente ...");
        tfbuscador.setMaximumSize(new java.awt.Dimension(70, 70));
        tfbuscador.setMinimumSize(new java.awt.Dimension(70, 70));
        tfbuscador.addActionListener(this::tfbuscadorActionPerformed);
        zonaNorte.add(tfbuscador);

        getContentPane().add(zonaNorte, java.awt.BorderLayout.PAGE_START);

        zonaBotones.setBorder(javax.swing.BorderFactory.createEmptyBorder(30, 1, 1, 1));
        zonaBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));

        btnSalir.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnSalir.setText("Salir");
        btnSalir.addActionListener(this::btnSalirActionPerformed);
        zonaBotones.add(btnSalir);

        btnCerrarSesion.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCerrarSesion.setText("Cerrar Sesión");
        btnCerrarSesion.addActionListener(this::btnCerrarSesionActionPerformed);
        zonaBotones.add(btnCerrarSesion);

        getContentPane().add(zonaBotones, java.awt.BorderLayout.PAGE_END);

        barraMenu.setPreferredSize(new java.awt.Dimension(163, 35));
        barraMenu.setRequestFocusEnabled(false);

        programaMenu.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 20, 1, 20));
        programaMenu.setMnemonic('A');
        programaMenu.setText("Programa");
        programaMenu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        cerrarSesionSubMenu.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_A, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        cerrarSesionSubMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icono-salir.png"))); // NOI18N
        cerrarSesionSubMenu.setText("Cerrar sesión");
        cerrarSesionSubMenu.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 1, 20, 1));
        cerrarSesionSubMenu.addActionListener(this::cerrarSesionSubMenuActionPerformed);
        programaMenu.add(cerrarSesionSubMenu);

        salirSubMenu.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_Q, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        salirSubMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icono-salir.png"))); // NOI18N
        salirSubMenu.setText("Salir");
        salirSubMenu.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 1, 20, 1));
        salirSubMenu.addActionListener(this::salirSubMenuActionPerformed);
        programaMenu.add(salirSubMenu);

        barraMenu.add(programaMenu);

        clienteMenu.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 20, 1, 20));
        clienteMenu.setText("Cliente");
        clienteMenu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        nuevoSubMenu.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_N, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        nuevoSubMenu.setText("Nuevo");
        nuevoSubMenu.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 1, 20, 1));
        nuevoSubMenu.setBorderPainted(false);
        nuevoSubMenu.addActionListener(this::nuevoSubMenuActionPerformed);
        clienteMenu.add(nuevoSubMenu);

        detalleClienteSubMenu.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_D, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        detalleClienteSubMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icono-acercade.png"))); // NOI18N
        detalleClienteSubMenu.setText("Ver en detalle");
        detalleClienteSubMenu.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 1, 20, 1));
        detalleClienteSubMenu.setBorderPainted(false);
        detalleClienteSubMenu.addActionListener(this::detalleClienteSubMenuActionPerformed);
        clienteMenu.add(detalleClienteSubMenu);

        barraMenu.add(clienteMenu);

        ingresosMenu.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 20, 1, 20));
        ingresosMenu.setText("Ingresos");
        ingresosMenu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        planesSubMenu.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_P, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        planesSubMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icono-temas.png"))); // NOI18N
        planesSubMenu.setText("Planes");
        planesSubMenu.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 1, 20, 1));
        planesSubMenu.addActionListener(this::planesSubMenuActionPerformed);
        ingresosMenu.add(planesSubMenu);

        estadisticasSubMenu.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_E, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        estadisticasSubMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icono-ajustes.png"))); // NOI18N
        estadisticasSubMenu.setText("Estadísticas");
        estadisticasSubMenu.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 1, 20, 1));
        estadisticasSubMenu.addActionListener(this::estadisticasSubMenuActionPerformed);
        ingresosMenu.add(estadisticasSubMenu);

        barraMenu.add(ingresosMenu);

        jefeMenu.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 20, 1, 20));
        jefeMenu.setText("Trabajadores");
        jefeMenu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        gestionarTrabajadoresSubMenu.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_G, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        gestionarTrabajadoresSubMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icono-ajustes.png"))); // NOI18N
        gestionarTrabajadoresSubMenu.setText("Gestionar");
        gestionarTrabajadoresSubMenu.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 1, 20, 1));
        gestionarTrabajadoresSubMenu.addActionListener(this::gestionarTrabajadoresSubMenuActionPerformed);
        jefeMenu.add(gestionarTrabajadoresSubMenu);

        barraMenu.add(jefeMenu);

        ayudaMenu.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 20, 1, 20));
        ayudaMenu.setText("Ayuda");
        ayudaMenu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        infoSubMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icono-acercade.png"))); // NOI18N
        infoSubMenu.setText("Acerca de ...");
        infoSubMenu.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 1, 20, 1));
        infoSubMenu.addActionListener(this::infoSubMenuActionPerformed);
        ayudaMenu.add(infoSubMenu);

        barraMenu.add(ayudaMenu);

        setJMenuBar(barraMenu);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // ============ GESTIÓN DE TRABAJADORES ============= //
    private void gestionarTrabajadoresSubMenuActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_gestionarTrabajadoresSubMenuActionPerformed
        new VentanaGestorTrabajadores(this, true).setVisible(true);
    }// GEN-LAST:event_gestionarTrabajadoresSubMenuActionPerformed

    private void infoSubMenuActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_infoSubMenuActionPerformed
        JOptionPane.showMessageDialog(this,
                "STEM-GYM\nVersión 0.2 (Hito 2)\n\n"
                        + "Hecho por Jorge Martín Llaneli\n2.º DAM · Desarrollo de Interfaces",
                "Acerca de STEM-GYM",
                JOptionPane.INFORMATION_MESSAGE);
    }// GEN-LAST:event_infoSubMenuActionPerformed

    private void cerrarSesionSubMenuActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_cerrarSesionSubMenuActionPerformed
        GestorSesion.cerrarSesion(this);
    }// GEN-LAST:event_cerrarSesionSubMenuActionPerformed

    private void salirSubMenuActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_salirSubMenuActionPerformed
        GestorSesion.salirDelPrograma(this);
    }// GEN-LAST:event_salirSubMenuActionPerformed

    // SUB MENU DEL DETALLE DEL CLIENTE
    private void detalleClienteSubMenuActionPerformed(ActionEvent evt) {// GEN-FIRST:event_detalleClienteSubMenuActionPerformed
        DefaultTableModel datosTabla = (DefaultTableModel) tablaClientes.getModel();
        // Busca la fila con la casilla marcada y guarda su dni
        String dniSeleccionado = null;
        for (int i = 0; i < datosTabla.getRowCount(); i++) {
            if ((boolean) datosTabla.getValueAt(i, Config.COL_EDITAR)) {
                dniSeleccionado = (String) datosTabla.getValueAt(i, Config.COL_DNI);
                break;
            }
        }

        // No hay ninguna casilla marcada
        if (dniSeleccionado == null) {
            JOptionPane.showMessageDialog(this,
                    Config.MSG_CLIENTE_NO_SELECCIONADO,
                    Config.MSG_TITULO_ERROR, JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Comprueba que el cliente este seleccionado
        try {
            Cliente seleccionado = gestor.buscarCliente(dniSeleccionado);
            if (seleccionado == null) {
                JOptionPane.showMessageDialog(this, Config.MSG_CLIENTE_NO_ENCONTRADO,
                        Config.MSG_TITULO_ERROR, JOptionPane.ERROR_MESSAGE);
                return;
            }
            new DetalleCliente(this, true, seleccionado).setVisible(true);
            // Recarga la tabla por si se ha editado el cliente
            clientes = gestor.cargarClientes();
            filtrarClientes();
        } catch (IOException | ArchivoCorruptoException | ValorNoValidoException e) {
            JOptionPane.showMessageDialog(this, Config.MSG_ERROR_ENCONTRAR_CLIENTE,
                    Config.MSG_TITULO_ERROR, JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_detalleClienteSubMenuActionPerformed

    private void nuevoSubMenuActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_nuevoSubMenuActionPerformed
        new FormularioCliente(this, true).setVisible(true);
        // Carga los clientes de nuevo
        try {
            clientes = gestor.cargarClientes();
            tfClientesTotales.setText(Config.MSG_CLIENTES_TOTALES + " " + clientes.size());
            filtrarClientes();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Hubo un error al intentar recargar los clientes. Abra y cierre el programa",
                    Config.MSG_TITULO_ERROR,
                    JOptionPane.ERROR_MESSAGE);
        }

    }// GEN-LAST:event_nuevoSubMenuActionPerformed

    // SUB MENU DE PLANES
    private void planesSubMenuActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_planesSubMenuActionPerformed
        new EditarPlanes(this, true).setVisible(true);
    }// GEN-LAST:event_planesSubMenuActionPerformed

    private void estadisticasSubMenuActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jMenuItem1ActionPerformed
        JOptionPane.showMessageDialog(
                this,
                "Esta funcionalidad aún se encuentra en desarrollo y no está disponible por el momento.",
                "PRÓXIMAMENTE",
                JOptionPane.INFORMATION_MESSAGE);
    }// GEN-LAST:event_jMenuItem1ActionPerformed

    private void tfbuscadorActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_tfbuscadorActionPerformed
        // TODO add your handling code here:
    }// GEN-LAST:event_tfbuscadorActionPerformed

    // =============== SALIR ================= //
    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnSalirActionPerformed
        GestorSesion.salirDelPrograma(this);
    }// GEN-LAST:event_btnSalirActionPerformed

    // ============= CERRAR SESIÓN =============== //
    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnCerrarSesionActionPerformed
        GestorSesion.cerrarSesion(this);
    }// GEN-LAST:event_btnCerrarSesionActionPerformed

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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu ayudaMenu;
    private javax.swing.JMenuBar barraMenu;
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnSalir;
    private javax.swing.JMenuItem cerrarSesionSubMenu;
    private javax.swing.JMenu clienteMenu;
    private javax.swing.JMenuItem detalleClienteSubMenu;
    private javax.swing.JMenuItem estadisticasSubMenu;
    private javax.swing.JMenuItem gestionarTrabajadoresSubMenu;
    private javax.swing.JMenuItem infoSubMenu;
    private javax.swing.JMenu ingresosMenu;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JMenu jefeMenu;
    private javax.swing.JMenuItem nuevoSubMenu;
    private javax.swing.JMenuItem planesSubMenu;
    private javax.swing.JMenu programaMenu;
    private javax.swing.JMenuItem salirSubMenu;
    private javax.swing.JTable tablaClientes;
    private javax.swing.JLabel tfClientesTotales;
    private javax.swing.JTextField tfbuscador;
    private javax.swing.JPanel zonaBotones;
    private javax.swing.JPanel zonaNorte;
    private javax.swing.JPanel zonaTabla;
    // End of variables declaration//GEN-END:variables
}
