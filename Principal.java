package Heranca;

public class Principal {

	public static void main(String[] args) {

		// Criando uma Pessoa
		Pessoa pessoa = new Pessoa("João da Silva", "(11) 9999-9999");
		System.out.println("Pessoa: ");
		System.out.println("Nome: " + pessoa.getNome());
		System.out.println("Telefone: " + pessoa.getTelefone());

		System.out.println("----------------------------------------");

		// Criando uma pessoa física
		PessoaFisica pessoaFisica = new PessoaFisica("João da Silva", "(11) 9999-9999", "123.456.789-10",
				"12.345.678-9");
		System.out.println("Pessoa física:");
		System.out.println("Nome: " + pessoaFisica.getNome());
		System.out.println("Telefone: " + pessoaFisica.getTelefone());
		System.out.println("CPF: " + pessoaFisica.getCpf());
		System.out.println("RG: " + pessoaFisica.getRg());

		System.out.println("----------------------------------------");

		// Criando uma pessoa jurídica
		PessoaJuridica pessoaJuridica = new PessoaJuridica("Empresa XYZ", "11) 9999-9999", "77.637.648/0001-61");
		System.out.println("Nome: " + pessoaJuridica.getNome());
		System.out.println("Telefone: " + pessoaJuridica.getTelefone());
		System.out.println("CNPJ: " + pessoaJuridica.getCnpj());
	}

}
