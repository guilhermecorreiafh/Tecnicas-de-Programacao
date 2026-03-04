package TP01;

import com.db4o.Db4o;
import com.db4o.ObjectContainer;
import com.db4o.query.Query;
import java.util.List;
public class PessoaDAL {

    private static final String BANCO = "Pessoas.db4o";
    private static ObjectContainer db;

    public static void conecta() {
    try {
        db = Db4o.openFile(BANCO);
        System.out.println("Banco db4o aberto com sucesso!");
    } catch (Exception e) {
        db = null;
        Erro.setErro("Erro ao abrir banco: " + e.getMessage());
        System.out.println("Erro ao abrir banco: " + e.getMessage());
    }
}

    public static void desconecta() {
        try {
            if (db != null && !db.ext().isClosed()) {
                db.close();
                System.out.println("Banco db4o fechado com sucesso!");
            }
        } catch (Exception e) {
            Erro.setErro("Erro ao fechar banco: " + e.getMessage());
        }
    }

    public static void inserirPessoa(Pessoa p) {
    if (db == null) { Erro.setErro("Sem conexão com o banco!"); return; }
    try {
        db.set(p);
        db.commit();
    } catch (Exception e) {
        Erro.setErro("Erro ao inserir: " + e.getMessage());
    }
}

    public static Pessoa consultarPessoa(int codigo) {
        if (db == null) { Erro.setErro("Sem conexão com o banco!"); return null; }
        try {
            Query q = db.query();
            q.constrain(Pessoa.class);
            q.descend("codigo").constrain(codigo);
            List<Pessoa> resultado = q.execute();
            if (!resultado.isEmpty())
                return resultado.get(0);
        } catch (Exception e) {
            Erro.setErro("Erro na consulta: " + e.getMessage());
            System.out.println("Erro na consulta: " + e.getMessage());
        }
        return null;
    }

    public static void alterarPessoa(Pessoa p) {
    if (db == null) { Erro.setErro("Sem conexão com o banco!"); return; }
    try {
        Pessoa existente = consultarPessoa(p.getCodigo());
        if (existente != null) {
            existente.setNome(p.getNome());
            existente.setSexo(p.getSexo());
            existente.setIdade(p.getIdade());
            db.set(existente);
            db.commit();
        } else {
            Erro.setErro("Pessoa não encontrada para alterar!");
        }
    } catch (Exception e) {
        Erro.setErro("Erro ao alterar: " + e.getMessage());
        System.out.println("Erro ao alterar: " + e.getMessage());
    }
}

    public static void deletarPessoa(int codigo) {
        if (db == null) { Erro.setErro("Sem conexão com o banco!"); return; }
        try {
            Pessoa existente = consultarPessoa(codigo);
            if (existente != null) {
                db.delete(existente);
                db.commit();
            } else {
                Erro.setErro("Pessoa não encontrada para deletar!");
            }
        } catch (Exception e) {
            Erro.setErro("Erro ao deletar: " + e.getMessage());
            System.out.println("Erro ao deletar: " + e.getMessage());
        }
    }
}
