package gerente;

import empresa.Funcionario;

public class Gerente extends Funcionario {
    private String departamento;
    private double bonus;
    
    public Gerente(String nome, int id, double salarioBase, String departamento, double bonus) {
        super(nome, id, salarioBase);
        this.departamento = departamento;
        this.bonus = bonus;
    }
    
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
    
    public double getBonus() { return bonus; }
    public void setBonus(double bonus) { this.bonus = bonus; }
    
    @Override
    public double calcularSalario() {
        return getSalarioBase() + bonus;
    }
    
    // Métodos sobrecarregados
    public void realizarReuniao() {
        System.out.println("Reunião realizada");
    }
    
    public void realizarReuniao(String pauta) {
        System.out.println("Reunião sobre: " + pauta);
    }
    
    public void realizarReuniao(String pauta, int duracao) {
        System.out.println("Reunião sobre " + pauta + " por " + duracao + " minutos");
    }
}