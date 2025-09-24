import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/* ===================== MODELOS ===================== */

class Usuario {
  private String nomeCompleto;
  private String cpf;
  private String email;
  private String cargo;
  private String login;
  private String senha;
  private Perfil perfil;

  public enum Perfil {
    ADMINISTRADOR, GERENTE, COLABORADOR
  }

  public Usuario(String nomeCompleto, String cpf, String email, String cargo,
      String login, String senha, Perfil perfil) {
    this.nomeCompleto = nomeCompleto;
    this.cpf = cpf;
    this.email = email;
    this.cargo = cargo;
    this.login = login;
    this.senha = senha;
    this.perfil = perfil;
  }

  public String getNomeCompleto() {
    return nomeCompleto;
  }

  public Perfil getPerfil() {
    return perfil;
  }

  @Override
  public String toString() {
    return "Usuário: " + nomeCompleto + " (" + perfil + ")";
  }
}

class Projeto {
  private String nome;
  private String descricao;
  private LocalDate dataInicio;
  private LocalDate dataTerminoPrevista;
  private Status status;
  private Usuario gerenteResponsavel;

  public enum Status {
    PLANEJADO, EM_ANDAMENTO, CONCLUIDO, CANCELADO
  }

  public Projeto(String nome, String descricao, LocalDate dataInicio,
      LocalDate dataTerminoPrevista, Usuario gerenteResponsavel) {
    this.nome = nome;
    this.descricao = descricao;
    this.dataInicio = dataInicio;
    this.dataTerminoPrevista = dataTerminoPrevista;
    this.status = Status.PLANEJADO;
    this.gerenteResponsavel = gerenteResponsavel;
  }

  public String getNome() {
    return nome;
  }

  public Status getStatus() {
    return status;
  }

  public void setStatus(Status status) {
    this.status = status;
  }

  @Override
  public String toString() {
    return "Projeto: " + nome + " - Status: " + status +
        " - Gerente: " + gerenteResponsavel.getNomeCompleto();
  }
}

class Equipe {
  private String nome;
  private String descricao;
  private List<Usuario> membros = new ArrayList<>();

  public Equipe(String nome, String descricao) {
    this.nome = nome;
    this.descricao = descricao;
  }

  public void adicionarMembro(Usuario usuario) {
    membros.add(usuario);
  }

  public List<Usuario> getMembros() {
    return membros;
  }

  @Override
  public String toString() {
    return "Equipe: " + nome + " - Membros: " + membros.size();
  }
}

class Tarefa {
  private String titulo;
  private String descricao;
  private Usuario responsavel;
  private boolean concluida;

  public Tarefa(String titulo, String descricao, Usuario responsavel) {
    this.titulo = titulo;
    this.descricao = descricao;
    this.responsavel = responsavel;
    this.concluida = false;
  }

  public void concluir() {
    this.concluida = true;
  }

  @Override
  public String toString() {
    return "Tarefa: " + titulo + " - Responsável: " + responsavel.getNomeCompleto() +
        " - Concluída: " + (concluida ? "Sim" : "Não");
  }
}

/* ===================== SERVIÇOS ===================== */

class UsuarioService {
  private List<Usuario> usuarios = new ArrayList<>();

  public void cadastrar(Usuario usuario) {
    usuarios.add(usuario);
  }

  public List<Usuario> listar() {
    return usuarios;
  }

  public Usuario buscarPorNome(String nome) {
    for (Usuario u : usuarios) {
      if (u.getNomeCompleto().equalsIgnoreCase(nome)) {
        return u;
      }
    }
    return null;
  }
}

class ProjetoService {
  private List<Projeto> projetos = new ArrayList<>();

  public void cadastrar(Projeto projeto) {
    projetos.add(projeto);
  }

  public List<Projeto> listar() {
    return projetos;
  }
}

class EquipeService {
  private List<Equipe> equipes = new ArrayList<>();

  public void cadastrar(Equipe equipe) {
    equipes.add(equipe);
  }

  public List<Equipe> listar() {
    return equipes;
  }
}

/* ===================== MAIN ===================== */

public class projetoMain {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    UsuarioService usuarioService = new UsuarioService();
    ProjetoService projetoService = new ProjetoService();
    EquipeService equipeService = new EquipeService();

    int opcao;
    do {
      System.out.println("\n===== MENU =====");
      System.out.println("1. Cadastrar Usuário");
      System.out.println("2. Listar Usuários");
      System.out.println("3. Cadastrar Equipe");
      System.out.println("4. Listar Equipes");
      System.out.println("5. Cadastrar Projeto");
      System.out.println("6. Listar Projetos");
      System.out.println("0. Sair");
      System.out.print("Escolha: ");
      opcao = sc.nextInt();
      sc.nextLine(); // consumir quebra de linha

      switch (opcao) {
        case 1:
          System.out.print("Nome completo: ");
          String nome = sc.nextLine();
          System.out.print("CPF: ");
          String cpf = sc.nextLine();
          System.out.print("E-mail: ");
          String email = sc.nextLine();
          System.out.print("Cargo: ");
          String cargo = sc.nextLine();
          System.out.print("Login: ");
          String login = sc.nextLine();
          System.out.print("Senha: ");
          String senha = sc.nextLine();
          System.out.print("Perfil (1-ADMIN, 2-GERENTE, 3-COLABORADOR): ");
          int p = sc.nextInt();
          sc.nextLine();
          Usuario.Perfil perfil = Usuario.Perfil.COLABORADOR;
          if (p == 1)
            perfil = Usuario.Perfil.ADMINISTRADOR;
          else if (p == 2)
            perfil = Usuario.Perfil.GERENTE;

          Usuario usuario = new Usuario(nome, cpf, email, cargo, login, senha, perfil);
          usuarioService.cadastrar(usuario);
          System.out.println("Usuário cadastrado!");
          break;

        case 2:
          System.out.println("=== Usuários ===");
          usuarioService.listar().forEach(System.out::println);
          break;

        case 3:
          System.out.print("Nome da equipe: ");
          String nomeEquipe = sc.nextLine();
          System.out.print("Descrição: ");
          String descEquipe = sc.nextLine();
          Equipe equipe = new Equipe(nomeEquipe, descEquipe);

          System.out.print("Deseja adicionar membros? (s/n): ");
          String addMembros = sc.nextLine();
          while (addMembros.equalsIgnoreCase("s")) {
            System.out.print("Digite o nome do usuário: ");
            String nomeUsuario = sc.nextLine();
            Usuario u = usuarioService.buscarPorNome(nomeUsuario);
            if (u != null) {
              equipe.adicionarMembro(u);
              System.out.println("Membro adicionado!");
            } else {
              System.out.println("Usuário não encontrado!");
            }
            System.out.print("Adicionar outro membro? (s/n): ");
            addMembros = sc.nextLine();
          }
          equipeService.cadastrar(equipe);
          System.out.println("Equipe cadastrada!");
          break;

        case 4:
          System.out.println("=== Equipes ===");
          equipeService.listar().forEach(System.out::println);
          break;

        case 5:
          System.out.print("Nome do projeto: ");
          String nomeProj = sc.nextLine();
          System.out.print("Descrição: ");
          String descProj = sc.nextLine();
          LocalDate inicio = LocalDate.now();
          LocalDate terminoPrevisto = inicio.plusMonths(6);

          System.out.print("Nome do gerente responsável: ");
          String nomeGerente = sc.nextLine();
          Usuario gerente = usuarioService.buscarPorNome(nomeGerente);

          if (gerente != null && gerente.getPerfil() == Usuario.Perfil.GERENTE) {
            Projeto proj = new Projeto(nomeProj, descProj, inicio, terminoPrevisto, gerente);
            projetoService.cadastrar(proj);
            System.out.println("Projeto cadastrado!");
          } else {
            System.out.println("Gerente inválido ou não encontrado!");
          }
          break;

        case 6:
          System.out.println("=== Projetos ===");
          projetoService.listar().forEach(System.out::println);
          break;

        case 0:
          System.out.println("Saindo...");
          break;

        default:
          System.out.println("Opção inválida!");
      }

    } while (opcao != 0);

    sc.close();
  }
}
