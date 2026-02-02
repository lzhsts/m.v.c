//fazendo os imports dos componentes graficos

import javax.swing.*;
import java.awt.*;
import javax.swing.text.MaskFormatter;
import java.text.ParseException;

//JFrame é a janela principal
//extend estou trazendo todos os componentes do JFrame
public class CadastroView extends JFrame {

    //componentes da tela de formulario
    private JTextField txtnome = new JTextField(30); //30 colunas representa que voce so pode digitar 30 caracteres
    private JFormattedTextField txtdata;
    private JTextField txtemail = new JTextField(30);
    private JComboBox<String> cbSexo = new JComboBox<>(new String[]{"masculino", "feminino", "outros"});
    private JTextArea arealista = new JTextArea(10, 40); //rows representa as linhas

    public CadastroView() {
        //vriando a mascara de data
        try {
            MaskFormatter mascaradata = new MaskFormatter("##/##/####"); //ajuste para 4 digitos
            mascaradata.setPlaceholderCharacter('_');
            txtdata = new JFormattedTextField(mascaradata);
            txtdata.setColumns(8);
        } catch (ParseException e) {

            txtdata = new JFormattedTextField();
            e.printStackTrace(); //é bom imprimir o erro para saber o que houve
        }

        //criando a janela de cadastro

        setTitle("sistema de cadastro - time luiz");

        setSize(650, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        //criar o painel onde vai ficas as caixas de texto


    }
}



