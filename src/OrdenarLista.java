import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class OrdenarLista {
    public List<Funcionario> filtrar(List<Empresa>empreasa){
        return empreasa.stream()
                .flatMap(empresa -> empresa.getFuncionarios().stream())
                .filter(funcionario -> funcionario.isCltOuNao() && (2026 - funcionario.getDatanascimento()) <25)
                .sorted(Comparator.comparing(Funcionario :: getSalario).reversed())
                .limit(30)
                .collect(Collectors.toList());
    }
}
