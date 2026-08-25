import java.util.List;

public class ReceberLista {
      public int soma(List<Integer> pagamentos){
        return pagamentos.stream()
                .filter(numero -> numero %2 ==0 )
                .reduce(0, (a,b)-> a + b );



      }

}
