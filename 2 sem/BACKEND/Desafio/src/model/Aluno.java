package model;

public class Aluno extends Pessoa implements Exibivel{

    private String matricula;
    private int anoIngresso;

    public Aluno (String n, String e, String m, int a){
        super(n,e);
        this.setMatricula(m);
        this.setAnoIngresso(a);

    }

    public Aluno(){};

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public int getAnoIngresso() {
        return anoIngresso;
    }

    public void setAnoIngresso(int anoIngresso) {
        if (anoIngresso >= 2000){
            this.anoIngresso = anoIngresso;
        } else{
            System.out.println("Ano de Ingresso invalido");
        }
    }

    @Override
    public void exibir() {

    }

    @Override
    public void getTipo() {

    }
}
