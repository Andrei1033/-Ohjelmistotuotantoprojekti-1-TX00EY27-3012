# Sprint 5:n katselmointiraportti

## Sprintin tavoite

Sprint 5:n tavoitteena oli sovelluksen kansainvälistäminen ja käyttöliittymän lokalisointi.

## Valmistuneet käyttäjätarinat ja tehtävät

- Kielivalinnan toteutus sovelluksen käyttöliittymään.
- Lokalisointiresurssien lisääminen suomeksi, englanniksi, venäjäksi, japaniksi ja arabiaksi.
- Sovelluksen päivittäminen tukemaan useita kieliä Java `ResourceBundle` -ratkaisulla.
- Arabialaisen käyttöliittymän RTL-suunnan ja fonttituen lisääminen.
- Lokalisoinnin käyttöohjeiden lisääminen README-tiedostoon.

## Mikä sujui hyvin

- Lokalisoinnille toteutettiin yhteinen palvelu ja kieliresurssit, joita näkymät voivat käyttää.
- Sovelluksessa on useita vaihtoehtoja, mukaan lukien japanin ja arabian kaltaisia ei-latinalaisia kieliä.
- Tiimin jäsenet pystyivät työskentelemään itsenäisesti ja tehokkaasti.

## Mitä voisi parantaa

- Toteutuksen aikaisempi aloittaminen olisi jättänyt enemmän aikaa testaukseen ja virheiden korjaamiseen.
- Kaikkien näkymien tekstien, päivämäärien, numeroiden ja taulukoiden kielikohtainen toiminta tulee varmistaa järjestelmällisillä testeillä.
- Arabialaisen RTL-asettelun toimivuus tulee tarkistaa koko käyttöliittymässä.


## Tiimin jäsenten sprinttiin käyttämä aika ja tehtävät

| Tiimin jäsen | Tehdyt tehtävät                                                                                                                                                                                             | Käytetty aika | Tila |
|---|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------:|---|
| Khaled Marai | Korjasi japaninkielisen fontin näkymisen sovelluksen eri näkymissä, valintaikkunoissa ja kielivalikoissa. Päivitti käyttöliittymätestit, rakensi Docker-imagen uudelleen sekä korjasi ja testasi lokalisointiongelmia. |      4 päivää | Palautettu |
| Aaro Haavisto | Lokalisoi koko ylläpitäjän sivun.                                                                                                                                                                           |      3 päivää | Palautettu |
| Andrei Tsizikov | Toteutti sovelluksen laajan lokalisoinnin ja korjasi aiempia virheitä.                                                                                                                                      |           27h | Palautettu |
| Sidiiq Mohamed | Lokalisoi opiskelijan sivun ja opiskelijoiden seurantasivun.                                                                                                                                                |      2 päivää | Palautettu |



## Katselmoinnin yhteenveto

Sprintissä luotiin lokalisoinnin perusta kielivalinnalla, kielikohtaisilla resurssitiedostoilla ja arabian RTL-tuella. Seuraavaksi tulee täydentää käyttöliittymän kattavuuden testausta sekä varmistaa, että kaikki sprintin hyväksymiskriteerit, myös numeroiden, päivämäärien ja taulukoiden lokalisointi, täyttyvät.

