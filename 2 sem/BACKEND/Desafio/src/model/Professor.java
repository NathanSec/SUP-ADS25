package model;

public class Professor extends Funcionario {

    private int horasSemana;

    public Professor(String n, String e, double s, int horasSemana) {
        super(n, e, s);
        this.setHorasSemana(horasSemana);
    }

    public Professor(){}

    public int getHorasSemana() {
        return horasSemana;
    }

    public void setHorasSemana(int horasSemana) {
        if (horasSemana >= 1 && horasSemana <= 44) {
            this.horasSemana = horasSemana;
        } else {
            System.out.println("Horas por semana inválidas: devem estar entre 1 e 44");
        }
    }

    public double calcularSalario() {
        return getSalarioBase() + (horasSemana * 50);
    }

    @Override
    public String getTipo() {
        return "Professor";
    }

    @Override
    public void exibir() {
        System.out.println("Tipo: " + getTipo());
        System.out.println("Nome: " + getNome());
        System.out.println("Email: " + getEmail());
        System.out.println("Salário Base: " + getSalarioBase());
        System.out.println("Horas/semana: " + getHorasSemana());
        System.out.println("Salário Calculado: " + calcularSalario());
        System.out.println("---------------------------");
    }
}