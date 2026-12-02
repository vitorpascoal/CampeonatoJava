package campeonatoJava;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
   static Scanner scan = new Scanner(System.in);
   static ArrayList<Time> listaTimes = new ArrayList<>();
    public static void main(String[] args) {
        printMenu();
    }




    public static void printMenu(){
        int escolhaUsuario;
        do{
        
        System.out.println("1 - CADASTRAR TIME");
        System.out.println("2 - LISTAR TIMES");
        System.out.println("3 - REGISTRAR PARTIDA");
        System.out.println("4 - EXIBIR CLASSIFICACAO");
        System.out.println("0 - SAIR");
        escolhaUsuario = scan.nextInt() ;
        scan.nextLine();
        if(escolhaUsuario < 0 || escolhaUsuario > 4){
            System.out.println("Insira um numero valido");
            return;
        }
        validarEscolha(escolhaUsuario);
        }while(escolhaUsuario != 0);
    }




    private static void validarEscolha(int escolhaUsuario) {
        switch(escolhaUsuario){
            case 0:{
                System.out.println("Saindo do sistema");
                break;
            }
            case 1:{
                cadastrarTime();
                break;
            }
            case 2:{
                listarTimes();
                break;
            }
            case 3:{
                registrarPartida();
                break;
            }
            case 4:{
                tabelaClassificacao();
                break;
            }
        }
    }


    private static void cadastrarTime(){
        Time time = new Time();
        System.out.println("Insira o nome do time que quer cadastrar");
        time.setNome(scan.nextLine());


        for(Time t : listaTimes){
            if(t.getNome().equalsIgnoreCase(time.getNome())){
                System.out.println("Este time ja esta cadastrado");
                return;
            }
        }

        System.out.println("Time cadastrado!");
        listaTimes.add(time);
    }

    private static void listarTimes(){
        if(listaTimes.isEmpty()){
            System.out.println("Nao tem nenhum time cadastrado");
            return;
        }
        for(int i = 0; i < listaTimes.size(); i++ ){
            System.out.printf("%d - TIME: %s \n", i + 1, listaTimes.get(i).getNome());
        }        
    }

    private static void registrarPartida(){
        int escolhaUsuario;
        if(listaTimes.size() < 2){
            System.out.println("É preciso ter pelo menos 2 times para registrar uma partida");
            return;
        }
        System.out.println("Insira o time mandante");
        listarTimes();
        escolhaUsuario = scan.nextInt();
        Time timeMandante = listaTimes.get(escolhaUsuario - 1);

        System.out.println("Insira o time Visitante");
        listarTimes();
        escolhaUsuario = scan.nextInt();
        Time timeVisitante = listaTimes.get(escolhaUsuario - 1);

        if(timeMandante == timeVisitante){
            System.out.println("Um time nao pode jogar contra ele mesmo");
            return;
        }

        System.out.println("Insira quantos gols o time mandante fez");
        int golsMandante = scan.nextInt();
        scan.nextLine();

        System.out.println("Insira quantos gols o time visitante fez");
        int golsVisitante = scan.nextInt();
        scan.nextLine();

        if(golsMandante < 0 || golsVisitante < 0){
            System.out.println("Quantidade invalida de gols");
            return;
        }


        if(golsMandante > golsVisitante){
          timeMandante.registrarVitoria(golsMandante,golsVisitante);  
          timeVisitante.registrarDerrota(golsVisitante, golsMandante);
        }
        else if(golsVisitante > golsMandante){
            timeVisitante.registrarVitoria(golsVisitante, golsMandante);
            timeMandante.registrarDerrota(golsMandante, golsVisitante);
        }
        else{
            timeMandante.registrarEmpate(golsMandante, golsVisitante);
            timeVisitante.registrarEmpate(golsVisitante,golsMandante);
        }


    }

    private static void tabelaClassificacao(){
        listaTimes.sort(Comparator.comparingInt(Time::getPontos).reversed().thenComparing(Comparator.comparingInt(Time :: getSaldoGols).reversed()));
        for(int i = 0; i < listaTimes.size(); i++){
        System.out.printf("%d - TIME: %s PONTOS: %d VITORIAS: %d DERROTAS: %d EMPATES: %d SALDO DE GOLS: %d\n", i + 1, listaTimes.get(i).getNome(),listaTimes.get(i).getPontos(),listaTimes.get(i).getVitorias(),listaTimes.get(i).getDerrotas(),listaTimes.get(i).getEmpates(),listaTimes.get(i).getSaldoGols());
        }
    }

    





















}
