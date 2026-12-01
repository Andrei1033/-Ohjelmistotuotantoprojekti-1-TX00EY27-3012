# Sprint 7 -katselmointiraportti

## 1. Sprintin tavoite ja yhteenveto tehdyistä töistä

Sprint 7:n tavoitteena oli varmistaa Classroom Attendance System -sovelluksen toimivuus Sprint 6:n hyväksymiskriteerien perusteella, tunnistaa ja korjata testauksessa löytyviä virheitä sekä varmistaa projektin laatu CI/CD-putken ja staattisen koodianalyysin avulla.

Sprintin aikana tiimi suoritti seuraavia tehtäviä:

- Laadittiin toiminnallisen ja ei-toiminnallisen testauksen testaussuunnitelma.
- Suoritettiin yksikkö- ja integraatiotestausta.
- Kirjattiin ja seurattiin testauksessa havaittuja virheitä ja ongelmia.
- Tarkistettiin ja päivitettiin Trellon käyttäjätarinoita ja tehtäviä.
- Suoritettiin staattista koodianalyysiä SonarQubella, PMD:llä ja SpotBugsilla.
- Toteutettiin Nielsenin heuristinen arviointi.
- Suoritettiin käyttäjähyväksyntätestaus (UAT) Sprint 6:n hyväksymiskriteerien perusteella.
- Laadittiin jälkikäteen puuttuneet Sprint 5:n ja Sprint 6:n suunnitelmat ja katselmointiraportit, koska niitä ei ollut tehty kyseisten sprinttien aikana.

## 2. Toiminnallisten tehtävien yksityiskohdat

### 2.1 Yksikkö- ja integraatiotestaus

Sprintin aikana suoritettiin yksikkö- ja integraatiotestausta sovelluksen keskeisten toimintojen varmistamiseksi. Testauksessa tarkasteltiin erityisesti käyttäjien, kurssien, oppituntien ja läsnäolotietojen käsittelyä sekä eri järjestelmäkomponenttien yhteistoimintaa.

### 2.2 Bugien ja ongelmien seuranta

Testauksen aikana löydetyille virheille ja ongelmille laadittiin bugiseurantataulukko. Taulukkoon kirjattiin ongelman kuvaus, vakavuus, tila, vastuuhenkilö ja tehty korjaus.

Sprintin aikana käsiteltiin esimerkiksi seuraavia ongelmia:

- Ylläpitäjän käyttäjänluontinäkymään lisättiin puuttuva sukunimikenttä.
- Opettajan kurssille lisäämien opiskelijoiden päällekkäinen lisääminen estettiin.
- Ylläpitäjän uloskirjautumispainikkeen kokoa ja sijaintia korjattiin.
- Läsnäoloprosentin automaattista päivittymistä parannettiin.
- Kielenvaihtopainikkeen väriä muutettiin.
- Virheellisillä kirjautumistiedoilla näytettävää varoitusilmoitusta kehitettiin.

### 2.3 Tuotebacklogin tarkentaminen

Trellon tuotebacklog tarkistettiin ja käyttäjätarinoita sekä tehtäviä päivitettiin vastaamaan sovelluksen nykyisiä toiminnallisuuksia. Tavoitteena oli varmistaa, että projektin tehtävät ja niiden hyväksymiskriteerit vastaavat toteutettua järjestelmää.

## 3. Ei-toiminnallisten tehtävien yksityiskohdat

### 3.1 CI/CD ja staattinen koodianalyysi

Projektin CI/CD-prosessia suoritettiin Jenkinsillä. Staattisessa koodianalyysissä hyödynnettiin SonarQubea, PMD:tä ja SpotBugsia mahdollisten koodin laatuun ja turvallisuuteen liittyvien ongelmien tunnistamiseksi.

SonarQube-raportin kuvakaappaukset:

<img width="897" height="438" alt="image" src="https://github.com/user-attachments/assets/4a3780b9-9222-40b8-b3b2-c62f5f916b66" />


### 3.2 Heuristinen arviointi

Sovellukselle suoritettiin Nielsenin kymmeneen käytettävyysheuristiikkaan perustuva arviointi. Arvioinnissa tarkasteltiin sovelluksen käyttöliittymää, navigointia, palautteita, virheilmoituksia ja käytettävyyttä.

Arvioinnissa löydetyt ongelmat dokumentoitiin vakavuusluokituksineen ja parannusehdotuksineen.

### 3.3 Käyttäjähyväksyntätestaus (UAT)

Käyttäjähyväksyntätestaus suoritettiin Sprint 6:ssa määriteltyjen hyväksymiskriteerien perusteella. Testauksessa tarkistettiin sovelluksen keskeisten toimintojen vastaavuus määriteltyihin vaatimuksiin.

Testien tulokset ja mahdolliset havaitut ongelmat dokumentoitiin erilliseen UAT-raporttiin.

## 4. Dokumentaation päivitykset

Sprint 7:n aikana projektin dokumentaatiota täydennettiin ja päivitettiin testauksen tulosten perusteella.

Lisäksi tiimi laati jälkikäteen Sprint 5:n ja Sprint 6:n puuttuneet suunnitelmat ja katselmointiraportit, koska kyseisiä dokumentteja ei ollut laadittu alkuperäisten sprinttien aikana. Näin projektin dokumentaatiota saatiin täydennettyä ja yhtenäistettyä.

Sprint 7:n aikana laadittiin ja päivitettiin myös seuraavia dokumentteja:

- Testaussuunnitelma.
- Sijoittelukaavio.
- UAT-Testit
- Heuristisen arvioinnin raportti.

## 5. Jatkotoimenpiteet

Seuraavaksi projektissa keskitytään sovelluksen ja dokumentaation viimeistelyyn.

- Keskeneräisten virhekorjausten viimeistely.
- Korjattujen toimintojen uudelleentestaus.
- Avoimien bugien ja ongelmien arviointi.
- Projektin lopullisen dokumentaation tarkistaminen.
- Sovelluksen lopullisen version ja Docker-julkaisun toimivuuden varmistaminen.

## 6. Tiimin jäsenten osallistuminen

| Tiimin jäsen | Tehtävät | Käytetty aika (h) | Oppituntien tehtävät |
|---|-------|------------------:|----------------------|
| Khaled Marai |  Tehty     |         20h              |   ehty oma Heuristic arviointi. Kaikki arviointi aikana löydetyt ongelmat on korjatu.                   |
| Andrei Tsizikov | Tehty |               23h | Tehty oma Heuristic arviointi. Kaikki arviointi aikana löydetyt ongelmat on korjatu.|
| Aaro Haavisto | Tehty |               26h    |     Laadin ja päivitin testaussuunnitelman. Tarkistin PMD-, SpotBugs- ja SonarQube-analyysien tuloksia. Osallistui virheiden ja ongelmien tunnistamiseen sekä korjaamiseen. Tein Heuristic Evaluation -arvioinnin ja dokumentoin koko tiimin löytämät käytettävyysongelmat. Osallistuin sovelluksen testaukseen ja dokumentointiin.                 |
| Sidiiq Mohamed |   Tehty    | 25h                  |  Korjasin heuristic evaluation löydettyjä ongelmia ja korjasin testejä arvioinnin korjauksien perusteella                    |

## 7. Katselmoinnin yhteenveto

Sprint 7:n aikana keskityttiin Classroom Attendance System -sovelluksen testaukseen, laadunvarmistukseen ja dokumentaation täydentämiseen. Tiimi suoritti toiminnallista ja ei-toiminnallista testausta, heuristisen arvioinnin sekä käyttäjähyväksyntätestauksen.

Testauksessa löydettyjä ongelmia kirjattiin bugiseurantataulukkoon, ja useita sovelluksen toiminnallisuuteen ja käyttöliittymään liittyviä korjauksia toteutettiin. Lisäksi projektin staattista koodilaatua arvioitiin analyysityökaluilla ja CI/CD-prosessia suoritettiin Jenkinsissä.

Sprintin aikana täydennettiin myös aiemmin puuttunutta Sprint 5:n ja Sprint 6:n dokumentaatiota. Sprintin tuloksena projektin testaus- ja projektidokumentaatiota saatiin kattavammaksi ja sovelluksen viimeistelyä edistettiin.
