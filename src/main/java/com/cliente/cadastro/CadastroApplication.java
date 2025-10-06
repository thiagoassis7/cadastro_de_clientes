package com.cliente.cadastro;

import com.cliente.cadastro.model.Cliente;
import com.cliente.cadastro.repository.ClienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Optional;
import java.util.Scanner;

@SpringBootApplication
public class CadastroApplication implements CommandLineRunner {

	private final ClienteRepository repo;

	public CadastroApplication(ClienteRepository repo) {
		this.repo = repo;
	}

	public static void main(String[] args) {
		SpringApplication.run(CadastroApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Scanner sc = new Scanner(System.in);
		while (true){
			System.out.println("*---- menu----*");
			System.out.println(" 1 - Cadastrar cliente ");
			System.out.println(" 2 - Listar clientes");
			System.out.println(" 3 - Pesquisar por cpf");
			System.out.println(" 4 - Atualizar por cpf");
			System.out.println(" 5 - Remover por cpf");
			System.out.println(" 0 - Sair");
			System.out.println(" escolhas: ");
			String opc = sc.nextLine().trim();


			switch (opc){
				case "1":Cadastrar(sc);break;
				case "2":listar ();break;
				case "3":pesquisar(sc);break;
				case "4":atualizar(sc);break;
				case "5":remover(sc);break;
				case "0":
					System.out.println("Saindo...");
					sc.close();
					System.exit(0);
				default:
					System.out.println("Opçao invaliva");

			}
		}
	}

	private void remover(Scanner sc) {
		System.out.println("cpf que deseja remover: ");
		String cpf = sc.nextLine().trim();
		Optional<Cliente> opt = repo.findBycpf(cpf);
		if (opt.isEmpty()) {
			System.out.println("Cliente não encontrado. ");
			return;
		}
         repo.delete(opt.get());
		System.out.println("Cliente removido ");


	}

	private void atualizar(Scanner sc) {
		System.out.println("cpf do cliente que deseja atualizar: ");
		String cpf = sc.nextLine().trim();
		Optional<Cliente> opt= repo.findBycpf(cpf);
		if (opt.isEmpty()){
			System.out.println("cliente nao encontrado.");
			return;
		}Cliente c = opt.get();
		System.out.println("Dados atuais: " + c);


		System.out.println("Novo nome (ente = mantem): ");
		String nome = sc.nextLine().trim();
		if (!nome.isEmpty()) c.setNome(nome);

		System.out.println("Novo email(enter = mantem ): ");
		String email = sc.nextLine().trim();
		if (!email.isEmpty()) c.setEmail(email);

		System.out.println("Novo telefone (enter = mantem): ");
		String tel = sc.nextLine().trim();
		if (!tel.isEmpty()) c.setTelefone(tel);

		repo.save(c);
		System.out.println("atualizado " +c);

	}

	private void pesquisar(Scanner sc) {
		System.out.println("cpf para pesquisar");
		String cpf =sc.nextLine().trim();
		Optional<Cliente> opt = repo.findBycpf(cpf);
		if (opt.isPresent()){
			System.out.println(" Encontrado: " + opt.get());
		}else {
			System.out.println("nenhum cliente com esse cpf. ");
		}
	}

	private void listar() {
		System.out.println("---- Lista de clientes ----");
		repo.findAll().forEach(System.out::println);

	}

	private void Cadastrar(Scanner sc) {
		System.out.print("Nome: ");
		String nome = sc.nextLine().trim();
		System.out.print("CPF: ");
		String cpf = sc.nextLine().trim();
		System.out.print("Email: ");
		String email = sc.nextLine().trim();
		System.out.print("Telefone: ");
		String telefone = sc.nextLine().trim();

		if(repo.existsBycpf(cpf)){
			System.out.println("Cpf ja cadastrado!!");
              return;

		}
		Cliente c = new Cliente(nome,cpf,email.isEmpty()? null : email,telefone.isEmpty()? null : telefone);
		try{
			repo.save(c);
			System.out.println("cliente cadastrado com sucesso " + c);
		}catch (DataIntegrityViolationException ex){
			System.out.println("Erro de integridade, talvez cpf duplicado . detalhe: " + ex.getMessage());
		}catch ( Exception e){
			System.out.println("Erro ao salvar: " + e.getMessage());
		}


	}


}

