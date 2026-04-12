package amire.dto;

import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Test weryfikujący poprawność przesyłania danychszczególnie krytyczne nanosekundy
 */
public class TechnicalSignalTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void shouldPreserveNanosecondPrecisionAfterSerialization() throws Exception {
        long eventNanos = 1712937600000000055L;
        long ingestionNanos = 1712937600000000099L;

        // Builder
        TechnicalSignal original = TechnicalSignal.builder()
                .ticker("BTC/USDT")
                .eventId("some-uuid")
                .eventEpochNanos(eventNanos)
                .ingestionEpochNanos(ingestionNanos)
                .laggedLogReturns(List.of(0.0012, -0.0005, 0.0021)) //List<Dobule>
                .rsiNormalized(0.65)
                .build();

        // Serializacja
        String jsonResult = objectMapper.writeValueAsString(original);
        System.out.println("Wygenerowany JSON (sprawdź końcówki liczb): " + jsonResult);

        // Deserializacja
        TechnicalSignal deserialized = objectMapper.readValue(jsonResult, TechnicalSignal.class);

        // NotNull
        assertNotNull(deserialized, "Obiekt po deserializacji nie powinien być nullem!");
        // Nanosekundy check
        assertEquals(eventNanos, deserialized.getEventEpochNanos(), "BŁĄD: EventEpochNanos stracił precyzję (zaokrąglenie)!");
        assertEquals(ingestionNanos, deserialized.getIngestionEpochNanos(), "BŁĄD: IngestionEpochNanos stracił precyzję!");
        // Rozmiar i wartość
        assertEquals(3, deserialized.getLaggedLogReturns().size(), "BŁĄD: Lista laggedLogReturns ma zły rozmiar!");
        assertEquals(0.0012, deserialized.getLaggedLogReturns().get(0), "BŁĄD: Wartości w liście zostały zmienione!");
    }
}