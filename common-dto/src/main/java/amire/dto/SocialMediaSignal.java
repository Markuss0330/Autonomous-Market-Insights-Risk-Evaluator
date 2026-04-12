package amire.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class SocialMediaSignal extends BaseEvent {

    // Profilowanie Źródła Informacji
    private String sourceId;             // Identyfikator twórcy postu/artykułu. Przykład: "Reuters_Financial" lub "elonmusk"
    private String sourceCategory;       // Etykieta grupy źródła. Przykład: "NEWS_AGENCY", "INFLUENCER", "OFFICIAL_COMPANY"
    private double authorityScore;       // Mnożnik wiarygodności konta w przedziale 0.0-1.0. Przykład: 0.95 (wysoki autorytet)

    // Wektoryzacja Przetwarzania Języka Naturalnego (NLP)
    private double sentimentScore;       // Wydźwięk sklasyfikowany przez model NLP (-1.0 skrajnie neg., 1.0 pozyt.). Przykład: 0.72
    private double emotionVectorFear;    // Prawdopodobieństwo wykrycia paniki/strachu w tekście (0.0-1.0). Przykład: 0.12
    private double emotionVectorGreed;   // Prawdopodobieństwo wykrycia rynkowej euforii (0.0-1.0). Przykład: 0.88
    private double topicRelevance;       // Jak bardzo treść dotyczy rozpatrywanego aktywa (0.0 do 1.0). Przykład: 0.99

    // Mechanika Sieci i Filtrowanie Szumu
    private double viralityVelocity;     // Szybkość udostępnień/polubień na minutę krótko po publikacji. Przykład: 450.5
    private double botProbability;       // Oszacowane prawdopodobieństwo, że nadawcą jest bot. Przykład: 0.05
}
