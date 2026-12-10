
package com.inventra.vista;

import javax.swing.*;
import java.awt.*;
import com.inventra.dao.ProductoDAO;
import com.inventra.modelo.Producto;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.math.BigDecimal;
import com.inventra.dao.UsuarioDAO;
import com.inventra.modelo.Usuario;

public class MenuPrincipal extends JFrame {
	private JPanel contenido;
    private static final long serialVersionUID = 1L;

    public MenuPrincipal(String nombre) {

        setTitle("INVENTRA - Menu Principal");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Colores del sistema
        Color azulOscuro = new Color(15, 30, 55);
        Color azul = new Color(0, 120, 180);

        // Encabezado
        JPanel encabezado = new JPanel();
        encabezado.setBackground(azulOscuro);

        JLabel titulo = new JLabel("INVENTRA");
        titulo.setFont(new Font("Arial", Font.BOLD, 32));
        titulo.setForeground(Color.WHITE);

        encabezado.add(titulo);
        add(encabezado, BorderLayout.NORTH);

        // Menu lateral
        JPanel menu = new JPanel(new GridLayout(0, 1, 0, 12));
        menu.setBackground(azulOscuro);
        menu.setPreferredSize(new Dimension(230, 0));
        menu.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        String[] opciones = {
            "Inicio",
            "Agregar producto",
            "Listar productos",
            "Buscar producto",
            "Editar producto",
            "Eliminar producto",
            "Gestion de usuarios",
            "Cerrar sesion"
        };

        for (String opcion : opciones) {

            JButton boton = new JButton(opcion);
            boton.setBackground(azul);
            boton.setForeground(Color.WHITE);
            boton.setFont(new Font("Arial", Font.BOLD, 14));
            boton.setFocusPainted(false);
            menu.add(boton);
            
            if (opcion.equals("Inicio")) {
                boton.addActionListener(e -> {
                    contenidoInicio();
                });
            }
            
            if (opcion.equals("Listar productos")) {
                boton.addActionListener(e -> listarProductos());
            }
            
            if (opcion.equals("Agregar producto")) {
                boton.addActionListener(e -> agregarProducto());
            }

            if (opcion.equals("Buscar producto")) {
                boton.addActionListener(e -> buscarProducto());
            }
            
            if (opcion.equals("Editar producto")) {
                boton.addActionListener(e -> editarProducto());
            }
            
            if (opcion.equals("Eliminar producto")) {
                boton.addActionListener(e -> eliminarProducto());
            }
            
            if (opcion.equals("Gestion de usuarios")) {
                boton.addActionListener(e -> gestionarUsuarios());
            }
            
            if (opcion.equals("Cerrar sesion")) {
                boton.addActionListener(e -> {
                    new Login().setVisible(true);
                    dispose();
                });
            }
        }

        add(menu, BorderLayout.WEST);

        // Panel principal
        contenido = new JPanel(new BorderLayout(20, 20));
        contenido.setBackground(new Color(240, 244, 248));

        JLabel bienvenida = new JLabel(
            "Bienvenido, " + nombre
        );

        bienvenida.setFont(new Font("Arial", Font.BOLD, 30));
        bienvenida.setForeground(azulOscuro);

        bienvenida.setHorizontalAlignment(JLabel.CENTER);
        bienvenida.setBorder(javax.swing.BorderFactory.createEmptyBorder(30, 0, 10, 0));
        contenido.add(bienvenida, BorderLayout.NORTH);
        add(contenido, BorderLayout.CENTER);
    }
    
 // Muestra los productos registrados en MySQL
    private void listarProductos() {

        try {
            ProductoDAO dao = new ProductoDAO();

            String[] columnas = {
                "ID", "Nombre", "Marca",
                "Categoria", "Precio", "Cantidad"
            };

            DefaultTableModel modelo =
                new DefaultTableModel(columnas, 0) {
                    @Override
                    public boolean isCellEditable(int fila, int columna) {
                        return false;
                    }
                };

            for (Producto p : dao.listar()) {

                modelo.addRow(new Object[] {
                    p.getIdProducto(),
                    p.getNombre(),
                    p.getMarca(),
                    p.getCategoria(),
                    p.getPrecio(),
                    p.getCantidadDisponible()
                });
            }

            JTable tabla = new JTable(modelo);
            tabla.setRowHeight(30);
            tabla.setAutoCreateRowSorter(true);
            
            tabla.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    int fila = tabla.getSelectedRow();

                    if (fila != -1) {
                        int id = (int) tabla.getValueAt(fila, 0);
                        gestionarProducto(id);
                    }
                }
            });

            JScrollPane scroll = new JScrollPane(tabla);
            scroll.setPreferredSize(new Dimension(800, 400));

            JOptionPane.showMessageDialog(
                this,
                scroll,
                "Inventario de productos",
                JOptionPane.PLAIN_MESSAGE
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error al listar productos: " + e.getMessage()
            );
        }
    }
 // Registra un nuevo producto en MySQL
    private void agregarProducto() {
    	JTextField nombre = new JTextField();
    	JTextField marca = new JTextField();
    	JTextField categoria = new JTextField();
    	JTextField precio = new JTextField();
    	JTextField cantidad = new JTextField();

    	JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

    	panel.add(new JLabel("Nombre:"));
    	panel.add(nombre);

    	panel.add(new JLabel("Marca:"));
    	panel.add(marca);

    	panel.add(new JLabel("Categoria:"));
    	panel.add(categoria);

    	panel.add(new JLabel("Precio:"));
    	panel.add(precio);

    	panel.add(new JLabel("Cantidad:"));
    	panel.add(cantidad);

    	int opcion = JOptionPane.showConfirmDialog(
    	    this, panel, "Agregar producto",
    	    JOptionPane.OK_CANCEL_OPTION
    	);

    	if (opcion == JOptionPane.OK_OPTION) {

    	    try {

    	        if (nombre.getText().isBlank() ||
    	            marca.getText().isBlank() ||
    	            categoria.getText().isBlank()) {

    	            JOptionPane.showMessageDialog(
    	                this, "Completa todos los campos.");
    	            return;
    	        }

    	        BigDecimal valor = new BigDecimal(
    	            precio.getText().trim());

    	        int stock = Integer.parseInt(
    	            cantidad.getText().trim());

    	        if (valor.signum() < 0 || stock < 0) {
    	            JOptionPane.showMessageDialog(
    	                this, "No se permiten valores negativos.");
    	            return;
    	        }

    	        Producto producto = new Producto(
    	            0,
    	            nombre.getText().trim(),
    	            marca.getText().trim(),
    	            categoria.getText().trim(),
    	            valor,
    	            stock
    	        );

    	        ProductoDAO dao = new ProductoDAO();

    	        if (dao.crear(producto)) {
    	            JOptionPane.showMessageDialog(
    	                this, "Producto agregado correctamente.");
    	            listarProductos();
    	        } else {
    	            JOptionPane.showMessageDialog(
    	                this, "No se pudo agregar el producto.");
    	        }

    	    } catch (NumberFormatException e) {
    	        JOptionPane.showMessageDialog(
    	            this, "Introduce un precio y cantidad validos.");

    	    } catch (SQLException e) {
    	        JOptionPane.showMessageDialog(
    	            this, "Error: " + e.getMessage());
    	    }
    	}  
    }
    
 // Busca un producto por su ID
    private void buscarProducto() {

        String entrada = JOptionPane.showInputDialog(
            this, "Ingrese el ID del producto:"
        );

        if (entrada == null) {
            return;
        }

        try {
            int id = Integer.parseInt(entrada.trim());

            ProductoDAO dao = new ProductoDAO();
            Producto p = dao.buscarPorId(id);

            if (p != null) {
                JOptionPane.showMessageDialog(this,
                    "ID: " + p.getIdProducto()
                    + "\nNombre: " + p.getNombre()
                    + "\nMarca: " + p.getMarca()
                    + "\nCategoria: " + p.getCategoria()
                    + "\nPrecio: " + p.getPrecio()
                    + "\nCantidad: " + p.getCantidadDisponible(),
                    "Producto encontrado",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(this,
                    "Producto no encontrado.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Debe ingresar un ID numerico.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Error al buscar producto: " + e.getMessage());
        }
    }
    

 // Modifica los datos de un producto existente
 // Permite gestionar el producto seleccionado del listado.
    private void gestionarProducto(int id) {

        String[] opciones = {"Editar", "Eliminar", "Volver"};

        int opcion = JOptionPane.showOptionDialog(
            this,
            "Seleccione la accion que desea realizar:",
            "Gestion de productos",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.PLAIN_MESSAGE,
            null,
            opciones,
            opciones[0]
        );

        if (opcion == 0) {
            editarProducto(id);
        } else if (opcion == 1) {
            eliminarProducto(id);
        }
    }
    
    private void editarProducto() {

        String entrada = JOptionPane.showInputDialog(
            this, "Ingrese el ID del producto a editar:"
        );

        if (entrada == null) {
            return;
        }

        try {
            editarProducto(Integer.parseInt(entrada.trim()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Ingrese un ID valido.");
        }
    }

    // Edita directamente el producto seleccionado
    private void editarProducto(int id) {

        try {
         ProductoDAO dao = new ProductoDAO();
         Producto p = dao.buscarPorId(id);

         if (p == null) {
             JOptionPane.showMessageDialog(
                 this, "Producto no encontrado.");
             return;
         }

         JTextField nombre = new JTextField(p.getNombre());
         JTextField marca = new JTextField(p.getMarca());
         JTextField categoria = new JTextField(p.getCategoria());
         JTextField precio = new JTextField(p.getPrecio().toString());
         JTextField cantidad = new JTextField(
             String.valueOf(p.getCantidadDisponible()));

         JPanel panel = new JPanel(
             new GridLayout(5, 2, 10, 10));

         panel.add(new JLabel("Nombre:"));
         panel.add(nombre);

         panel.add(new JLabel("Marca:"));
         panel.add(marca);

         panel.add(new JLabel("Categoria:"));
         panel.add(categoria);

         panel.add(new JLabel("Precio:"));
         panel.add(precio);

         panel.add(new JLabel("Cantidad:"));
         panel.add(cantidad);

         String[] botones = {"Guardar", "Eliminar", "Volver"};

         int opcion = JOptionPane.showOptionDialog(
             this,
             panel,
             "Gestion de producto",
             JOptionPane.DEFAULT_OPTION,
             JOptionPane.PLAIN_MESSAGE,
             null,
             botones,
             botones[0]
         );

      // Elimina el producto seleccionado
         if (opcion == 1) {

             int confirmar = JOptionPane.showConfirmDialog(
                 this,
                 "¿Desea eliminar este producto?",
                 "Confirmar eliminacion",
                 JOptionPane.YES_NO_OPTION
             );

             if (confirmar == JOptionPane.YES_OPTION) {

                 if (dao.eliminar(id)) {
                     JOptionPane.showMessageDialog(
                         this, "Producto eliminado correctamente.");
                     listarProductos();
                 } else {
                     JOptionPane.showMessageDialog(
                         this, "No se pudo eliminar el producto.");
                 }
             }

             return;
         }    if (opcion == JOptionPane.OK_OPTION) {

             if (nombre.getText().isBlank() ||
                 marca.getText().isBlank() ||
                 categoria.getText().isBlank()) {

                 JOptionPane.showMessageDialog(
                     this, "Completa todos los campos.");
                 return;
             }

             BigDecimal valor = new BigDecimal(
                 precio.getText().trim());

             int stock = Integer.parseInt(
                 cantidad.getText().trim());

             if (valor.signum() < 0 || stock < 0) {
                 JOptionPane.showMessageDialog(
                     this, "No se permiten valores negativos.");
                 return;
             }

             p.setNombre(nombre.getText().trim());
             p.setMarca(marca.getText().trim());
             p.setCategoria(categoria.getText().trim());
             p.setPrecio(valor);
             p.setCantidadDisponible(stock);

             if (dao.actualizar(p)) {
                 JOptionPane.showMessageDialog(
                     this, "Producto actualizado correctamente.");
                 listarProductos();
             } else {
                 JOptionPane.showMessageDialog(
                     this, "No se pudo actualizar el producto.");
             }
         }

     } catch (NumberFormatException e) {
         JOptionPane.showMessageDialog(
             this, "Ingrese valores numericos validos.");

     } catch (SQLException e) {
         JOptionPane.showMessageDialog(
             this, "Error al editar: " + e.getMessage());
     }
 }


//Elimina un producto del inventario
    private void eliminarProducto() {

        String entrada = JOptionPane.showInputDialog(
            this, "Ingrese el ID del producto a eliminar:"
        );

        if (entrada == null) {
            return;
        }

        try {
            eliminarProducto(Integer.parseInt(entrada.trim()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Ingrese un ID valido.");
        }
    }

    // Elimina directamente el producto seleccionado.
    private void eliminarProducto(int id) {

        try {
      ProductoDAO dao = new ProductoDAO();
      Producto p = dao.buscarPorId(id);

      if (p == null) {
          JOptionPane.showMessageDialog(
              this, "Producto no encontrado.");
          return;
      }

      // Confirma antes de eliminar
      int confirmacion = JOptionPane.showConfirmDialog(
          this,
          "¿Desea eliminar el producto " 
              + p.getNombre() + "?",
          "Confirmar eliminacion",
          JOptionPane.YES_NO_OPTION,
          JOptionPane.WARNING_MESSAGE
      );

      if (confirmacion == JOptionPane.YES_OPTION) {

          if (dao.eliminar(id)) {

              JOptionPane.showMessageDialog(
                  this, "Producto eliminado correctamente.");
              listarProductos();
          } else {

              JOptionPane.showMessageDialog(
                  this, "No se pudo eliminar el producto.");
          }
      }

  } catch (NumberFormatException e) {

      JOptionPane.showMessageDialog(
          this, "Debe ingresar un ID numerico.");

  } catch (SQLException e) {

      JOptionPane.showMessageDialog(
          this, "Error al eliminar: " + e.getMessage());
  }
}
//Muestra un mensaje de inicio
 // Muestra las estadisticas generales del inventario
    private void contenidoInicio() {
        try {
            ProductoDAO productoDAO = new ProductoDAO();
            UsuarioDAO usuarioDAO = new UsuarioDAO();

            java.util.List<Producto> productos = productoDAO.listar();

            int totalProductos = productos.size();
            long totalUnidades = 0;
            int bajoStock = 0;
            int totalUsuarios = usuarioDAO.listar().size();

            for (Producto p : productos) {
                totalUnidades += p.getCantidadDisponible();

                if (p.getCantidadDisponible() <= 5) {
                    bajoStock++;
                }
            }

            JPanel panel = new JPanel(
                new GridLayout(2, 2, 15, 15));

            String[] titulos = {
                "Total de productos",
                "Unidades disponibles",
                "Usuarios registrados",
                "Productos con bajo stock"
            };

            long[] valores = {
                totalProductos,
                totalUnidades,
                totalUsuarios,
                bajoStock
            };

            for (int i = 0; i < titulos.length; i++) {

                JPanel tarjeta = new JPanel(
                    new java.awt.BorderLayout(10, 10));

                tarjeta.setBackground(
                    new java.awt.Color(20, 43, 73));

                tarjeta.setBorder(
                    javax.swing.BorderFactory.createEmptyBorder(
                        20, 20, 20, 20));

                JLabel titulo = new JLabel(
                    titulos[i], JLabel.CENTER);

                titulo.setForeground(java.awt.Color.WHITE);

                JLabel numero = new JLabel(
                    String.valueOf(valores[i]), JLabel.CENTER);

                numero.setForeground(java.awt.Color.WHITE);

                numero.setFont(new java.awt.Font(
                    "Arial", java.awt.Font.BOLD, 36));

                tarjeta.add(titulo, java.awt.BorderLayout.NORTH);
                tarjeta.add(numero, java.awt.BorderLayout.CENTER);

                panel.add(tarjeta);
            }

            contenido.removeAll();
            contenido.setLayout(new BorderLayout());
            contenido.add(panel, BorderLayout.CENTER);
            contenido.revalidate();
            contenido.repaint();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this, "Error al cargar estadisticas: "
                + e.getMessage());
        }
    }

//Muestra los usuarios registrados en el sistema.
private void gestionarUsuarios() {
 try {
     UsuarioDAO dao = new UsuarioDAO();

     DefaultTableModel modelo = new DefaultTableModel(
         new String[]{
             "ID", "Usuario", "Nombre",
             "Apellido", "Telefono", "Correo"
         }, 0
     ) {
         @Override
         public boolean isCellEditable(int fila, int columna) {
             return false;
         }
     };

     for (Usuario u : dao.listar()) {
         modelo.addRow(new Object[]{
             u.getIdUser(),
             u.getUserName(),
             u.getNombre(),
             u.getApellido(),
             u.getTelefono(),
             u.getEmail()
         });
     }

     JTable tabla = new JTable(modelo);
     tabla.setRowHeight(30);
     tabla.setAutoCreateRowSorter(true);

     tabla.addMouseListener(new java.awt.event.MouseAdapter() {
    	    @Override
    	    public void mouseClicked(java.awt.event.MouseEvent e) {
    	        int fila = tabla.getSelectedRow();

    	        if (fila != -1) {
    	            int id = (int) tabla.getValueAt(fila, 0);
    	            editarUsuario(id);
    	            
    	            try {
    	                modelo.setRowCount(0);

    	                for (Usuario u : dao.listar()) {
    	                    modelo.addRow(new Object[]{
    	                        u.getIdUser(),
    	                        u.getUserName(),
    	                        u.getNombre(),
    	                        u.getApellido(),
    	                        u.getTelefono(),
    	                        u.getEmail()
    	                    });
    	                }

    	            } catch (SQLException ex) {
    	                JOptionPane.showMessageDialog(
    	                    MenuPrincipal.this,
    	                    "Error al actualizar el listado: " + ex.getMessage()
    	                );
    	            }
    	        }
    	    }
    	});
     
     JScrollPane scroll = new JScrollPane(tabla);
     scroll.setPreferredSize(new Dimension(850, 400));

     JOptionPane.showMessageDialog(
         this,
         scroll,
         "Gestion de usuarios",
         JOptionPane.PLAIN_MESSAGE
     );

 } catch (SQLException e) {
     JOptionPane.showMessageDialog(
         this,
         "Error al listar usuarios: " + e.getMessage()
     );
 }
}

//Permite actualizar o eliminar un usuario registrado.
private void editarUsuario(int id) {
 try {
     UsuarioDAO dao = new UsuarioDAO();
     Usuario usuario = dao.buscarPorId(id);

     if (usuario == null) {
         JOptionPane.showMessageDialog(this,
             "Usuario no encontrado.");
         return;
     }

     JTextField nombreUsuario = new JTextField(usuario.getUserName());
     JTextField nombre = new JTextField(usuario.getNombre());
     JTextField apellido = new JTextField(usuario.getApellido());
     JTextField telefono = new JTextField(usuario.getTelefono());
     JTextField correo = new JTextField(usuario.getEmail());

     Object[] campos = {
         "Usuario:", nombreUsuario,
         "Nombre:", nombre,
         "Apellido:", apellido,
         "Telefono:", telefono,
         "Correo:", correo
     };

     String[] opciones = {
         "Guardar", "Eliminar", "Cancelar"
     };

     int opcion = JOptionPane.showOptionDialog(
         this,
         campos,
         "Gestion de usuario",
         JOptionPane.DEFAULT_OPTION,
         JOptionPane.PLAIN_MESSAGE,
         null,
         opciones,
         opciones[0]
     );

     if (opcion == 0) {

         if (nombreUsuario.getText().isBlank() ||
             nombre.getText().isBlank() ||
             apellido.getText().isBlank() ||
             telefono.getText().isBlank() ||
             correo.getText().isBlank()) {

             JOptionPane.showMessageDialog(this,
                 "Todos los campos son obligatorios.");
             return;
         }

         Usuario actualizado = new Usuario(
             id,
             nombreUsuario.getText().trim(),
             nombre.getText().trim(),
             apellido.getText().trim(),
             telefono.getText().trim(),
             correo.getText().trim(),
             null
         );

         if (dao.actualizar(actualizado)) {
             JOptionPane.showMessageDialog(this,
                 "Usuario actualizado correctamente.");
         }

     } else if (opcion == 1) {

         int confirmar = JOptionPane.showConfirmDialog(
             this,
             "¿Desea eliminar este usuario?",
             "Confirmar eliminacion",
             JOptionPane.YES_NO_OPTION
         );

         if (confirmar == JOptionPane.YES_OPTION) {
             if (dao.eliminar(id)) {
                 JOptionPane.showMessageDialog(this,
                     "Usuario eliminado correctamente.");
             }
         }
     }

 } catch (SQLException e) {
     JOptionPane.showMessageDialog(this,
         "Error: " + e.getMessage());
 }
}

}
