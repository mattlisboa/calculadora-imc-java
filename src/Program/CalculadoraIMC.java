package Program;

import javax.swing.*;
import java.util.Locale;

public class CalculadoraIMC {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        double peso = Double.parseDouble(JOptionPane.showInputDialog("Qual o seu peso?"));
        double altura = Double.parseDouble(JOptionPane.showInputDialog("Qual a sua altura?"));

        double imc = peso / (altura * altura);
        String formatado = String.format("%.2f",imc);

        if (imc <= 18.5){
            JOptionPane.showMessageDialog(null,"Seu IMC é de "+formatado+" Abaixo do Peso ");
        } else if (imc >= 18.6 && imc <= 24.9) {
            JOptionPane.showMessageDialog(null,"Seu IMC é de "+formatado+" Peso Ideal - Parabéns! ");
        } else if (imc >= 25 && imc <= 29.9) {
            JOptionPane.showMessageDialog(null,"Seu IMC é de "+formatado+" Levemente acima do peso ");
        }else if (imc >= 30 && imc <= 34.9) {
            JOptionPane.showMessageDialog(null,"Seu IMC é de "+formatado+" Obesidade Grau I ");
        }else if (imc >= 35 && imc <= 39.9) {
            JOptionPane.showMessageDialog(null,"Seu IMC é de "+formatado+" Obesidade Grau II Severa ");
        }else {
            JOptionPane.showMessageDialog(null,"Seu IMC é de "+formatado+" Obesidade Grau III Mórbida ");
        }
    }
}
