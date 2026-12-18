## Harjoitustyö 2

## Pokeripeli

Pelaaja saa aluksi 100 euroa, josta hän voi itse valita panoksen jolla pelata. Ohjelma jakaa pelaajalle 5 korttia sekoitetusta pakasta. Pelaaja voi halutessaan vaihtaa 1-4 korttia ja uudet kortit nostetaan saman pakan jäljellä olevista korteista. Lopuksi ohjelma tarkistaa käden ja maksaa voiton. Peli jatkuu kunnes pelaajalta loppuu rahat tai hän itse lopettaa.


## Ohjelman toiminta

## Kortti ja Maa

Kortti-luokalla on kaksi jäsenmuuttujaa: maa ja arvo. Maa on maa-enum, joten kortilla voi olla vain jokin neljästä sallitusta maasta. Arvo on kokonaisluku 2-14, jossa jätkät, kuningatar, kuningas ja ässä ovat 11-14. Konstruktori tarkistaa arvon ja heittää virheen, jos se on väärä.

Korttilista järjestetään collections.sort()-metodilla.

## Korttipakka ja Kasi

Korttipakka luo konstruktorissa kaikki 52 korttia kahdella sisäkkäisellä silmukalla, joista toinen käy läpi maat ja toinen arvot. Sitten sekoitetaan Collections.Shuffle()- metodilla. Metodi jaa() poistaa listan viimeisen kortin ja palauttaa sen. Jaettu kortti ei siis jää pakkaan ja sama kortti ei voi tulla jaetuksi kahdesti. 

Kasi ottaa konstruktorissa viisi korttia pakasta ja järjestää ne. Metodi vaihda() korvaa annetuissa paikoissa olevat kortit pakan seuraavilla korteilla ja järjestää käden uudelleen. Sääntö, että voi vaihtaa enintään neljä korttia tarkistetaan tässä luokassa. 

## Käden tarkastus 

KadenArvioija sisältää vain staattisia metodeita, joten sen olioita ei luoda. Metodi Arvioi() tekee ensin kopion korttilistasta ja järrjestää sen, jotta alkuperäinen käsi ei muutu. Sitten se selvittää kolme asiaa

1. onko kaikilla korteilla sama maa (väri)
2. ovatko arvot peräkkäin (suora)
3. kuinka monta kertaa kukin arvo esiintyy

kolmas asia selvitetään taulukolla, jonka indeksi on kortin arvo. Taulukon läpikäynnillä saadaan selville, montako paria on ja onko kolmosia tai nelosia.

Suoran tarkastus käy läpi, että jokainen kortti on edellistä yhtä suurempi. Ässä on erikoistapaus, sillä se voi olla pienin tai suurin. Joten kädelle A-2-3-4-5 on oma tarkistus.

Lopuksi yhdistelmät tarkistetaan if-lauseilla arvokkaimmasta heikoimpaan: värisuora, neloset, täyskäsi, väri, suora, kolmoset ja kaksi paria.
Järjestys on tärkeä, koska esimerkiksi täyskäsi sisältää myös kolmoset, ja ensimmäinen täsmäävä ehto palauttaa tuloksen.

## KadenArvo

KadenArvo on enum, joka sisältää jokaisen yhdistelmän nimen ja voittokertoimen. Kertoimet on yhdessä paikassa, joten niiden muuttaminen on helppoa. EI_VOITTOA palauttaa kertoimen 0, joten hävinnyttä kättä ei tarvitse käsitellä erikseen.

## Pelaaja

Pelaaja pitää kirjaa rahoista. Metodi maksa() tarkistaa, että panos on vähintään yksi euro eikä ylitä pelaajan rahoja. a. Rahat ovat yksityinen muuttuja, jota voi muuttaa vain maksa()- ja lisaaVoitto()-metodeilla. Rahat eivät siis voi mennä negatiivisiksi.

## Peli

Peli ohjaa pelin kulkua ja hoitaa kaiken syötteiden lukemisen ja tulostamisen. Pelisilmukka on do-while, joka pelaa kierroksen ja jatkaa kunnes pelaajalta loppuu rahat tai hän lopettaa. 

Kierroksen eteneminen pelaaKierros() -metodissa : panoksen kysyminen ja veloitus, uuden pakan luominen, käden jako, vaihdettavien korttien kysyminen ja vaihto, käden arviointi sekä voiton maksu. Jokainen kierros alkaa uudella pakalla, joten kortit eivät lopu. Vaihtokortit nostetaan samasta pakasta, josta alkuperäinen käsi jaettiin. Pelaajan hylkäämät kortit eivät siis palaa pakkaan.

Syötteiden tarkistus on omissa metodeissaaan : kysyPanos(), kysyVaihdettavat() ja haluaaJatkaa(), jotka kysyvät kunnes syöte on kelvollinen.

## Ohjelman hienous

Käden tarkistus on erillään muusta pelistä joten sen muuttaminen ja testaus on helppoa. Ohjelma hallitsee virheelliset syötteet ilman kaatumista. Ässä toimii suorassa sekä suurimpana, että pienimpänä.

## Mitä opin

Opin erityisesti sen miten ohjelma jaetaan luokkiin niin, että jokaisella luokalla on yksi selkeä tehtävä. Kortti kuvaa yhtä korttia, korttipakka huolehtii jaosta, kasi pitää pelaajan kortteja, kadenArvioija tunnistaa yhdistelmät, pelaaja hallitsee rahoja ja peli ohjaa kokonaisuutta.

Käden tarkastuksen ratkaisemisesta opin myös paljon, sillä päältä päin yksinkertainen tehtävä on loppujen lopuksi monivaiheinen. Pilkotaan pieniin kysymyksiin, onko väri, suora ja kuinka monta kertaa kukin arvo esiintyy. Näiden perusteella jokainen yhdistelmä voidaan päätellä yksinkertaisesti. Opin myös että tarkistusjärjestys on todella tärkeää, sillä täyskäsi sisältää kolmoset, joten arvokkain yhdistelmä täytyy tarkistaa ensin. 

Opin myös luomaan ohjelmaa joka hallitsee käyttäjän syötteet hyvin ilman, että ohjelma kaatuu tai menee virhetilaan vääristä syötteistä.
