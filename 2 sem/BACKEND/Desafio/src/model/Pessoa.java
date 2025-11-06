package model;

public abstract class Pessoa {
    private String nome,email;

    public Pessoa(String n,String e){
        this.setNome(n);
        this.setEmail(e);
    }

    public Pessoa(){}

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if(nome == null || nome.isBlank()){
            System.out.println("Nome invalido");
        } else {
            this.nome = nome;
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public abstract void getTipo();
}
