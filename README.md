# FitConnect — Online Personalni Trener

Desktop aplikacija za komunikaciju izmedju klijenata i personalnih trenera. Omogucava kreiranje i pracenje personalizovanih treninga, dvosmerenu komunikaciju i sistem ocenjivanja.


## O Projektu

**FitConnect** je Java desktop aplikacija razvijena kao projektni zadatak za kurs **Specifikacija Softverskih Sistema** na Fakultetu Tehničkih Nauka.

Aplikacija omogucava korisnicima da:
- Pronadju i kontaktiraju personalnog trenera
- Kreiraju i prate personalizovane planove treninga
- Ocenjuju treninge, vezbe i trenere
- Komuniciraju putem integrisanog chat sistema
- Upravljaju opremom za vezbanje (admin)

### Akademski Kontekst
- **Kurs:** Specifikacija Softverskih Sistema
- **Institucija:** Fakultet Tehničkih Nauka
- **Skolska Godina:** 2025/2026
- **Tip Projekta:** Java desktop aplikacija (JavaFX)


## Screenshots

![Login](screenshots/login.png)
![Registracija](screenshots/registracija.png)
![Admin Panel](screenshots/admin.png)
![Trener Panel](screenshots/trener.png)
![Klijent Panel](screenshots/klijent.png)


## Funkcionalnosti

### Administrator
- Registracija novih trenera
- CRUD operacije nad spravama za vezbanje
- CRUD operacije nad rekvizitima
- Generisanje finansijskih izvestaja (mesecni, kvartalni, godisnji)
- Pregled liste trenera sortirane po prosecnoj oceni

### Trener
- Prijava i odjava sa sistema
- Prihvatanje i odbijanje zahteva klijenata
- Kreiranje i upravljanje katalogom vezbi (naziv, napomena, video link, sprava / rekvizit)
- Kreiranje personalizovanih treninga za klijente
- Pregled ocena i komentara
- Chat sa klijentima

### Klijent
- Samostalna registracija
- Pregled i filtriranje trenera po oceni
- Slanje zahteva treneru
- Pregled dodeljenih treninga sa detaljima
- Oznacavanje treninga kao odradjenog
- Ocenjivanje treninga, pojedinacnih vezbi i trenera (1–5, opcioni komentar)
- Chat sa trenerom


## Tehnologije

![Java](https://img.shields.io/badge/Java-17_LTS-orange)
![JavaFX](https://img.shields.io/badge/JavaFX-21.0.2-blue)
![Maven](https://img.shields.io/badge/Maven-3.8+-red)

### Desktop
- **Java 17 LTS** — osnovni programski jezik
- **JavaFX 21** — graficki korisnicki interfejs
- **CSS** — stilizacija komponenti

### Build & Zavisnosti
- **Maven** — upravljanje zavisnostima i pokretanje aplikacije

### Skladistenje
- **In-Memory (ArrayList)** — podaci se cuvaju u memoriji tokom rada aplikacije


## Struktura Projekta

```
trener-app/
├── pom.xml
├── README.md
├── screenshots/
└── src/
    └── main/
        ├── java/
        │   ├── module-info.java
        │   └── com/trener/
        │       ├── MainApp.java
        │       ├── model/
        │       │   ├── enums/
        │       │   │   ├── Pol.java
        │       │   │   ├── Status.java
        │       │   │   └── TipVezbanja.java
        │       │   ├── Korisnik.java
        │       │   ├── Admin.java
        │       │   ├── Trener.java
        │       │   ├── Klijent.java
        │       │   ├── Zahtev.java
        │       │   ├── Trening.java
        │       │   ├── StavkaTreninga.java
        │       │   ├── Vezba.java
        │       │   ├── Ocena.java
        │       │   ├── Chat.java
        │       │   ├── Poruka.java
        │       │   ├── Sprava.java
        │       │   ├── Rekvizit.java
        │       │   └── Izvestaj.java
        │       ├── repository/
        │       │   └── DataStore.java
        │       ├── service/
        │       │   ├── KorisnikService.java
        │       │   ├── ZahtevService.java
        │       │   ├── TreningService.java
        │       │   ├── OcenaService.java
        │       │   ├── AdminService.java
        │       │   └── ChatService.java
        │       └── view/
        │           ├── ViewUtils.java
        │           ├── LoginView.java
        │           ├── admin/
        │           │   └── AdminDashboard.java
        │           ├── trener/
        │           │   └── TrenerDashboard.java
        │           └── klijent/
        │               └── KlijentDashboard.java
        └── resources/
            └── styles.css
```


## Pokretanje

### Preduslovi
- Java 17 LTS — preporuceno: [Eclipse Temurin](https://adoptium.net)
- IntelliJ IDEA Community Edition (preporuceno) ili Maven 3.8+

### Korak po Korak

1. **Preuzmi i raspakuj projekat:**
   ```
   Raspakuj ZIP arhivu u zeljeni folder
   ```

2. **Otvori projekat u IntelliJ IDEA:**
   ```
   File -> Open -> izaberi folder "trener-app"
   ```

3. **Pokreni aplikaciju:**
   ```
   Maven panel (desna strana) -> Plugins -> javafx -> javafx:run
   ```

   **Alternativno (terminal):**
   ```bash
   cd trener-app
   mvn javafx:run
   ```

> **Napomena:** Aplikaciju ne pokretati direktno klikom na dugme Run pored `MainApp.java` jer JavaFX moduli nece biti ucitani i aplikacija nece raditi.


## Demo Nalozi

| Uloga         | Korisnicko ime   | Lozinka    |
|---------------|------------------|------------|
| Administrator | `admin`          | `admin123` |
| Trener        | `marko.trener`   | `lozinka1` |
| Trener        | `ana.trener`     | `lozinka2` |
| Trener        | `stefan.trener`  | `lozinka5` |
| Klijent       | `petar.klijent`  | `lozinka3` |
| Klijent       | `milica.klijent` | `lozinka4` |
| Klijent       | `nikola.klijent` | `lozinka6` |
| Klijent       | `jovana.klijent` | `lozinka7` |


## Arhitektura

Projekat koristi slojevitu arhitekturu (Layered Architecture) kombinovanu sa MVC patrenonom.

```
View (JavaFX ekrani)
        |
Service (poslovna logika i validacija)
        |
Repository (DataStore — Singleton, in-memory)
        |
Model (domenski entiteti i enumeracije)
```

Primenjeni dizajn paternji:
- **Singleton** — `DataStore` postoji kao jedna instanca tokom celog zivotnog veka aplikacije
- **MVC** — Model je potpuno odvojen od prikaza
- **Service Layer** — View klase ne pristupaju repozitorijumu direktno


## Autor

- GitHub: [@dj-popovic](https://github.com/dj-popovic)
- Email: dj.popovic5503@gmail.com
- LinkedIn: [Đorđe Popović](https://www.linkedin.com/in/djordje-popovic-dev/)


## Licenca

Ovaj projekat je kreiran u akademske svrhe za kurs Specifikacija Softverskih Sistema na Fakultetu Tehnickih Nauka.

*Poslednje azuriranje: April 2026*
