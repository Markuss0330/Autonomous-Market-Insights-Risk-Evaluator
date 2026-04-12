package amire.dto;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class OnChainSignal extends BaseEvent {

    // Użyteczność Sieci i Popyt Fundamentalny
    private long activeAddresses;           // Unikalne adresy robiące transakcje w danym oknie. Przykład: 1054320
    private double nvtRatio;                // Stosunek Wartości Sieci (Market Cap) do wolumenu Transakcji. Przykład: 25.4 (Wskazuje na przewartościowanie)
    private double hashRate;                // Moc obliczeniowa sieci (skalowana do logarytmu dla ML). Przykład: 600.5 (Wartość np. w EH/s)

    // Analiza Kohortowa i "Wiek Monet" (Coin Age Metrics)
    private double coinDaysDestroyed;       // CDD (Liczba przelanych monet * liczba dni spoczynku). Przykład: 15400000.0
    private double vddMultiple;             // Wartość VDD podzielona przez jej 365-dniową średnią. Przykład: 1.8 (Zbliżamy się do szczytu)
    private double spentOutputProfitRatio;  // SOPR (>1 to zysk, <1 to strata realizowana na blockchainie). Przykład: 1.05
    private double longTermHolderSupply;    // Frakcja podaży (0.0-1.0) należąca do posiadaczy > 155 dni. Przykład: 0.74 (74% podaży uśpione)

    // Dynamika Płynności Giełdowej (Exchange Flow)
    private double exchangeNetFlowUsd;      // Przepływ netto na giełdy (Inflow - Outflow). Przykład: -25000000.0 (Odpływ 25 mln $ = akumulacja)
    private double stablecoinSupplyRatio;   // Stosunek wyceny BTC do podaży stablecoinów. Przykład: 3.2 (Niskie SSR = duża gotówka na zakupy)
    private double whaleTransferConcentration; // Metryka 0-1 mierząca czy transakcje on-chain idą z zaledwie kilku portfeli wielorybów. Przykład: 0.85
}
