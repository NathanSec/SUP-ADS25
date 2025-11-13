package model;

public abstract class Pessoa {
    private String nome;
    private String email;

    public Pessoa(String n, String e){
        this.setNome(n);
        this.setEmail(e);
    }

    public Pessoa(){}

    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            System.out.println("Nome inválido");
            return;
        }
        String s = nome.trim();
        if (s.isEmpty()) {
            System.out.println("Nome inválido");
            return;
        }
        char first = Character.toUpperCase(s.charAt(0));
        this.nome = String.valueOf(first) + s.substring(1);
    }

    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            System.out.println("Email inválido");
            return;
        }
        this.email = email;
    }


    public abstract String getTipo();
}