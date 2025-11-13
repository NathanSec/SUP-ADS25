package model;

public class Tecnico extends Funcionario {

    private String setor;

    public Tecnico(String n, String e, double s, String setor){
        super(n,e,s);
        this.setSetor(setor);
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        if(setor == null || setor.isBlank()){
            System.out.println("Setor invalido");
        } else {
            this.setor = setor;
        }
    }


    @Override
    public void getTipo() {
        
    }

    @Override
    public void exibir() {
        
    }
}
