package TP01;
import javax.swing.JOptionPane;

public class PessoaIHM extends javax.swing.JFrame {

    public PessoaIHM() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jButtonSalvar = new javax.swing.JButton();
        jButtonConsultar = new javax.swing.JButton();
        jButtonAlterar = new javax.swing.JButton();
        jButtonDeletar = new javax.swing.JButton();
        jButtonLimpar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Cadastro de Pessoas");

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 18));
        jLabel1.setText("Código");
        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 18));
        jLabel2.setText("Nome");
        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 18));
        jLabel3.setText("Sexo");
        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 18));
        jLabel4.setText("Idade");

        jTextField1.setFont(new java.awt.Font("Tahoma", 0, 18));
        jTextField2.setFont(new java.awt.Font("Tahoma", 0, 18));
        jTextField3.setFont(new java.awt.Font("Tahoma", 0, 18));
        jTextField4.setFont(new java.awt.Font("Tahoma", 0, 18));

        jButtonSalvar.setFont(new java.awt.Font("Tahoma", 0, 18));
        jButtonSalvar.setText("Salvar");
        jButtonSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSalvarActionPerformed(evt);
            }
        });

        jButtonConsultar.setFont(new java.awt.Font("Tahoma", 0, 18));
        jButtonConsultar.setText("Consultar");
        jButtonConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonConsultarActionPerformed(evt);
            }
        });

        jButtonAlterar.setFont(new java.awt.Font("Tahoma", 0, 18));
        jButtonAlterar.setText("Alterar");
        jButtonAlterar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAlterarActionPerformed(evt);
            }
        });

        jButtonDeletar.setFont(new java.awt.Font("Tahoma", 0, 18));
        jButtonDeletar.setText("Deletar");
        jButtonDeletar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonDeletarActionPerformed(evt);
            }
        });

        jButtonLimpar.setFont(new java.awt.Font("Tahoma", 0, 18));
        jButtonLimpar.setText("Limpar");
        jButtonLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonLimparActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup().addComponent(jLabel1).addGap(18,18,18).addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup().addComponent(jLabel2).addGap(18,18,18).addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup().addComponent(jLabel3).addGap(18,18,18).addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup().addComponent(jLabel4).addGap(18,18,18).addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonSalvar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonConsultar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonLimpar))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(50,50,50)
                        .addComponent(jButtonAlterar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonDeletar)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel1).addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel2).addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel3).addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel4).addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18,18,18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jButtonSalvar).addComponent(jButtonConsultar).addComponent(jButtonLimpar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jButtonAlterar).addComponent(jButtonDeletar))
                .addContainerGap())
        );

        pack();
    }

    private void jButtonSalvarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Pessoa p = new Pessoa();
            p.setCodigo(Integer.parseInt(jTextField1.getText()));
            p.setNome(jTextField2.getText());
            p.setSexo(jTextField3.getText());
            p.setIdade(Integer.parseInt(jTextField4.getText()));
            PessoaBLL.inserirPessoa(p);
            if (Erro.getErro())
                JOptionPane.showMessageDialog(null, Erro.getMens());
            else
                JOptionPane.showMessageDialog(null, "Pessoa salva com sucesso!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Código e Idade devem ser números!");
        }
    }

    private void jButtonConsultarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int codigo = Integer.parseInt(jTextField1.getText());
            Pessoa p = PessoaBLL.consultarPessoa(codigo);
            if (Erro.getErro()) {
                JOptionPane.showMessageDialog(null, Erro.getMens());
            } else if (p == null) {
                JOptionPane.showMessageDialog(null, "Pessoa não encontrada!");
            } else {
                jTextField1.setText(String.valueOf(p.getCodigo()));
                jTextField2.setText(p.getNome());
                jTextField3.setText(p.getSexo());
                jTextField4.setText(String.valueOf(p.getIdade()));
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Informe um código válido!");
        }
    }

    private void jButtonAlterarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Pessoa p = new Pessoa();
            p.setCodigo(Integer.parseInt(jTextField1.getText()));
            p.setNome(jTextField2.getText());
            p.setSexo(jTextField3.getText());
            p.setIdade(Integer.parseInt(jTextField4.getText()));
            PessoaBLL.alterarPessoa(p);
            if (Erro.getErro())
                JOptionPane.showMessageDialog(null, Erro.getMens());
            else
                JOptionPane.showMessageDialog(null, "Pessoa alterada com sucesso!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Código e Idade devem ser números!");
        }
    }

    private void jButtonDeletarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int codigo = Integer.parseInt(jTextField1.getText());
            int confirm = JOptionPane.showConfirmDialog(null, "Deseja realmente deletar a pessoa?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                PessoaBLL.deletarPessoa(codigo);
                if (Erro.getErro())
                    JOptionPane.showMessageDialog(null, Erro.getMens());
                else {
                    JOptionPane.showMessageDialog(null, "Pessoa deletada com sucesso!");
                    jTextField1.setText("");
                    jTextField2.setText("");
                    jTextField3.setText("");
                    jTextField4.setText("");
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Informe um código válido!");
        }
    }

    private void jButtonLimparActionPerformed(java.awt.event.ActionEvent evt) {
        jTextField1.setText("");
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PessoaIHM().setVisible(true);
            }
        });
    }

    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4;
    private javax.swing.JTextField jTextField1, jTextField2, jTextField3, jTextField4;
    private javax.swing.JButton jButtonSalvar, jButtonConsultar, jButtonAlterar, jButtonDeletar, jButtonLimpar;
}
