//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Pets pets = new Pets();
        pets.nome ="Spike";
        pets.especie = "cachorro";
        pets.raca = "golden";

        Clientes cliente01 = new Clientes();
        cliente01.nome = "Jorge";
        cliente01.telefone = 95555555;
        cliente01.pets.add(pets);

        Consulta consulta01 = new Consulta();
        consulta01.data = "17/08/2026";
        consulta01.diagnostico = "Ferida na pata";
        consulta01.tratamento ="Remedio";
        consulta01.veterinario = "Pedro";
        consulta01.pets = pets;

        Historico historico01 = new Historico();
        historico01.consultas.add(consulta01);


        System.out.println(historico01.consultas.get(0).data);
        System.out.println(cliente01.pets.get(0).raca);





    }
}
