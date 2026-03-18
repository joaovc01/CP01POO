package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo; 

public class Principal {
    public static void main(String[] args) {
        Veiculo v1 = new Veiculo();

        // Aplicando a "blindagem" 
        v1.setMotorista("Carlos");
        v1.setPlaca("ABC-1234");
        
        // Corrigindo a falha de segurança do estagiário 
        v1.adicionarCombustivel(50); 
        v1.gastarCombustivel(10);

        System.out.println("Dono: " + v1.getMotorista());
        System.out.println("Placa: " + v1.getPlaca());
        System.out.println("Combustível: " + v1.getCombustivel());
    }
}