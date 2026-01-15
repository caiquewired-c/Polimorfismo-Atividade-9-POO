package vendedor;
import gerente.Gerente;

public class Main {
    public static void main(String[] args) {
        // Instanciando Vendedor
        Vendedor v = new Vendedor("Carlos", 101, 2000.0, 50.0, 5);
        v.setComissao(55.0);
        v.setVendasMes(8);
        
        System.out.println("=== VENDEDOR ===");
        System.out.println("Nome: " + v.getNome());
        System.out.println("ID: " + v.getId());
        
        // Chamando métodos sobrecarregados
        v.registrarVenda();
        v.registrarVenda(500.0);
        v.registrarVenda(800.0, "João");
        
        // Chamando método sobrescrito
        System.out.println("Salário total: R$ " + v.calcularSalario());
        System.out.println("Vendas totais: " + v.getVendasMes());
        
        // Instanciando Gerente
        Gerente g = new Gerente("Ana", 201, 5000.0, "Vendas", 1000.0);
        g.setDepartamento("Marketing");
        g.setBonus(1500.0);
        
        System.out.println("\n=== GERENTE ===");
        System.out.println("Nome: " + g.getNome());
        System.out.println("ID: " + g.getId());
        System.out.println("Departamento: " + g.getDepartamento());
        
        // Chamando métodos sobrecarregados
        g.realizarReuniao();
        g.realizarReuniao("Planejamento");
        g.realizarReuniao("Orçamento", 60);
        
        // Chamando método sobrescrito
        System.out.println("Salário total: R$ " + g.calcularSalario());
    }
}