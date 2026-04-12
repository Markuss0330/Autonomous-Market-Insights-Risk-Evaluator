package amire.dto;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@SuperBuilder
public abstract class BaseEvent {

    // Identyfikacja i trasowanie w mikrousługach
    private String eventId;             // Unikalny UUID. Przykład: "550e8400-e29b-41d4-a716-446655440000"
    private String ticker;              // Symbol instrumentu. Przykład: "BTC-USDT" lub "AAPL"
    private String assetClass;          // Klasa aktywa warunkująca analizę. Przykład: "CRYPTO", "EQUITY", "FOREX"

    // Architektura zapobiegania look-ahead bias (nanosekundy zamiast LocalDateTime)
    private long eventEpochNanos;       // Precyzyjny czas zajścia zdarzenia na giełdzie. Przykład: 1712918400000000000 (Oznacza: 12 Kwi 2024 10:40)
    private long ingestionEpochNanos;   // Precyzyjny czas odbioru i przetworzenia przez system. Przykład: 1712918400050000000 (+50ms opóźnienia sieciowego)

    // Stacjonarne zmienne stanu matematycznego (Gotowe dla AI)
    private double currentNominalPrice; // Rzeczywista cena nominalna (do logów i debugu, SI ją zignoruje). Przykład: 65430.50
    private double logReturnPeriod;     // Logarytmiczna stopa zwrotu za ustalony przedział (np. 5 min). Przykład: 0.0015 (wzrost o ok. 0.15%)
    private double rollingVolatility;   // Kroczące odchylenie standardowe stóp zwrotu (np. z 30 okresów). Przykład: 0.024
    private double zScorePrice;         // Z-score odchylenia obecnej ceny od jej średniej kroczącej. Przykład: 1.25 (cena 1.25 odchylenia powyżej średniej)

}
