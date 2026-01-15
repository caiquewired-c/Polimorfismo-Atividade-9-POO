package vendedor;

import empresa.Funcionario;

public class Vendedor extends Funcionario {
    private double comissao;
    private int vendasMes;
    
    public Vendedor(String nome, int id, double salarioBase, double comissao, int vendasMes) {
        super(nome, id, salarioBase);
        this.comissao = comissao;
        this.vendasMes = vendasMes;
    }
    
    public double getComissao() { return comissao; }
    public void setComissao(double comissao) { this.comissao = comissao; }
    
    public int getVendasMes() { return vendasMes; }
    public void setVendasMes(int vendasMes) { this.vendasMes = vendasMes; }
    
    @Override
    public double calcularSalario() {
        return getSalarioBase() + (vendasMes * comissao);
    }
    
    // Métodos sobrecarregados
    public void registrarVenda() {
        vendasMes++;
        System.out.println("Venda simples registrada");
    }
    
    public void registrarVenda(double valor) {
        vendasMes++;
        System.out.println("Venda de R$ " + valor + " registrada");
    }
    
    public void registrarVenda(double valor, String cliente) {
        vendasMes += 2;
        System.out.println("Venda de R$ " + valor + " para " + cliente);
    }
}