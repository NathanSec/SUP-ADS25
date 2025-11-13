package model;

public class Tecnico extends Funcionario {

    private String setor;

    public Tecnico(String n, String e, double s, String setor){
        super(n, e, s);
        this.setSetor(setor);
    }

    public Tecnico(){}

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        if(setor == null || setor.isBlank()){
            System.out.println("Setor inválido");
        } else {
            this.setor = setor;
        }
    }

    @Override
    public String getTipo() {
        return "Técnico";
    }

    @Override
    public void exibir() {
        System.out.println("Tipo: " + getTipo());
        System.out.println("Nome: " + getNome());
        System.out.println("Email: " + getEmail());
        System.out.println("Salário Base: " + getSalarioBase());
        System.out.println("Setor: " + getSetor());
        System.out.println("---------------------------");
    }
}