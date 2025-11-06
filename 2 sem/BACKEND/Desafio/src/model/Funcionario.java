package model;

public abstract class Funcionario extends Pessoa implements Exibivel{

    private double salarioBase;

    public Funcionario(String n, String e, double s){
        super(n,e);
        this.setSalarioBase(s);
    }

    public Funcionario(){}

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        if (salarioBase >= 0){
            this.salarioBase = salarioBase;
        } else {
            System.out.println("O salario deve ser maior que 0");
        }
    }

    @Override
    public void exibir() {

    }
}
