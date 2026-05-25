public class Main {

    public static void main(String [] args ){

        CardapioDoDia almoco = new CardapioDoDia(3);
        almoco.adicionarPrato("Feijoada Completa", 45.90);
        almoco.adicionarPrato("Filé de Frango Grelhado", 29.90);
        almoco.adicionarPrato("Lasanha Quatro Queijos", 38.50);

        IteratorPratos garcom = almoco.createIterator();

        System.out.println("=== CARDÁPIO EXIBIDO PELO ITERATOR ===");

        for (garcom.first(); !garcom.isDone(); garcom.next()) {
            Prato pratoAtual = garcom.currentItem();
            System.out.println("-> " + pratoAtual.getDetalhes());
        }

        System.out.println("======================================");
    }
}
