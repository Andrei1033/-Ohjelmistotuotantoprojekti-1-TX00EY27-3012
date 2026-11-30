# Sprint 6:

## Sprintin tavoite
Sprint 6:n tavoitteena on laajentaa sovelluksen lokalisointia tietokantatasolle ja parantaa koodin laatua sekä ylläpidettävyyttä. 
Sprintissä analysoidaan koodia staattisilla analyysityökaluilla, korjataan katselmoinnissa havaittuja ongelmia ja suunnitellaan projektin hyväksymistestaus. 
Lisäksi päivitetään järjestelmän arkkitehtuuridokumentaatio.

## Sprintin kesto

- 2 viikkoa

##  Sprintin tavoitteet
   Sprintin aikana tiimi pyrkii:
- Suunnittelemaan ja toteuttamaan tietokannan lokalisointiratkaisun.
- Päivittämään tietokantamallin monikielisen sisällön tueksi.
- Varmistamaan UTF-8-merkistön ja kielikohtaisen tiedonhaun toiminnan.
- Analysoimaan koodia SonarQubella ja SonarScannerilla tai muulla hyväksytyllä työkalulla.
- Keräämään ja dokumentoimaan koodin laatumittarit.
- Korjaamaan katselmoinnissa havaittuja koodiongelmia refaktoroinnilla.
- Suunnittelemaan hyväksymistestit määriteltyjä vaatimuksia ja käyttäjätarinoita vasten.
- Päivittämään ER-kaavion ja tarvittavat UML-mallit.
- Tallettamaan sprintin tulokset ja dokumentit projektin GitHub-repositorioon.



## Suunnitellut tehtävät ja erittely

| Tehtävä | Työn sisältö | Vastuu |
|---|---|---|
| Tietokannan lokalisointi | Suunnitellaan monikielisen sisällön tallennustapa, päivitetään tietokantarakenne ja ER-kaavio sekä tarkistetaan UTF-8-merkistön toiminta. Testataan tiedon haku ja näyttäminen tuetuilla kielillä. | Andrei Tsizikov |
| Tilastollinen koodikatselmointi | Suoritetaan staattinen analyysi SonarQubella ja SonarScannerilla tai muulla hyväksytyllä työkalulla. Tarkastellaan koodin monimutkaisuutta, metodien kokoa, päällekkäistä tai saavuttamatonta koodia ja mahdollisia virheitä. | Aaro Haavisto |
| Katselmointitulosten raportointi | Kootaan analyysin mittarit, tärkeimmät löydökset ja korjausehdotukset raporttiin. Lisätään tarvittaessa taulukoita, kuvaajia tai kuvakaappauksia. | Koodikatselmoinnista vastaavat tiimin jäsenet |
| Koodin siistiminen ja refaktorointi | Jaetaan monimutkaisia metodeja pienempiin osiin, poistetaan tarpeetonta tai toistuvaa koodia ja yhtenäistetään nimeämistä sekä muotoilua. | Andrei Tsizikov Ja Aaro Haavisto |
| Toiminnan varmistaminen | Suoritetaan yksikkötestit refaktoroinnin jälkeen ja dokumentoidaan tulokset. | Andrei Tsizikov , Aaro Haavisto, Khaled Marai, Sidiiq Mohamed |
| Hyväksymistestien suunnittelu | Määritellään hyväksymiskriteerit ja suunnitellaan toiminnalliset, käytettävyys-, suorituskyky- ja luotettavuustestit. Testit yhdistetään vaatimuksiin tai käyttäjätarinoihin. Testien suorittaminen ei kuulu tähän sprinttiin. | Sidiiq Mohamed |
| Arkkitehtuuridokumentaatio | Päivitetään ER-kaavio ja tarvittavat UML-mallit sekä lisätään tiedostot projektin `/docs`-kansioon. | Khaled Marai |
| Sprintin dokumentaatio | Päivitetään README lokalisointiratkaisulla ja kootaan sprinttiraportti, koodikatselmoinnin tulokset sekä refaktoroinnin yhteenveto. | Khaled Marai |
| Sovelluksen käyttöönotto Kubernetes-ympäristössä | Valmistellaan sovellus Kubernetes-ympäristöön, otetaan se käyttöön ja tarkistetaan, että sovellus käynnistyy ja on käytettävissä. | Khaled Marai |

## Tiimin kapasiteetti ja oletukset
- Tiimin kapasiteetti on sama kuin Sprint 5:ssä. 
- Henkilökohtaiset vastuut sovitaan sprintin suunnittelussa.

Oletukset ja riskit
- Tietokannan lokalisointiratkaisu sopii nykyiseen sovellusarkkitehtuuriin.
- Tietokanta ja sovelluksen tietokantayhteys käsittelevät UTF-8-merkkejä oikein.
- Staattinen analyysityökalu voidaan suorittaa ja sen tulokset voidaan dokumentoida.
- Refaktoroinnin jälkeen voidaan suorittaa projektin yksikkötestit.
- Hyväksymistestit suunnitellaan, mutta niitä ei suoriteta tämän sprintin aikana.
- Nykyiset ER- ja UML-mallit ovat päivitettävissä ilman merkittävää arkkitehtuurin uudelleensuunnittelua.

## Valmiin työn määritelmä

- Tietokannan lokalisointiratkaisu on toteutettu ja dokumentoitu.
- Monikielisen tiedon tallennus ja haku on tarkistettu tuetuilla kielillä.
- Staattinen koodianalyysi on suoritettu ja sen tulokset on dokumentoitu.
- Koodimittarit, löydökset ja suositellut korjaukset on kirjattu raporttiin.
- Katselmoinnissa sovitut tärkeät koodikorjaukset ja refaktoroinnit on tehty.
- Yksikkötestit on suoritettu refaktoroinnin jälkeen ja tulokset on kirjattu.
- Hyväksymistestisuunnitelma sisältää kriteerit, kattavuustaulukon ja odotetut tulokset.
- ER-kaavio ja UML-mallit on päivitetty ja lisätty /docs-kansioon.
- README ja sprinttiraportti on päivitetty.
- Muutokset ja dokumentit on tallennettu GitHub-repositorioon.













