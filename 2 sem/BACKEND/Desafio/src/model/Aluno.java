package model;

public class Aluno extends Pessoa implements Exibivel{

    private String matricula;
    private int anoIngresso;

    public Aluno (String n, String e, String m, int a){
        super(n, e);
        this.setMatricula(m);
        this.setAnoIngresso(a);
    }

    public Aluno(){}

    public String getMatricula() {
        return matricula;
    }


    public void setMatricula(String matricula) {
        if (matricula != null && matricula.startsWith("A")) {
            this.matricula = matricula;
        } else {
            System.out.println("Matrícula inválida: deve começar com 'A'");
        }
    }

    public int getAnoIngresso() {
        return anoIngresso;
    }


    public void setAnoIngresso(int anoIngresso) {
        if (anoIngresso >= 2000){
            this.anoIngresso = anoIngresso;
        } else{
            System.out.println("Ano de ingresso inválido: deve ser >= 2000");
        }
    }

    @Override
    public void exibir() {
        System.out.println("Tipo: " + getTipo());
        System.out.println("Nome: " + getNome());
        System.out.println("Email: " + getEmail());
        System.out.println("Matrícula: " + getMatricula());
        System.out.println("Ano de Ingresso: " + getAnoIngresso());
        System.out.println("---------------------------");
    }

    @Override
    public String getTipo() {
        return "Aluno";
    }
}