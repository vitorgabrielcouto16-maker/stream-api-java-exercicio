import java.util.List;

public class Main {
    public static void main(String[] args) {
        Funcionario f1 = new Funcionario("Ana", 1980, 2800, true);
        Funcionario f2 = new Funcionario("Marcos", 2003, 6000, true);
        Funcionario f3 = new Funcionario("Jéssica", 2005, 3000, true);
        Funcionario f4 = new Funcionario("Caio", 1970, 1800, true);
        Funcionario f5 = new Funcionario("Maria", 1990, 4000, false);

        List<Funcionario> funcionariosEmpresaA = List.of(f1, f2, f3);
        List<Funcionario> funcionariosEmpresaB = List.of(f4, f5);

        Empresa empresaA = new Empresa("Empresa A", funcionariosEmpresaA);
        Empresa empresaB = new Empresa("Empresa B", funcionariosEmpresaB);

        List<Empresa> empresas = List.of(empresaA, empresaB);

        FiltroFuncionarios filtro = new FiltroFuncionarios();
        List<Funcionario> resultadoParte1 = filtro.filtrar(empresas);

        OrdenarLista ordenar = new OrdenarLista();
        List<Funcionario> resultadoParte3 = ordenar.filtrar(empresas);

        resultadoParte1.forEach(funcionario -> System.out.println(funcionario.getNome() + " | "+ funcionario.getSalario()));
        resultadoParte3.forEach(funcionario -> System.out.println(funcionario.getNome() +" | "+ funcionario.getSalario()));
    }

}
