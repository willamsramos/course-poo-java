package application;

import entities.ContaEmpresarial;

public class Program {
  static void main(String[] args) {

    ContaEmpresarial contaEmpresarial = new ContaEmpresarial
            (8010, 0.0, "Alex Brown",
                    500.00);

    System.out.println(contaEmpresarial.getLimiteDeEmprestimo());

  }

}
