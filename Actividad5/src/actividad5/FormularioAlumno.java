/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad5;

/**
 *
 * @author hugosf
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FormularioAlumno extends JFrame {

    private JTextField txtNombre, txtApellidos, txtEmail, txtEdad, txtTelefono;
    private JLabel lblError;

    public FormularioAlumno() {
        setTitle("Formulario Alumno");
        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2));

       
        add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        add(txtNombre);

        add(new JLabel("Apellidos:"));
        txtApellidos = new JTextField();
        add(txtApellidos);

        add(new JLabel("Email:"));
        txtEmail = new JTextField();
        add(txtEmail);

        add(new JLabel("Edad:"));
        txtEdad = new JTextField();
        add(txtEdad);

        add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField();
        add(txtTelefono);

        JButton btnAgregar = new JButton("Añadir");
        add(btnAgregar);

        lblError = new JLabel("Máximo de 5 alumnos alcanzado");
        lblError.setForeground(Color.RED);
        lblError.setVisible(false);
        add(lblError);

       
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarAlumno();
            }
        });
    }

    private void agregarAlumno() {
        if (Principal.contador >= 5) {
            lblError.setVisible(true);
            return;
        }

        try {
            String nombre = txtNombre.getText();
            String apellidos = txtApellidos.getText();
            String email = txtEmail.getText();
            int edad = Integer.parseInt(txtEdad.getText());
            String telefono = txtTelefono.getText();

            Principal.alumnos[Principal.contador] =
                    new Alumno(nombre, apellidos, email, edad, telefono);

            Principal.contador++;

            lblError.setVisible(false);

          
            txtNombre.setText("");
            txtApellidos.setText("");
            txtEmail.setText("");
            txtEdad.setText("");
            txtTelefono.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Edad debe ser un número", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

