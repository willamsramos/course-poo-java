package application;

<<<<<<< HEAD
import entities.enums.OrderStatus;
import entities.Order;

import java.util.Date;
=======
import entities.Conta;
import entities.ContaEmpresarial;
>>>>>>> 838d3aa (Herança java)

public class Program {
  static void main(String[] args) {

<<<<<<< HEAD
    Order order = new Order(1080, new Date(), OrderStatus.AGUARDANDO_PAGAMENTO);
    System.out.println(order);

    OrderStatus os1 = OrderStatus.ENTREGUE;

    OrderStatus os2 = OrderStatus.valueOf("ENTREGUE");

    System.out.println(os1);
    System.out.println(os2);

  }
=======
    ContaEmpresarial contaEmpresarial = new ContaEmpresarial
            (8010, 0.0, "Alex Brown",
                    500.00);



  }

>>>>>>> 838d3aa (Herança java)
}
