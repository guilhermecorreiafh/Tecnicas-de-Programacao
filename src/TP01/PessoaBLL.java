package TP01;

public class PessoaBLL {

    public static void validaDados(Pessoa p) {
        Erro.setErro(false);
        if (p.getCodigo() <= 0) {
            Erro.setErro("O código deve ser maior que zero!");
            return;
        }
        if (p.getNome() == null || p.getNome().isEmpty()) {
            Erro.setErro("O nome é obrigatório!");
            return;
        }
        if (p.getSexo() == null || p.getSexo().isEmpty()) {
            Erro.setErro("O sexo é obrigatório!");
            return;
        }
        if (p.getIdade() <= 0) {
            Erro.setErro("A idade deve ser maior que zero!");
            return;
        }
    }

    public static void inserirPessoa(Pessoa p) {
        validaDados(p);
        if (!Erro.getErro()) {
            PessoaDAL.conecta();
            PessoaDAL.inserirPessoa(p);
            PessoaDAL.desconecta();
        }
    }

    public static Pessoa consultarPessoa(int codigo) {
        Erro.setErro(false);
        PessoaDAL.conecta();
        Pessoa p = PessoaDAL.consultarPessoa(codigo);
        PessoaDAL.desconecta();
        return p;
    }

    public static void alterarPessoa(Pessoa p) {
        validaDados(p);
        if (!Erro.getErro()) {
            PessoaDAL.conecta();
            PessoaDAL.alterarPessoa(p);
            PessoaDAL.desconecta();
        }
    }

    public static void deletarPessoa(int codigo) {
        if (codigo <= 0) {
            Erro.setErro("O código deve ser maior que zero!");
            return;
        }
        Erro.setErro(false);
        PessoaDAL.conecta();
        PessoaDAL.deletarPessoa(codigo);
        PessoaDAL.desconecta();
    }
}
