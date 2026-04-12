package amire.dto;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class MacroSignal extends BaseEvent {

    // Identyfikacja i Ramowanie Zdarzenia Gospodarczego
    private String indicatorName;        // Ustandaryzowany identyfikator z kalendarza ekonomicznego. Przykład: "US_CPI_MoM", "FED_RATE"
    private String countryCode;          // Kod Państwa wydającego raport. Przykład: "US", "EU", "CN"

    // Macierz Zaskoczenia (Prawdziwe Cechy ML decydujące o repricing'u)
    private double actualValue;          // Surowy ogłoszony wynik ekonomiczny. Przykład: 3.5 (Inflacja wyniosła 3.5%)
    private double consensusForecast;    // Średnia oczekiwań 50 topowych banków/analityków przed faktem. Przykład: 3.3
    private double surpriseDeviationZ;   // Standaryzowany wynik zaskoczenia (Actual - Forecast)/Variancja. Przykład: 1.2 (Rynek w szoku z powodu błędu analityków)

    // Ciągłe Reżimy Makro (Nie wymagają kalendarza, dyktują ogólną wycenę kapitału)
    private double treasuryYield10Y;     // Ryzyko zerowe państwa, rentowność 10-latków USA. Przykład: 4.25 (W %)
    private double centralBankRate;      // Obecna bazowa stopa Fed lub EBC. Przykład: 5.50 (W %)
    private double dollarIndex;          // Siła dolara naprzeciw koszykowi światowemu (DXY). Przykład: 104.2
    private double cyclicalPeRatio;      // Wskaźnik CAPE P/E (Shillera) diagnozujący bańki giełdowe. Przykład: 34.5
}
