package amire.dto;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class TechnicalSignal extends BaseEvent {

    // Oscylatory Rygorystycznie Znormalizowane
    private double rsiNormalized;           // Wskaźnik siły względnej RSI ściśnięty Min-Max do przedziału 0.0-1.0. Przykład: 0.72 (Oznacza RSI = 72)
    private double macdHistogramZScore;     // Różnica linii MACD a Signal wystandaryzowana do Z-Score. Przykład: 1.1 (Momentum wzrostowe)
    private double stochasticOscillatorK;   // Wartość %K oscylatora Stochastycznego w skali 0.0-1.0. Przykład: 0.85

    // Statystyki Kroczące Średnich Giełdowych
    private double priceToEmaRatio20;       // Miara rewersji do średniej (Current Price / EMA 20). Przykład: 1.05 (Cena leży 5% nad średnią)
    private double priceToEmaRatio200;      // Flaga wiodącego trendu (Current Price / EMA 200). Przykład: 1.20 (Zaawansowana hossa)
    private double rollingVariance50;       // Wariancja stóp zwrotu w locie (mierzy chaos w ostatnich 50 świecach). Przykład: 0.0015

    // Tablice Kontekstowe Szeregów Czasowych (Wektory Lagged, tu ukryte są "wspomnienia" modelu)
    private List<Double> laggedLogReturns;      // Zestaw stóp logarytmicznych np. z ostatnich 10 okresów. Przykład tablicy: [0.01, -0.005, 0.002,...]
    private List<Double> laggedVolumeZScore;    // Zestaw historycznych wolumenów (standaryzowany Z-Score). Przykład tablicy: [1.5, 0.2, -0.8,...]

    // Metryka Poszerzonej Zmienności Rynkowej
    private double bollingerBandWidth;      // Relatywna szerokość wstęg Bollingera do detekcji wystrzału ("Squeeze"). Przykład: 0.05
    private double trueRangeNormalized;     // ATR (Average True Range) sprowadzony do procentów ułatwiający Risk Management AI. Przykład: 0.012
}
