import java.awt.*;
import java.awt.event.*;


class InterfazPrueba extends Frame {

  public InterfazPrueba() {
      setTitle("Mi primera ventana AWT");
      setSize(800, 600);
      setLayout(new FlowLayout());
      Label lblTitulo = new Label("Ingrese su nombre:");
      TextField txtNombre = new TextField(20);
      Button btnAceptar = new Button("Aceptar");

      //add(lblTitulo);
      //add(txtNombre);
      //add(btnAceptar);



    
      setVisible(true);
  }

  public static void main(String[] args){
    System.setProperty("java.awt.headless", "false"); 
      InterfazPrueba ventana = new InterfazPrueba();
      //ventana.addWindowListener(new WindowAdapter()
  }

}