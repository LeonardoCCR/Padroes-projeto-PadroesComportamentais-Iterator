import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CardapioIteratorTest {

    private CardapioDoDia cardapio;

    @BeforeEach
    void setUp() {
        cardapio = new CardapioDoDia(3);
        cardapio.adicionarPrato("Feijoada", 45.90);
        cardapio.adicionarPrato("Frango", 29.90);
    }

    @Test
    void devePercorrerTodosOsItensCorretamente() {
        IteratorPratos iterador = cardapio.createIterator();

        iterador.first();


        assertFalse(iterador.isDone(), "O iterador não deveria estar finalizado.");
        assertEquals("Feijoada", iterador.currentItem().getDetalhes().split(" - ")[0]);


        iterador.next();
        assertFalse(iterador.isDone());
        assertEquals("Frango", iterador.currentItem().getDetalhes().split(" - ")[0]);


        iterador.next();
        assertTrue(iterador.isDone(), "O iterador deveria ter chegado ao fim.");
        assertNull(iterador.currentItem(), "O item atual deve ser nulo após o fim da coleção.");
    }

    @Test
    void deveResetarAOrigemQuandoChamarFirst() {
        IteratorPratos iterador = cardapio.createIterator();

        iterador.first();
        iterador.next();


        iterador.first();

        assertEquals("Feijoada", iterador.currentItem().getDetalhes().split(" - ")[0],
                "O método first() deveria ter resetado o ponteiro para o primeiro item.");
    }

    @Test
    void deveFuncionarComCardapioVazio() {
        CardapioDoDia cardapioVazio = new CardapioDoDia(5);
        IteratorPratos iterador = cardapioVazio.createIterator();

        iterador.first();

        assertTrue(iterador.isDone(), "Um cardápio vazio deve iniciar como 'isDone' verdadeiro.");
        assertNull(iterador.currentItem(), "O item atual de uma lista vazia deve ser nulo.");
    }
}