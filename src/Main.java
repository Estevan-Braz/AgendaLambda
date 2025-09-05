import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        int IDADE_MINIMA = 10;
        List<Pessoa> agenda = new ArrayList<Pessoa>();
        agenda.add(new Pessoa("Nome A", 15, 1000));
        agenda.add(new Pessoa("Nome B", 35, 4500));
        agenda.add(new Pessoa("Nome C", 28, 15000));
        agenda.add(new Pessoa("Nome F", 77, 100));

        List<Pessoa> agendaComAumento = agenda.parallelStream()
                .peek(p -> System.out.println("Processando " + p.getNome()))
                .filter(p -> p.getIdade() > IDADE_MINIMA)
                .map(p-> p.pessoaComAumento(1.1))
                .sorted(Comparator.comparing(Pessoa::getSalario))
                .collect(Collectors.toList());

        agendaComAumento.forEach(System.out::println);

        /*for(Pessoa aux : agenda){
            double aumento = aux.getSalario() * 0.10;
            aux.setSalario(aux.getSalario() + aumento);
        }

        agenda.forEach(System.out::println);
        */


        /*Stream<Pessoa> stream = agenda.stream()
                .filter( p -> p.getIdade() > 30 );

        List<Pessoa>idoso_v0 = stream.collect(Collectors.toList());


        List<Pessoa> idosos = agenda.stream()
                .filter( p -> p.getIdade() > 30 )
                .collect(Collectors.toList());

        idosos.forEach(System.out::println);
*/
        //processo normal
        /*for(Pessoa aux : agenda){
            if(aux.getIdade() > 30){
                System.out.println(aux);
            }
        }*/

    }
}