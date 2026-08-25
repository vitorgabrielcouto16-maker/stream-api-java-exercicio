import java.util.List;
import java.util.stream.Collectors;

public class FiltroFuncionarios {

    public List<Funcionario> filtrar(List<Empresa>empresas){
        return empresas.stream()
                .flatMap(empresa -> empresa.getFuncionarios().stream())
                .filter(funcionario -> funcionario.getDatanascimento() >= 1975
                && funcionario.getDatanascimento() <= 1985 && funcionario.getSalario() <= 3000)
                .collect(Collectors.toList());

    }
}
