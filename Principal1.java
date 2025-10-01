package Heranca;

public class Principal1 {

	public static void main(String[] args) {

		// Criando um Atendente
		Atendente atendente = new Atendente("Jorge", "123.456.789-10", 2300.00, "Atendente chefe", "Departamento 2",
				250.00);
		System.out.println("Atendente: ");
		System.out.println("Nome: " + atendente.getNome());
		System.out.println("CPF: " + atendente.getCpf());
		System.out.println("Salário: " + atendente.getSalario());
		System.out.println("Cargo: " + atendente.getCargo());
		System.out.println("Departamento: " + atendente.getDepartamento());
		System.out.println("Ajuda de Custo: " + atendente.getAjudadeCusto());

		System.out.println("----------------------------------------");

		// Criando um Gerente
		Gerente gerente = new Gerente("Bárbara", "123.456.789-10", 3460.00, "Gerente", "Departamento 1",
				"Vale Transporte e Convênio Médico", 10000.00);
		System.out.println("Gerente: ");
		System.out.println("Nome: " + gerente.getNome());
		System.out.println("CPF: " + gerente.getCpf());
		System.out.println("Salário: " + gerente.getSalario());
		System.out.println("Cargo: " + gerente.getCargo());
		System.out.println("Departamento: " + gerente.getDepartamento());
		System.out.println("Benefícios: " + gerente.getBeneficios());
		System.out.println("Premiação: " + gerente.getPremiacao());
	}

}
