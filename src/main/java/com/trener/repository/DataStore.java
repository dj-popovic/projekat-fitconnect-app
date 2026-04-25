package com.trener.repository;

import com.trener.model.*;
import com.trener.model.enums.Pol;
import com.trener.model.enums.TipVezbanja;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DataStore {
    private static DataStore instance;

    private Admin admin;
    private List<Trener> treneri = new ArrayList<>();
    private List<Klijent> klijenti = new ArrayList<>();
    private List<Sprava> sprave = new ArrayList<>();
    private List<Rekvizit> rekviziti = new ArrayList<>();
    private List<Zahtev> zahtevi = new ArrayList<>();
    private List<Trening> treninzi = new ArrayList<>();
    private List<Ocena> ocene = new ArrayList<>();
    private List<Chat> chatovi = new ArrayList<>();
    private List<Izvestaj> izvestaji = new ArrayList<>();

    private Object trenutniKorisnik;

    private DataStore() {
        inicijalizujPodatke();
    }

    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    private void inicijalizujPodatke() {

        // =============================================================
        // ADMIN
        // =============================================================
        admin = new Admin("admin", "admin123");

        // =============================================================
        // SPRAVE
        // =============================================================
        Sprava sTraka      = new Sprava("Traka za trcanje");
        Sprava sBucice     = new Sprava("Bucice");
        Sprava sBench      = new Sprava("Klupa za bench press");
        Sprava sLatMasina  = new Sprava("Lat masina");
        Sprava sLegPress   = new Sprava("Leg press");
        Sprava sCable      = new Sprava("Cable crossover");
        Sprava sSmit       = new Sprava("Smit masina");
        Sprava sRowing     = new Sprava("Rowing masina");
        sprave.addAll(List.of(sTraka, sBucice, sBench, sLatMasina, sLegPress, sCable, sSmit, sRowing));

        // =============================================================
        // REKVIZITI
        // =============================================================
        Rekvizit rYoga       = new Rekvizit("Yoga prostirka");
        Rekvizit rGume       = new Rekvizit("Otporni gumeni traci");
        Rekvizit rSkakaljka  = new Rekvizit("Skakaljka");
        Rekvizit rKettlebell = new Rekvizit("Kettlebell 16kg");
        Rekvizit rFoam       = new Rekvizit("Foam roler");
        Rekvizit rMedicinka  = new Rekvizit("Medicinka 5kg");
        rekviziti.addAll(List.of(rYoga, rGume, rSkakaljka, rKettlebell, rFoam, rMedicinka));

        // =============================================================
        // TRENER 1 — Marko Petrovic | marko.trener / lozinka1
        // =============================================================
        Trener marko = new Trener(
                "marko.trener", "lozinka1",
                "Marko", "Petrovic",
                LocalDate.of(1990, 3, 15), Pol.MUSKI,
                "Snaga i kondicija",
                "Licencirani personal trener sa 8 godina iskustva. " +
                "Specijalizovan za izgradnju misicne mase i povecanje snage. " +
                "Radio sa vise od 200 klijenata, od pocetnika do takmicara."
        );
        treneri.add(marko);

        Vezba mBench    = nova("Bench press",
                "Lezi na klupu, spusti sipku do grudi kontrolisano. Laktovi pod 45 stepeni.",
                "https://www.youtube.com/watch?v=rT7DgCr-3pg", null, sBench);
        Vezba mSquat    = nova("Cucanj",
                "Stopala u sirini ramena, kolena prate prste. Spusti se dok butine ne budu paralelne sa podom.",
                "https://www.youtube.com/watch?v=ultWZbUMPL8", null, null);
        Vezba mDeadlift = nova("Mrtvo dizanje",
                "Ledja ravna, pogled napred. Sipka uz telo tokom celog pokreta.",
                "https://www.youtube.com/watch?v=op9kVnSso6Q", null, null);
        Vezba mLat      = nova("Lat pulldown",
                "Hvat siri od ramena. Vuci sipku do brade, zadrzati kontrakciju 1 sekundu.",
                "https://www.youtube.com/watch?v=CAwf7n6Luuc", null, sLatMasina);
        Vezba mLegPr    = nova("Leg press",
                "Stopala u sirini ramena na ploci. Ne zakljucavaj kolena u vrhu pokreta.",
                "https://www.youtube.com/watch?v=IZxyjW7MPJQ", null, sLegPress);
        Vezba mSklekovi = nova("Sklekovi",
                "Telo u ravnoj liniji od glave do peta. Laktovi uz telo pri spustanju.",
                "https://www.youtube.com/watch?v=IODxDxX7oi4", null, null);
        Vezba mPlank    = nova("Plank",
                "Podlaktice na podu, telo ravno. Ne dizi zadnjicu. Disi ravnomerno.",
                "https://www.youtube.com/watch?v=pSHjTRCQxIw", rYoga, null);
        Vezba mBiceps   = nova("Biceps curl sa bucicama",
                "Laktovi uz telo, ne ljuljaj telo. Sporo spustanje — 3 sekunde dole.",
                "https://www.youtube.com/watch?v=ykJmrZ5v0Oo", null, sBucice);

        for (Vezba v : List.of(mBench, mSquat, mDeadlift, mLat, mLegPr, mSklekovi, mPlank, mBiceps))
            marko.dodajVezbu(v);

        // =============================================================
        // TRENER 2 — Ana Jovanovic | ana.trener / lozinka2
        // =============================================================
        Trener ana = new Trener(
                "ana.trener", "lozinka2",
                "Ana", "Jovanovic",
                LocalDate.of(1993, 7, 22), Pol.ZENSKI,
                "Yoga i funkcionalni trening",
                "Sertifikovani yoga instruktor i nutricionista sa 6 godina iskustva. " +
                "Specijalizovana za kucni trening, fleksibilnost i redukciju stresa."
        );
        treneri.add(ana);

        Vezba aWarrior  = nova("Warrior II (Yoga)",
                "Noge siroko, prednja koleno iznad glezneka. Ruke paralelne sa podom. Zadrzati 30-60s.",
                "https://www.youtube.com/watch?v=QptB1vRk7UA", rYoga, null);
        Vezba aJumping  = nova("Jumping jacks",
                "Koordinisani skokovi sa sirenjem ruku i nogu. Zagrevanje 2 minuta. Drzati ritam.",
                "https://www.youtube.com/watch?v=c4DAnQ6DtF8", rSkakaljka, null);
        Vezba aMountain = nova("Mountain climbers",
                "Pozicija skleka, naizmenicno privlaci kolena ka grudima brzo. Drzati telo ravno.",
                "https://www.youtube.com/watch?v=nmwgirgXLYM", rYoga, null);
        Vezba aGlutes   = nova("Glute bridge",
                "Lezi na ledja, savij kolena. Podizaj kukove dok telo ne bude ravno. Stisni zadnjicu.",
                "https://www.youtube.com/watch?v=OUgsJ8-Vi0E", rYoga, null);
        Vezba aKettle   = nova("Kettlebell swing",
                "Sagnuti napred sa ravnim ledjima, zamah izmedju nogu pa do visine ramena. Snaga iz kukova.",
                "https://www.youtube.com/watch?v=YSxHifyI6s8", rKettlebell, null);
        Vezba aBandRow  = nova("Rowing sa gumenim trakom",
                "Pricvrsti traku. Povlaci ka stomaku, zadrzati 1s, kontrolisano pusti.",
                "https://www.youtube.com/watch?v=xQNrFHEMhI4", rGume, null);
        Vezba aCucnjevi = nova("Cucanj sa gumenim trakom",
                "Stavi traku iznad kolena. Cucanj tehnikom, traka pruza otpor abduktorima.",
                "https://www.youtube.com/watch?v=aclHkVaku9U", rGume, null);

        for (Vezba v : List.of(aWarrior, aJumping, aMountain, aGlutes, aKettle, aBandRow, aCucnjevi))
            ana.dodajVezbu(v);

        // =============================================================
        // TRENER 3 — Stefan Nikolic | stefan.trener / lozinka5
        // =============================================================
        Trener stefan = new Trener(
                "stefan.trener", "lozinka5",
                "Stefan", "Nikolic",
                LocalDate.of(1988, 11, 5), Pol.MUSKI,
                "Kardio i mrsavljenje",
                "Trener sa 10 godina iskustva u oblasti kardia i mrsavljenja. " +
                "Bivsi maratonac. Pomaze klijentima da dostignu idealan kalorijski deficit."
        );
        treneri.add(stefan);

        Vezba sInterval = nova("Intervalni trening — traka",
                "3 min lagano (6 km/h), 1 min brzo (12 km/h). Ponavljati 8 puta.",
                "https://www.youtube.com/watch?v=_kGESn8ArrU", null, sTraka);
        Vezba sRowMas   = nova("Rowing masina",
                "Sedeci, povlaci rukovet ka struku. Prvo noge, pa ledja, pa ruke. 24 poteza/min.",
                "https://www.youtube.com/watch?v=zJs_NN2MCRs", null, sRowing);
        Vezba sBurpee   = nova("Burpees",
                "Cucanj dole, iskorak u plank, skleka, vrati se, skok gore sa rukama iznad glave.",
                "https://www.youtube.com/watch?v=818PNm_LCCA", null, null);
        Vezba sBoxJump  = nova("Box jump",
                "Cucanj i eksplozivni skok na kutiju. Mekano sletanje. Silazak koracima.",
                "https://www.youtube.com/watch?v=52r_Ul5k03g", null, null);
        Vezba sTrbusnjaci = nova("Trbusnjaci bicycle",
                "Lezi, ruke iza glave. Naizmenicno privlaci koleno i rotira lakat ka njemu.",
                "https://www.youtube.com/watch?v=9FGilxCbdz8", rYoga, null);

        for (Vezba v : List.of(sInterval, sRowMas, sBurpee, sBoxJump, sTrbusnjaci))
            stefan.dodajVezbu(v);

        // =============================================================
        // KLIJENT 1 — Petar Nikolic | petar.klijent / lozinka3
        // Trener: Marko | 2 odradjena treninga + 1 na cekanju | chat
        // =============================================================
        Klijent petar = new Klijent(
                "petar.klijent", "lozinka3",
                "Petar", "Nikolic",
                LocalDate.of(1998, 5, 10), Pol.MUSKI,
                182.0, 85.0,
                "Grudi 100cm, struk 88cm, biceps 38cm",
                "Povremeni bol u donjem delu ledja pri tezim vežbama",
                3, TipVezbanja.GYM
        );
        klijenti.add(petar);
        povezi(petar, marko);

        // Trening A — odradjen, ocenjen
        Trening tA = trening("Trening A — Gornji deo tela",
                "Fokus na grudi, ledja i ramena. Tehnika pre tezine.",
                LocalDate.of(2025, 3, 1), true, LocalDate.of(2025, 3, 3));
        tA.dodajStavku(new StavkaTreninga(mBench,    10, 4, 12));
        tA.dodajStavku(new StavkaTreninga(mLat,      12, 3, 10));
        tA.dodajStavku(new StavkaTreninga(mBiceps,   12, 3,  8));
        tA.dodajStavku(new StavkaTreninga(mPlank,     1, 3,  5));
        treninzi.add(tA); petar.dodajTrening(tA);

        oceniTrening(petar, tA, 4, "Dobar trening! Bench press mi je bio malo tezak.");
        oceniVezbu(petar, mLat,   5, "Odlicna vezba, savrseno osecam ledja.");
        oceniVezbu(petar, mBench, 3, "Bench je bio tezak za moja ledja — smanjicu tezinu.");

        // Trening B — odradjen, ocenjen
        Trening tB = trening("Trening B — Donji deo tela",
                "Noge i gluteusi. Obavezno zagrevanje pre cucnjeva.",
                LocalDate.of(2025, 3, 8), true, LocalDate.of(2025, 3, 10));
        tB.dodajStavku(new StavkaTreninga(mSquat,    8, 4, 15));
        tB.dodajStavku(new StavkaTreninga(mLegPr,   12, 3, 12));
        tB.dodajStavku(new StavkaTreninga(mSklekovi,15, 3,  8));
        treninzi.add(tB); petar.dodajTrening(tB);

        oceniTrening(petar, tB, 5, "Odlican trening! Cucnjevi su ubojiti ali se osecam super.");
        oceniVezbu(petar, mSquat, 5, "Cucanj je kralj vezbi, hvala na formi!");

        // Trening C — na cekanju
        Trening tC = trening("Trening C — Full body snaga",
                "Kompletan trening. Mrtvo dizanje prvi put — paziti na tehniku!",
                LocalDate.of(2025, 3, 15), false, null);
        tC.dodajStavku(new StavkaTreninga(mDeadlift, 6, 4, 20));
        tC.dodajStavku(new StavkaTreninga(mBench,    8, 3, 12));
        tC.dodajStavku(new StavkaTreninga(mSquat,   10, 3, 15));
        tC.dodajStavku(new StavkaTreninga(mPlank,    1, 3,  5));
        treninzi.add(tC); petar.dodajTrening(tC);

        // Ocena trenera
        oceniTrenera(petar, marko, 5, "Marko je odlican trener, uvek dostupan i pun saveta!");

        // Chat Petar — Marko
        Chat cPM = pronadjiIliKreirajChat(petar, marko);
        msg(cPM, "Zdravo Marko! Jedva cekam da pocnemo!", petar, marko, -15, 9, 10);
        msg(cPM, "Zdravo Petre! Dobrodosao. Pogledao sam profil — odlicna polazna tacka. Kreni sa Treningom A.", marko, petar, -15, 9, 45);
        msg(cPM, "Odradio sam Trening A! Bench press mi je bio malo tezak al sam prosao sva ponavljanja :)", petar, marko, -12, 18, 20);
        msg(cPM, "Odlicno! Normalno za pocetak. Sledeci put smanji tezinu za 5kg i fokusiraj se na tehniku.", marko, petar, -12, 19, 5);
        msg(cPM, "Hvala! Kada da odradim Trening B?", petar, marko, -11, 10, 0);
        msg(cPM, "Prekosutra je idealno. Daj telu dan odmora, mozda lagana setnja sutra.", marko, petar, -11, 10, 30);
        msg(cPM, "Odradio sam i Trening B! Cucnjevi su me ubili ali se osecam odlicno :D", petar, marko, -8, 17, 15);
        msg(cPM, "Haha to je dobar znak! Misici rade. Trening C je sledeci — mrtvo dizanje, gledamo video zajedno pre.", marko, petar, -8, 18, 0);
        msg(cPM, "Spreman sam! Jedva cekam.", petar, marko, -1, 8, 30);
        msg(cPM, "Sutra u 10h? Budi odmoran, spavaj dovoljno veceras.", marko, petar, -1, 9, 0);

        // =============================================================
        // KLIJENT 2 — Milica Stojanovic | milica.klijent / lozinka4
        // Trener: Ana | 1 odradjen + 2 na cekanju | chat
        // =============================================================
        Klijent milica = new Klijent(
                "milica.klijent", "lozinka4",
                "Milica", "Stojanovic",
                LocalDate.of(2000, 2, 14), Pol.ZENSKI,
                168.0, 62.0,
                "Struk 66cm, kukovi 94cm",
                "Nema zdravstvenih problema",
                4, TipVezbanja.HOME
        );
        milica.dodajRekvizit(rYoga);
        milica.dodajRekvizit(rGume);
        milica.dodajRekvizit(rKettlebell);
        klijenti.add(milica);
        povezi(milica, ana);

        Trening tM1 = trening("Jutarnja rutina — Energija i pokretljivost",
                "Lagan start za dan. Idealno ujutru pre dorucka ili sat posle.",
                LocalDate.of(2025, 3, 5), true, LocalDate.of(2025, 3, 6));
        tM1.dodajStavku(new StavkaTreninga(aJumping,  30, 3, 5));
        tM1.dodajStavku(new StavkaTreninga(aWarrior,   1, 2, 6));
        tM1.dodajStavku(new StavkaTreninga(aMountain, 20, 3, 6));
        tM1.dodajStavku(new StavkaTreninga(aGlutes,   15, 3, 8));
        treninzi.add(tM1); milica.dodajTrening(tM1);

        oceniTrening(milica, tM1, 5, "Savrsena jutarnja rutina! Osecam se puno energicnije tokom dana.");
        oceniVezbu(milica, aWarrior, 4, "Malo zahtevna za ravnotezu ali napreduje!");
        oceniVezbu(milica, aGlutes,  5, "Odlicno — stvarno osecam gluteuse.");

        Trening tM2 = trening("Snaga i tonus — kettlebell i gume",
                "Malo intenzivniji trening sa opremom. Pauza 60s izmedju serija.",
                LocalDate.of(2025, 3, 12), false, null);
        tM2.dodajStavku(new StavkaTreninga(aKettle,  15, 4, 10));
        tM2.dodajStavku(new StavkaTreninga(aBandRow, 12, 3,  8));
        tM2.dodajStavku(new StavkaTreninga(aCucnjevi,15, 4, 10));
        tM2.dodajStavku(new StavkaTreninga(aMountain,20, 3,  5));
        treninzi.add(tM2); milica.dodajTrening(tM2);

        Trening tM3 = trening("Yoga i istezanje — oporavak",
                "Lagani trening za oporavak. Fokus na disanje i opustanje.",
                LocalDate.of(2025, 3, 19), false, null);
        tM3.dodajStavku(new StavkaTreninga(aWarrior, 1, 3, 10));
        tM3.dodajStavku(new StavkaTreninga(aGlutes, 20, 2,  8));
        treninzi.add(tM3); milica.dodajTrening(tM3);

        oceniTrenera(milica, ana, 5, "Ana je izuzetna trenerica! Uvek motivise i casovi su zabavni. Toplo preporucujem!");

        Chat cMA = pronadjiIliKreirajChat(milica, ana);
        msg(cMA, "Zdravo Ana! Uzbudjena sam sto pocinjemo. Nemam puno iskustva sa treningom kod kuce.", milica, ana, -20, 11, 0);
        msg(cMA, "Zdravo Milice! Bez brige, pocecemo polako. Vidim da imas jogu, gume i kettlebell — savrseno!", ana, milica, -20, 11, 30);
        msg(cMA, "Da! Da li treba jos nesto da kupim?", milica, ana, -19, 9, 15);
        msg(cMA, "To je sasvim dovoljno za sada. Poslala sam ti Jutarnju rutinu. Probaj sutra ujutru!", ana, milica, -19, 10, 0);
        msg(cMA, "Odradila sam! Warrior pose mi je bila malo teska za ravnotezu ali sam je odrzala!", milica, ana, -17, 8, 45);
        msg(cMA, "Bravo! Ravnoteza dolazi sa praksom. Probaj da gledas u jednu tacku na podu dok si u pozi.", ana, milica, -17, 9, 30);
        msg(cMA, "Sjajan savet! Kada ide sledeci trening?", milica, ana, -10, 18, 0);
        msg(cMA, "Sledeci je malo intenzivniji sa kettlebell-om. Spremi se! Za 2 dana.", ana, milica, -10, 18, 30);
        msg(cMA, "Super, jedva cekam! 💪", milica, ana, -9, 9, 0);

        // =============================================================
        // KLIJENT 3 — Nikola Markovic | nikola.klijent / lozinka6
        // Trener: Stefan | 1 trening na cekanju | kratki chat
        // =============================================================
        Klijent nikola = new Klijent(
                "nikola.klijent", "lozinka6",
                "Nikola", "Markovic",
                LocalDate.of(1995, 8, 20), Pol.MUSKI,
                178.0, 95.0,
                "Struk 98cm",
                "Visok krvni pritisak — izbegavati veoma intenzivne napore",
                3, TipVezbanja.GYM
        );
        klijenti.add(nikola);
        povezi(nikola, stefan);

        Trening tN1 = trening("Kardio uvod — postepeni start",
                "Lagani kardio trening prilagodjen pocetniku. Fokus na disanje i oporavak.",
                LocalDate.of(2025, 3, 10), false, null);
        tN1.dodajStavku(new StavkaTreninga(sInterval,   1, 4, 16));
        tN1.dodajStavku(new StavkaTreninga(sBurpee,     8, 3, 10));
        tN1.dodajStavku(new StavkaTreninga(sTrbusnjaci,20, 3,  8));
        treninzi.add(tN1); nikola.dodajTrening(tN1);

        oceniTrenera(nikola, stefan, 4, "Stefan razume moja ogranicenja i prilagodjava treninge odlicno.");

        Chat cNS = pronadjiIliKreirajChat(nikola, stefan);
        msg(cNS, "Zdravo Stefan! Zelim da izgubim oko 10kg ali imam visok pritisak pa se bojim da preterujem.", nikola, stefan, -12, 10, 0);
        msg(cNS, "Zdravo Nikola! Mudro razmisljas. Gradimo postepeno i pratimo kako reaguje telo. Pocecemo lagano.", stefan, nikola, -12, 10, 45);
        msg(cNS, "Hvala na razumevanju!", nikola, stefan, -11, 9, 0);
        msg(cNS, "Poslao sam ti prvi trening. Ako osecas vrtoglavicu ili nelagodnost — odmah stani i javi mi.", stefan, nikola, -11, 9, 30);
        msg(cNS, "Razumem, bicu oprezan. Kada treba da odradim trening?", nikola, stefan, -5, 14, 0);
        msg(cNS, "Kada god se osecas odmorno — ali ne kasni vise od 3 dana. Telo treba rutinu.", stefan, nikola, -5, 14, 30);

        // =============================================================
        // KLIJENT 4 — Jovana Ilic | jovana.klijent / lozinka7
        // Nema trenera | 1 odbijen zahtev + 1 na cekanju
        // =============================================================
        Klijent jovana = new Klijent(
                "jovana.klijent", "lozinka7",
                "Jovana", "Ilic",
                LocalDate.of(2002, 6, 3), Pol.ZENSKI,
                165.0, 55.0,
                "Bez merenja",
                "Nema zdravstvenih problema",
                5, TipVezbanja.HOME
        );
        klijenti.add(jovana);

        // Odbijen zahtev ka Marku
        Zahtev zJM = new Zahtev(jovana, marko);
        zJM.odbij();
        zahtevi.add(zJM);
        jovana.dodajZahtev(zJM);
        marko.dodajZahtev(zJM);

        // Zahtev na cekanju ka Ani
        Zahtev zJA = new Zahtev(jovana, ana);
        zahtevi.add(zJA);
        jovana.dodajZahtev(zJA);
        ana.dodajZahtev(zJA);

        // =============================================================
        // IZVESTAJI
        // =============================================================
        Izvestaj iz1 = new Izvestaj("Mesecni",   "Januar 2025",  145000.00);
        Izvestaj iz2 = new Izvestaj("Mesecni",   "Februar 2025", 162000.00);
        Izvestaj iz3 = new Izvestaj("Kvartalni", "Q1 2025",      437000.00);
        izvestaji.addAll(List.of(iz1, iz2, iz3));
        admin.dodajIzvestaj(iz1);
        admin.dodajIzvestaj(iz2);
        admin.dodajIzvestaj(iz3);
    }

    // ================================================================
    // POMOCNE METODE ZA INICIJALIZACIJU
    // ================================================================

    private Vezba nova(String naziv, String napomena, String link, Rekvizit r, Sprava s) {
        Vezba v = new Vezba(naziv, napomena, link);
        if (r != null) v.setRekvizit(r);
        if (s != null) v.setSprava(s);
        return v;
    }

    private Trening trening(String naziv, String opis, LocalDate dodela,
                             boolean odradjen, LocalDate datumOdradjivanja) {
        Trening t = new Trening(naziv, opis, dodela);
        if (odradjen) {
            t.setOdradjen(true);
            t.setDatumOdradjivanja(datumOdradjivanja);
        }
        return t;
    }

    private void povezi(Klijent k, Trener t) {
        k.setTrener(t);
        t.dodajKlijenta(k);
        Zahtev z = new Zahtev(k, t);
        z.prihvati();
        zahtevi.add(z);
        k.dodajZahtev(z);
        t.dodajZahtev(z);
    }

    private void oceniTrening(Klijent k, Trening t, int stars, String komentar) {
        Ocena o = new Ocena(stars, komentar, t);
        ocene.add(o);
        k.dodajOcenu(o);
    }

    private void oceniVezbu(Klijent k, Vezba v, int stars, String komentar) {
        Ocena o = new Ocena(stars, komentar, v, true);
        ocene.add(o);
        k.dodajOcenu(o);
    }

    private void oceniTrenera(Klijent k, Trener t, int stars, String komentar) {
        Ocena o = new Ocena(stars, komentar, t);
        ocene.add(o);
        k.dodajOcenu(o);
        t.izracunajProsecnuOcenu(ocene);
    }

    private void msg(Chat chat, String sadrzaj, Korisnik od, Korisnik ka,
                     int daysOffset, int hour, int minute) {
        LocalDateTime vreme = LocalDateTime.now()
                .plusDays(daysOffset).withHour(hour).withMinute(minute).withSecond(0).withNano(0);
        Poruka p = new Poruka(sadrzaj, od, ka) {
            @Override public LocalDateTime getDatumSlanja() { return vreme; }
        };
        chat.dodajPoruku(p);
    }

    // ================================================================
    // GETTERI / SETTERI
    // ================================================================
    public Admin getAdmin() { return admin; }
    public List<Trener> getTreneri() { return treneri; }
    public List<Klijent> getKlijenti() { return klijenti; }
    public List<Sprava> getSprave() { return sprave; }
    public List<Rekvizit> getRekviziti() { return rekviziti; }
    public List<Zahtev> getZahtevi() { return zahtevi; }
    public List<Trening> getTreninzi() { return treninzi; }
    public List<Ocena> getOcene() { return ocene; }
    public List<Chat> getChatovi() { return chatovi; }
    public List<Izvestaj> getIzvestaji() { return izvestaji; }
    public Object getTrenutniKorisnik() { return trenutniKorisnik; }
    public void setTrenutniKorisnik(Object k) { this.trenutniKorisnik = k; }

    public Trener pronadjiTreneraPoKorisnickomImenu(String korisnickoIme) {
        return treneri.stream().filter(t -> t.getKorisnickoIme().equals(korisnickoIme))
                .findFirst().orElse(null);
    }

    public Klijent pronadjiKlijentaPoKorisnickomImenu(String korisnickoIme) {
        return klijenti.stream().filter(k -> k.getKorisnickoIme().equals(korisnickoIme))
                .findFirst().orElse(null);
    }

    public Chat pronadjiIliKreirajChat(Korisnik u1, Korisnik u2) {
        return chatovi.stream()
                .filter(c -> c.ukljucujeKorisnika(u1) && c.ukljucujeKorisnika(u2))
                .findFirst()
                .orElseGet(() -> {
                    Chat noviChat = new Chat(u1, u2);
                    chatovi.add(noviChat);
                    return noviChat;
                });
    }

    public boolean korisnickoImePostoji(String korisnickoIme) {
        if (admin.getKorisnickoIme().equals(korisnickoIme)) return true;
        if (treneri.stream().anyMatch(t -> t.getKorisnickoIme().equals(korisnickoIme))) return true;
        return klijenti.stream().anyMatch(k -> k.getKorisnickoIme().equals(korisnickoIme));
    }

    public List<Trener> getTreneriSortiraniPoOceni() {
        List<Trener> sorted = new ArrayList<>(treneri);
        sorted.sort((a, b) -> Double.compare(b.getProsecnaOcena(), a.getProsecnaOcena()));
        return sorted;
    }
}
