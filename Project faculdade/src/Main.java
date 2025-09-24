import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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

/* ===================== MAIN ===================== */

public class Main {
    public static void main(String[] args) {
        UsuarioService usuarioService = new UsuarioService();
        ProjetoService projetoService = new ProjetoService();

        // Criar usuários
        Usuario gerente = new Usuario("Ana Silva", "12345678900", "ana@email",
                "Gerente de Projetos", "ana", "1234", Usuario.Perfil.GERENTE);
        Usuario colaborador = new Usuario("João Souza", "09876543211", "joao@email",
                "Desenvolvedor", "joao", "abcd", Usuario.Perfil.COLABORADOR);

        usuarioService.cadastrar(gerente);
        usuarioService.cadastrar(colaborador);

        // Criar equipe
        Equipe equipeDev = new Equipe("Equipe Dev", "Equipe responsável pelo desenvolvimento");
        equipeDev.adicionarMembro(gerente);
        equipeDev.adicionarMembro(colaborador);

        // Criar projeto
        Projeto projeto1 = new Projeto("Sistema de Gestão", "Desenvolver sistema Java",
                LocalDate.now(), LocalDate.now().plusMonths(6), gerente);

        projetoService.cadastrar(projeto1);

        // Exibir dados
        System.out.println("=== Usuários ===");
        usuarioService.listar().forEach(System.out::println);

        System.out.println("\n=== Projetos ===");
        projetoService.listar().forEach(System.out::println);

        System.out.println("\n=== Equipe ===");
        System.out.println(equipeDev);
    }
}
