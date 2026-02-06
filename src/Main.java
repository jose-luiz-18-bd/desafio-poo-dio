import br.com.dio.desafio.dominio.BootCamp;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Curso curso1 = new Curso();
        curso1.setTitulo("Java 21");
        curso1.setDescricao("Curso completo Java 21");
        curso1.setCargaHoraria(5);

        Curso curso2 = new Curso();
        curso2.setDescricao("Curso completo Javascript");
        curso2.setTitulo("Javascript");
        curso2.setCargaHoraria(10);

        Mentoria mentoria1 = new Mentoria();
        mentoria1.setTitulo("Java");
        mentoria1.setDescricao("Mentoria Java");
        mentoria1.setData(LocalDate.now());

        Mentoria mentoria2 = new Mentoria();
        mentoria2.setTitulo("Javacript");
        mentoria2.setDescricao("Mentoria Javascript");
        mentoria2.setData(LocalDate.now());

        BootCamp bootCamp = new BootCamp();
        bootCamp.setNome("BootCamp Java Developer");
        bootCamp.setDescricao("BootCamp Java Developer como foco no JDK 21");
        bootCamp.getConteudos().add(curso1);
        bootCamp.getConteudos().add(curso2);
        bootCamp.getConteudos().add(mentoria1);

        Dev devJose = new Dev();
        devJose.setNome("José Luiz");
        devJose.inscreverBootCamp(bootCamp);
        System.out.println("Conteúdos Inscritos de José: " + devJose.getConteudosInscritos());
        devJose.progredir();
        devJose.progredir();
        System.out.println("Conteúdos Concluídos de José: " + devJose.getConteudosConcluidos());
        System.out.println("Total de XP de José: " + devJose.calcularTotalXP());

        System.out.println("=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+=+");

        Dev devPietro = new Dev();
        devPietro.setNome("Pietro");
        devPietro.inscreverBootCamp(bootCamp);
        System.out.println("Conteúdos Inscritos de pietro : " + devPietro.getConteudosInscritos());
        devPietro.progredir();
        devPietro.progredir();
        devPietro.progredir();
        System.out.println("Conteúdos Concluídos de pietro : " + devPietro.getConteudosConcluidos());
        System.out.println("Total de XP de pietro : " + devPietro.calcularTotalXP());

//        System.out.println(curso2);
//        System.out.println(curso1);
//        System.out.println(mentoria1);
//        System.out.println(mentoria2);


    }
}