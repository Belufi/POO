public class Teste {

    public static void main(String[] args) {
        
        System.out.println("Instanciando um objeto Aluno...");
            
            //Instanciado um objeto do tipo ALuno e atribuindo valores a seus atributos
            Aluno joão = new Aluno();
            joão.setNome("João da Silva");
            joão.setProntuario("123456");

            System.out.println(joão.getNome());
    }
}