package amire.dto;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class DerivativesSignal extends BaseEvent {

    // Mechanika Kontraktów Perpetualnych i Terminowych
    private double openInterestUsd;          // Sumaryczna dolarowa wielkość niespłaconych kontraktów. Przykład: 15000000000.0 (15 mld $)
    private double openInterestChangePeriod; // Różnica OI dla danego okna. Przykład: 50000000.0 (Wpływ nowych 50 mln kapitału)
    private double fundingRatePercentage;    // Roczna stopa procentowa kontraktu swap. Przykład: 0.01 (1%, Longs płacą Shorts)
    private double basisPremiumZScore;       // Różnica w cenie między rynkiem Spot a Futures podana w Z-Score. Przykład: 1.5

    // Architektura Kapitulacji i Przepływów Ekstremalnych
    private double longLiquidationsUsd;      // Wolumen USD uderzający w rynek przez siłowe zamknięcie byków. Przykład: 2500000.0 (Może tworzyć lokalny dołek)
    private double shortLiquidationsUsd;     // Wolumen siłowego zamykania shortów tzw. "Short Squeeze". Przykład: 45000.0

    // Mechanizmy Zabezpieczeń Rynku Opcji (Hedging/Market Making)
    private double netGammaExposure;         // Net GEX Market Makerów (na plus to "kleisty rynek", na minus "wybuchowy"). Przykład: -150000.0
    private double optionsSkew;              // Różnica zmienności OTM Puts a OTM Calls (miara pożądania bezpiecznych opcji). Przykład: 2.5
    private double putCallRatio;             // Proporcje handlu Put do Call. Przykład: 1.15 (Więcej zakładów o spadki)
    private double impliedVolatilityIndex;   // Zmienna wycenianego strachu na opcjach (VIX, DVOL). Przykład: 65.5
}
