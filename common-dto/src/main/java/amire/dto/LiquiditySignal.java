package amire.dto;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class LiquiditySignal extends BaseEvent {

    // Mikrodane Przestrzenne LOB
    private double bidAskSpread;          // Różnica w cenie między Best Bid a Best Ask. Przykład: 0.10 (Wąski spread = duża płynność)
    private double midPrice;              // Matematyczny środek między bid i ask ((Bid+Ask)/2). Przykład: 65230.45

    // Nierównowaga Przepływu Zleceń (OFI - Stacjonarne Cechy ML)
    private double topLevelImbalance;     // Asymetria popytu/podaży na szczeblu 1 (zakres od -1.0 do 1.0). Przykład: 0.45 (Więcej ofert kupna)
    private double weightedBookSkew;      // Logarytmicznie ważona asymetria obejmująca 5 poziomów wgłąb księgi. Przykład: 1.25 (Silna presja z dołu)

    // Analiza Płynności Głębokiej i Szacowanie Kosztu Transakcyjnego
    private double slippage100kUsd;       // Teoretyczny % spadek ceny w przypadku uderzenia market order za $100k. Przykład: 0.0005 (0.05% poślizgu)
    private double bidDepthTotalZScore;   // Znormalizowana suma wolumenu zleceń kupujących (wsparcie). Przykład: 2.1 (Powyżej historycznej średniej)
    private double askDepthTotalZScore;   // Znormalizowana suma wolumenu zleceń sprzedających (opór). Przykład: -0.5 (Podaż słabnie)

    // Zmienne Dynamiki Transakcyjnej (Tradebook / Flow Dynamics)
    private double aggressiveBuyVolume;   // Wolumen transakcji Market Buy (zabierających liquidity). Przykład: 15.5 (BTC rzucone w rynek)
    private double aggressiveSellVolume;  // Wolumen transakcji Market Sell. Przykład: 12.0 (BTC)
    private double hiddenVolumeEstimate;  // Wykryta wielkość zleceń odnawialnych (algorytmiczna góra lodowa). Przykład: 45.2 (Podejrzenie skupu)
}
