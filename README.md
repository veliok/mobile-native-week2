# Viikko 2: Tehtävälista-sovellus

## Esittely
- **Video:** <https://youtu.be/hV_bFHfg8cQ>


## Datamalli
Sovellus käyttää `Task`-tietoluokkaa, joka määrittelee tehtävien rakenteen. Domain-paketin MockData.kt-tiedosto sisältää 5 ennalta määritettyä tehtävää testausta varten.

`Task`-tietoluokan rakenne:
```kotlin
data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val priority: Int,
    val dueDate: String,
    val done: Boolean
)
```

## Kuinka Compose-tilanhallinta toimii
Jetpack Composessa käyttöliittymä rakennetaan **Composable-funktioista**, jotka kuvaavat miltä UI näyttää annetun **tilan** perusteella.

Kun tila muuttuu, Compose suorittaa **rekomposition**, eli ajaa uudelleen **vain ne composable-funktiot**, jotka lukevat muuttunutta tilaa, ja päivittää käyttöliittymän automaattisesti. Koko käyttöliittymää ei siis piirretä uudelleen, vaan vain muutoksen kannalta relevantit osat.

Summattuna Compose on tilaohjattu käyttöliittymäkirjasto.

## ViewModel
**ViewModel** on komponentti, joka säilyttää tilan konfiguraation muutoksen yli, kuten näytön kääntämisen ja Composable rekomposition.
Siinä missä **remember** pitää tilan tallessa uudelleenpiirron ajan, **ViewModel** varmistaa ettei tila katoa koko käyttöistunnon aikana.

**ViewModel** erottaa myös toimintalogiikan käyttöliittymästä, joka tekee sovelluksen rakenteesta helpommin ymmärrettävän ja testattavan.

## Kuinka käytät
- Avaa projekti **Android Studiossa**   
- Käynnistä sovellus **Android Emulaattorilla** tai fyysisellä Android-laitteella
- Tai asenna saatavilla oleva **APK** suoraan laitteeseesi.