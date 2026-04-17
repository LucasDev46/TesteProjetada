import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.text.NumberFormat;
import java.util.stream.Collectors;

public class Principal {

    public static void main(String[] args) {

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        NumberFormat nf = NumberFormat.getInstance(new Locale("pt", "BR"));
        nf.setMinimumFractionDigits(2);

        // 3.1 - inserindo os funcionários
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("Maria",   LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"),  "Operador"));
        funcionarios.add(new Funcionario("João",    LocalDate.of(1990, 5,  12), new BigDecimal("2284.38"),  "Operador"));
        funcionarios.add(new Funcionario("Caio",    LocalDate.of(1961, 5,  2),  new BigDecimal("9836.14"),  "Coordenador"));
        funcionarios.add(new Funcionario("Miguel",  LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice",   LocalDate.of(1995, 1,  5),  new BigDecimal("2234.68"),  "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor",  LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"),  "Operador"));
        funcionarios.add(new Funcionario("Arthur",  LocalDate.of(1993, 3,  31), new BigDecimal("4071.84"),  "Contador"));
        funcionarios.add(new Funcionario("Laura",   LocalDate.of(1994, 7,  8),  new BigDecimal("3017.45"),  "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5,  24), new BigDecimal("1606.85"),  "Eletricista"));
        funcionarios.add(new Funcionario("Helena",  LocalDate.of(1996, 9,  2),  new BigDecimal("2799.93"),  "Gerente"));

        // 3.2 - removendo o João
        funcionarios.removeIf(f -> f.getNome().equals("João"));

        // 3.3 - imprimindo todos os funcionários
        System.out.println("=== 3.3 - TODOS OS FUNCIONÁRIOS ===");
        for (Funcionario f : funcionarios) {
            System.out.println(
                    f.getNome() + " | " +
                            f.getDataNascimento().format(fmt) + " | " +
                            nf.format(f.getSalario()) + " | " +
                            f.getFuncao()
            );

        }

        // 3.4 - aplicando aumento de 10%
        for (Funcionario f : funcionarios) {
            BigDecimal novoSalario = f.getSalario().multiply(new BigDecimal("1.10"));
            f.setSalario(novoSalario);
        }

        // 3.5 - agrupando por função em um Map
        Map<String, List<Funcionario>> porFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        // 3.6 - imprimindo agrupado por função
        System.out.println("\n=== 3.6 - AGRUPADOS POR FUNÇÃO ===");
        for (Map.Entry<String, List<Funcionario>> entry : porFuncao.entrySet()) {
            System.out.println("[ " + entry.getKey() + " ]");
            for (Funcionario f : entry.getValue()) {
                System.out.println("  " + f.getNome() + " | " +
                        f.getDataNascimento().format(fmt) + " | " +
                        nf.format(f.getSalario()));
            }
        }

        // 3.8 - aniversariantes em outubro (10) e dezembro (12)
        System.out.println("\n=== 3.8 - ANIVERSARIANTES MÊS 10 E 12 ===");
        for (Funcionario f : funcionarios) {
            int mes = f.getDataNascimento().getMonthValue();
            if (mes == 10 || mes == 12) {
                System.out.println(f.getNome() + " | " + f.getDataNascimento().format(fmt));
            }
        }

        // 3.9 - funcionário mais velho
        System.out.println("\n=== 3.9 - FUNCIONÁRIO MAIS VELHO ===");
        Funcionario maisVelho = funcionarios.get(0);
        for (Funcionario f : funcionarios) {
            if (f.getDataNascimento().isBefore(maisVelho.getDataNascimento())) {
                maisVelho = f;
            }
        }
        int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
        System.out.println(maisVelho.getNome() + " | " + idade + " anos");

        // 3.10 - ordem alfabética
        System.out.println("\n=== 3.10 - ORDEM ALFABÉTICA ===");
        List<Funcionario> ordenados = new ArrayList<>(funcionarios);
        ordenados.sort(Comparator.comparing(Funcionario::getNome));
        for (Funcionario f : ordenados) {
            System.out.println(f.getNome());
        }

        // 3.11 - total dos salários
        System.out.println("\n=== 3.11 - TOTAL DOS SALÁRIOS ===");
        BigDecimal total = BigDecimal.ZERO;
        for (Funcionario f : funcionarios) {
            total = total.add(f.getSalario());
        }
        System.out.println("Total: " + nf.format(total));

        // 3.12 - quantos salários mínimos cada funcionário ganha
        System.out.println("\n=== 3.12 - SALÁRIOS MÍNIMOS ===");
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        for (Funcionario f : funcionarios) {
            BigDecimal qtd = f.getSalario().divide(salarioMinimo, 2, RoundingMode.FLOOR);
            System.out.println(f.getNome() + " | " + qtd + " salários mínimos");
        }
    }
}