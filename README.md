# Proiect POO – Clinică stomatologică

Proiect Java (Maven + Lombok + JPA/EclipseLink + PostgreSQL) pentru disciplina Programare Orientată Obiect, FEAA UAIC, anul 3, sem. 1.

Sistemul modelează activitatea unei clinici stomatologice: pacienți (adulți și minori), medici pe specializări, tratamente, programări și facturi.

## Clase
- `Specializare`, `Medic`, `Tratament`
- `Pacient` → `PacientAdult` (CNP), `PacientMinor` (reprezentant legal); fiecare își suprascrie `getDateFacturare()`, folosit polimorfic pe factură
- `Programare` – pacient, medic, tratamente efectuate; calculează valoarea totală
- `Factura` – total, achitată/neachitată, datele de facturare ale pacientului
- Repository-uri (JPA): `IRepositoryPacienti` / `RepositoryPacienti`, `IRepositoryProgramari` / `RepositoryProgramari`, `IRepositoryMedici` / `RepositoryMedici`, `IRepositoryTratamente` / `RepositoryTratamente`
- Teste pe pașii din laboratorul 7:
  - `TestGenerareSchemaSQL` – creează tabelele în baza de date
  - `TestPersistentaClinica` – salvează și citește direct cu `EntityManager`
  - `TestRepositoryClinica` – operații CRUD (create, read, update, delete) prin repository-uri
  - `TestValidareClinica` – încearcă să salveze date greșite și afișează regulile încălcate

## Persistență (JPA)
- Toate clasele sunt entități (`@Entity`, `@Id`); relații `@ManyToOne` (Medic → Specializare, Tratament → Specializare, Programare → Pacient/Medic), `@ManyToMany` (Programare ↔ Tratament), `@OneToOne` (Factura → Programare)
- `Pacient` → `PacientAdult` / `PacientMinor` se salvează într-o singură tabelă `pacient` (coloana `dtype` arată tipul)
- Reguli de validare (Jakarta Validation): id-uri pozitive, telefon `07xxxxxxxx`, CNP de 13 cifre, email valid, ora `HH:mm`, plus `@AssertTrue` pe vârstă (adult ≥ 18, minor < 18)
- Configurarea conexiunii: `src/main/resources/META-INF/persistence.xml` (unitatea `ClinicaJPA`)
- `Main` – scenariul clinicii (programări, facturi, raport), fără bază de date

## Rulare
Java 21, Maven, PostgreSQL. Din IntelliJ: rulează `Main` pentru scenariul clinicii, apoi pe rând `TestGenerareSchemaSQL`, `TestPersistentaClinica`, `TestRepositoryClinica` și `TestValidareClinica` pentru partea de bază de date.

---

# Ghid de instalare pas cu pas

Ghidul merge atât pe **Windows**, cât și pe **macOS**. Durează cam 10–15 minute, cel mai mult ține descărcarea programelor.

## Pasul 1 – Instalează IntelliJ IDEA

1. Intră pe https://www.jetbrains.com/idea/download/
2. Alege sistemul tău (Windows / macOS) și descarcă **IntelliJ IDEA**. Varianta gratuită e suficientă.
3. Instalează-l ca pe orice program (pe Windows: Next → Next → Install; pe Mac: tragi aplicația în Applications).
4. Deschide IntelliJ. La primul start poți sări peste toate întrebările (Skip / Next).

> Nu trebuie să instalezi Java separat: IntelliJ îl descarcă singur la Pasul 3.

## Pasul 2 – Descarcă proiectul

**Varianta A – direct din IntelliJ (recomandat):**
1. Pe ecranul de start apasă **Clone Repository** (sau din meniu: **File → New → Project from Version Control**).
2. La **URL** lipește:
   ```
   https://github.com/xRichi/proiect-poo-clinica-stomatologica.git
   ```
3. Alege unde să-l salveze și apasă **Clone**.
4. Dacă îți spune că Git nu e instalat, apasă **Download and Install** și apoi încearcă din nou.
5. La întrebarea „Trust project?” apasă **Trust Project**.

**Varianta B – fără Git, cu ZIP:**
1. Pe pagina proiectului de pe GitHub apasă butonul verde **Code → Download ZIP**.
2. Dezarhivează ZIP-ul (click dreapta → Extract All pe Windows; dublu-click pe Mac).
3. În IntelliJ: **File → Open** și alege folderul dezarhivat (cel care conține `pom.xml`). Apasă **Trust Project**.

## Pasul 3 – Setează Java (JDK 21)

1. Apasă **Ctrl + Alt + Shift + S** (Windows) sau **⌘ ;** (Mac) – se deschide **Project Structure**.
2. În stânga alege **Project**.
3. La **SDK**:
   - dacă apare deja un JDK 21, alege-l;
   - dacă nu, alege **Download JDK…** → Version **21** → Vendor oricare (ex. *Microsoft OpenJDK* sau *Eclipse Temurin*) → **Download**.
4. La **Language level** alege **21**.
5. Apasă **OK**.

## Pasul 4 – Încarcă dependențele (Lombok)

1. În dreapta sus apare o iconiță mică cu **„m”** sau un mesaj **Load Maven Changes** – apasă pe ea.
   Dacă nu apare: în bara din dreapta deschide fereastra **Maven** și apasă butonul de **Reload** (săgețile în cerc).
2. Așteaptă să termine bara de progres de jos.
3. Dacă apare mesajul **„Lombok requires enabled annotation processing”**, apasă **Enable annotation processing**.

## Pasul 5 – Pornește PostgreSQL

Proiectul salvează datele într-o bază PostgreSQL locală: `localhost:5432`, baza `postgres`, utilizator `postgres`, parola `postgrespass`.

- **Mac:** instalează [Postgres.app](https://postgresapp.com), apasă **Initialize**, apoi dublu-click pe baza `postgres` și rulează:
  ```sql
  ALTER ROLE postgres WITH PASSWORD 'postgrespass';
  ```
- **Windows:** instalează PostgreSQL de pe https://www.postgresql.org/download/windows/ și, la instalare, pune parola `postgrespass` pentru utilizatorul `postgres` (port 5432).

Dacă ai deja PostgreSQL cu altă parolă, schimbă valoarea `jakarta.persistence.jdbc.password` din `persistence.xml`. Tabelele se creează automat la fiecare rulare.

## Pasul 6 – Rulează proiectul

1. În stânga, în fereastra **Project**, deschide:
   `src → main → java → org.oop.app → Main`
2. Apasă triunghiul verde ▶ de lângă `public class Main` și alege **Run 'Main.main()'**.
   La fel rulezi și testele `TestGenerareSchemaSQL`, `TestPersistentaClinica`, `TestRepositoryClinica`, `TestValidareClinica` (au nevoie de PostgreSQL pornit, Pasul 5).
3. Jos se deschide consola cu programările, facturile și raportul. Dacă la final scrie **Process finished with exit code 0**, totul a mers.

## Probleme frecvente

| Eroare | Rezolvare |
|---|---|
| `JDK isn't specified for module` | Refă **Pasul 3** (Project Structure → SDK 21). Apoi în **Modules → Dependencies** pune Module SDK pe *Project SDK*. |
| `cannot find symbol` la `getNume()`, `setEmail()` etc. | Lombok nu e activ: refă **Pasul 4**, apoi **Build → Rebuild Project**. Verifică și **Settings → Build, Execution, Deployment → Compiler → Annotation Processors → Enable annotation processing** (bifat). |
| `package lombok does not exist` | Maven nu a descărcat dependențele: fereastra **Maven → Reload**. Ai nevoie de internet. |
| Nu apare triunghiul verde ▶ | Proiectul nu e recunoscut ca Maven: click dreapta pe `pom.xml` → **Add as Maven Project**. |
| `Connection to localhost:5432 refused` | PostgreSQL nu e pornit: refă **Pasul 5** (pe Mac, verifică elefantul din bara de sus). |
| `password authentication failed for user "postgres"` | Parola din `persistence.xml` nu e cea a bazei tale: corecteaz-o sau rulează comanda `ALTER ROLE` de la Pasul 5. |
| `release version 21 not supported` | JDK-ul ales e mai vechi de 21: refă **Pasul 3** cu JDK 21. |
