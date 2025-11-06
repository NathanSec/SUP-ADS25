package view;

import model.Produto;
import model.Usuario;

public class UsaClasses {
    public static void main(String[] args) {
        Usuario user1 = new Usuario("Luiz", "12345678");
        user1.formatoSystemOut();
        System.out.println(user1.validar());

        Produto p1 = new Produto("Sapato", 1);
        p1.formatoSystemOut();
        System.out.println(p1.formatoString());
        System.out.println(p1.validar());

    }
}
