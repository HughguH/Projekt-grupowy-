# KARTA PRACY
## Pierwsze kroki z GitHubem – praca zespołowa nad własnym projektem

**Data:** ..................................................................

**Nazwa zespołu:** ....................................................

**Nazwa / temat własnego projektu:** .......................................

**Członkowie zespołu:**

1. ........................................................................
2. ........................................................................
3. ........................................................................

**Adres repozytorium GitHub:** ............................................

---

# 1. Cel ćwiczenia

Celem zajęć jest poznanie podstawowych możliwości platformy GitHub oraz przećwiczenie współpracy nad projektem informatycznym realizowanym przez Wasz zespół. Każdy zespół pracuje nad własnym projektem.

Podczas zajęć:
- utworzycie wspólne repozytorium projektu;
- zaprosicie pozostałych członków zespołu do współpracy;
- przygotujecie strukturę plików projektu;
- wykonacie pierwsze zmiany i zapiszcie je jako commity;
- utworzycie niezależne gałęzie pracy (branches);
- przygotujecie Pull Requesty;
- sprawdzicie zmiany wprowadzone przez pozostałych członków zespołu;
- połączycie zmiany z główną gałęzią projektu (`main`).

**Ważne:** Wszystkie zadania wykonujecie bezpośrednio w przeglądarce internetowej. Nie musicie instalować Gita ani edytora programistycznego.

Strona platformy: https://github.com/

# 2. Podział ról w zespole

Zespół może liczyć 2 lub 3 osoby. Podzielcie pracę zgodnie z poniższą propozycją. W zespole dwuosobowym część obowiązków zostaje połączona, ale każdy student musi wykonać własny commit, pracować na własnej gałęzi i uczestniczyć w przeglądzie zmian.

| Wariant zespołu | Członek zespołu | Zakres odpowiedzialności |
|-----------------|-----------------|--------------------------|
| 2 osoby | Osoba 1 – koordynator i dokumentalista | Utworzenie repozytorium, zaproszenie współpracownika, README.md, opis projektu i nadzorowanie połączenia zmian |
| 2 osoby | Osoba 2 – programista i tester | Struktura 'src', przykładowy plik programu oraz przypadki testowe |
| 3 osoby | Osoba 1 – koordynator | Utworzenie repozytorium, zaproszenia, README.md i nadzorowanie połączenia zmian |
| 3 osoby | Osoba 2 – programista | Struktura `src` i przykładowy plik programu |
| 3 osoby | Osoba 3 – analityk/tester | Dokumentacja projektu i przypadki testowe |

Każdy członek zespołu musi samodzielnie wykonać przynajmniej jeden commit oraz utworzyć własną gałąź. Liczba gałęzi i Pull Requestów ma odpowiadać liczbie osób w zespole.

# 3. Zadanie 1. Utworzenie repozytorium (15 minut)

Repozytorium (Repository) to miejsce, w którym przechowywane są pliki projektu oraz historia wprowadzanych zmian.

### Krok 1.1. Zaloguj się do GitHuba

1. Otwórz stronę https://github.com/.
2. Zaloguj się na swoje konto.
3. Jeżeli nie masz konta, załóż je, korzystając z opcji Sign up.

### Krok 1.2. Utwórz repozytorium

Zadanie wykonuje lider zespołu.

1. Kliknij przycisk `+` w prawym górnym rogu strony.
2. Wybierz `New repository`.
3. Wprowadź następujące dane:

| Pole | Wartość |
|------|---------|
| Repository name | krótka-nazwa-wasze-projektu (np. projekt-biblioteka) |
| Description | Pierwszy projekt zespołowy na GitHubie |
| Visibility | Private |
| Initialize with README | Zaznacz |

4. Kliknij `Create repository`.

**Uwaga:** Każdy zespół powinien mieć własne repozytorium. Jeśli nazwa jest już zajęta w obrębie konta lidera, dodajcie numer zespołu.

### Krok 1.3. Zaproś pozostałych członków zespołu

1. Przejdź do zakładki `Settings`.
2. Wybierz `Collaborators` lub `Collaborators and teams` (nazwa może zależeć od widoku).
3. Kliknij `Add people`.
4. Wyszukaj użytkownika GitHub pierwszego współpracownika.
5. Wyślij zaproszenie.
6. Powtórz czynność dla drugiego współpracownika.

Pozostali członkowie zespołu muszą zaakceptować zaproszenia.

**Sprawdźcie:** Czy wszyscy członkowie Waszego zespołu (2 lub 3 osoby) mają dostęp do repozytorium?

# 4. Zadanie 2. Przygotowanie struktury projektu (15 minut)

Wykorzystajcie temat projektu, który Wasz zespół rzeczywiście realizuje na zajęciach lub w ramach pracy projektowej. Nie musicie tworzyć aplikacji Task Manager. W repozytorium umieśćcie na początek prostą strukturę dokumentacji, kodu i testów. Dostosujcie nazwy plików i ich zawartość do własnego projektu.

Przykładowa struktura (możecie ją rozszerzyć):

    nazwa-wasze-projektu/
    |
    |-- README.md
    |
    |-- dokumentacja/
    |   |-- opis_projektu.md
    |   |-- funkcjonalnosci.md
    |
    |-- src/
    |   |-- main.py
    |
    |-- testy/
        |-- przypadki_testowe.md

Pliki będą tworzone w kolejnych zadaniach.

### Krok 2.1. Uzupełnij README.md

Lider zespołu:

1. Otwórz plik `README.md`.
2. Kliknij ikonę ołówka (Edit this file).
3. Zastąp lub uzupełnij jego zawartość następującym tekstem:

    # [Nazwa Waszego projektu]

    ## Opis projektu
    [W 2–3 zdaniach opiszcie, jaki problem rozwiązuje projekt i dla kogo jest przeznaczony.]

    ## Główne funkcjonalności
    - [Funkcjonalność 1]
    - [Funkcjonalność 2]
    - [Funkcjonalność 3]

    ## Zespół
    - [Imię i nazwisko] – [rola]
    - [Imię i nazwisko] – [rola]
    - [Jeśli dotyczy: imię i nazwisko] – [rola]

4. Kliknij `Commit changes`.
5. W polu opisu commita wpisz:

    Uzupełnienie pliku README

6. Zatwierdź zmianę przyciskiem `Commit changes`.

**Pytanie:** Co oznacza commit?


# 5. Zadanie 3. Tworzenie własnych gałęzi (15 minut)

### Czym jest branch?

Branch (gałąź) umożliwia niezależną pracę nad projektem bez bezpośredniego zmieniania głównej wersji projektu.

Główna gałąź repozytorium nazywa się zazwyczaj `main`.

Każdy członek zespołu będzie pracował na własnej gałęzi. Wybierzcie nazwę zgodnie z wariantem zespołu z tabeli powyżej.

### Krok 3.1. Ustalcie nazwy gałęzi

| Członek zespołu | Nazwa gałęzi – zespół 2-osobowy | Nazwa gałęzi – zespół 3-osobowy |
|-----------------|---------------------------------|---------------------------------|
| Osoba 1         | `feature-dokumentacja`          | `feature-dokumentacja` |
| Osoba 2         | `feature-program-testy`         | `feature-program` |
| Osoba 3         | ----------------         -----— | `feature-testy` |

### Krok 3.2. Utwórz swoją gałąź

Każdy członek zespołu wykonuje poniższe czynności:

1. Otwórz główną stronę repozytorium.
2. Kliknij listę wyboru gałęzi, na której widnieje `main`.
3. Wpisz nazwę swojej gałęzi, np. `feature-dokumentacja`.
4. Wybierz opcję `Create branch: [nazwa-twojej-galezi] from main`, np. `Create branch: feature-dokumentacja from main`.

**Ważne:** Wszystkie gałęzie tworzymy na podstawie aktualnej gałęzi `main`.

5. Sprawdź, czy aktywna jest Twoja nowa gałąź.

W zespole 2-osobowym utwórzcie dwie gałęzie robocze, a w zespole 3-osobowym – trzy. Nie twórzcie gałęzi `feature-testy`, jeśli pracujecie w zespole dwuosobowym.

Wykonaj analogiczne czynności dla pozostałych członków zespołu.

### Krok 3.3. Sprawdź gałęzie

Wróć do listy gałęzi repozytorium.

Czy widzisz odpowiednią liczbę gałęzi?

- W zespole 2-osobowym: `main`, `feature-dokumentacja`, `feature-program-testy`.
- W zespole 3-osobowym: `main`, `feature-dokumentacja`, `feature-program`, `feature-testy`.

# 6. Zadanie 4. Wprowadzenie zmian i wykonywanie commitów (25 minut)

Każdy członek zespołu wykonuje zadanie przypisane do swojej roli. Wariant dwuosobowy: Osoba 1 wykonuje część dokumentacyjną, a Osoba 2 przygotowuje kod i przypadki testowe. Wariant trzyosobowy: każda osoba realizuje osobny zakres.

## Osoba 1 – koordynator i dokumentalista

Pracujesz na gałęzi `feature-dokumentacja`.

1. Przejdź do swojej gałęzi.
2. Kliknij `Add file`, a następnie `Create new file`.
3. W polu nazwy pliku wpisz:

   `dokumentacja/opis_projektu.md`

4. Wprowadź treść:

    # Opis projektu

    [Nazwa projektu] to [krótki opis rozwiązania].

    Projekt jest przeznaczony dla [grupa użytkowników] i ma na celu [cel projektu].

    Najważniejsze funkcjonalności to: [wymień 2–3 funkcjonalności].

5. Kliknij `Commit changes`.
6. Wpisz opis commita:

   `Dodanie opisu własnego projektu`

7. Zatwierdź zmianę.

## Osoba 2 – programista (w zespole 3-osobowym) lub programista i tester (w zespole 2-osobowym)

Pracujesz na gałęzi `feature-program` w zespole 3-osobowym albo `feature-program-testy` w zespole 2-osobowym.

1. Przejdź do swojej gałęzi.
2. Kliknij `Add file` → `Create new file`.
3. W polu nazwy pliku wpisz:

   `src/main.py`

4. Wprowadź następujący kod:

    # Przykładowy punkt startowy programu.
    # Zmień nazwę aplikacji i komunikaty tak, aby pasowały
    # do projektu realizowanego przez Wasz zespół.

    def pokaz_menu():
        print("[NAZWA WASZEGO PROJEKTU]")
        print("1. [Pierwsza funkcjonalność]")
        print("2. [Druga funkcjonalność]")
        print("3. Zakończ")

    def main():
        pokaz_menu()

    if __name__ == "__main__":
        main()

5. Kliknij `Commit changes`.
6. Wpisz opis commita:

   `Dodanie pliku startowego własnego projektu`

7. Zatwierdź zmianę.

## Osoba 3 – analityk/tester (tylko w zespole 3-osobowym)

Pracujesz na gałęzi `feature-testy`.

W zespole 2-osobowym tę część wykonuje Osoba 2 na gałęzi `feature-program-testy`. Utwórz plik `testy/przypadki_testowe.md` na tej samej gałęzi, na której przygotowujesz plik programu.

1. Przejdź do swojej gałęzi.
2. Kliknij `Add file` → `Create new file`.
3. W polu nazwy pliku wpisz:

   `testy/przypadki_testowe.md`

4. Wprowadź treść:

    # Przypadki testowe – [nazwa projektu]

    ## Test 1 – [nazwa funkcjonalności]
    Cel: [co sprawdzamy?]
    Dane wejściowe: [jakie dane wprowadzamy?]
    Oczekiwany wynik: [jaki rezultat powinien wystąpić?]

    ## Test 2 – [nazwa funkcjonalności]
    Cel: [co sprawdzamy?]
    Dane wejściowe: [jakie dane wprowadzamy?]
    Oczekiwany wynik: [jaki rezultat powinien wystąpić?]

    ## Test 3 – sytuacja błędna lub nietypowa
    Cel: sprawdzenie reakcji aplikacji na niepoprawne lub nietypowe dane.
    Dane wejściowe: [przykładowe dane]
    Oczekiwany wynik: [oczekiwana reakcja aplikacji].

5. Kliknij `Commit changes`.
6. Wpisz opis commita:

   `Dodanie przypadków testowych do własnego projektu`

7. Zatwierdź zmianę.

**Ważne:** Każda osoba zapisuje zmiany na swojej gałęzi, a nie na `main`.

# 7. Zadanie 5. Przygotowanie Pull Request (20 minut)

### Czym jest Pull Request?

Pull Request (PR) to propozycja wprowadzenia zmian z jednej gałęzi do drugiej.

W naszym ćwiczeniu chcemy połączyć każdą gałąź roboczą z główną gałęzią `main`.

### Krok 5.1. Utwórz Pull Request

Każdy członek zespołu (w zespole 2-osobowym powstaną dwa PR-y, a w 3-osobowym trzy PR-y):

1. Otwiera repozytorium.
2. Przechodzi do zakładki `Pull requests`.
3. Kliknie `New pull request`.
4. Wybiera:
   - `base`: main
   - `compare`: swoją gałąź, np. feature-dokumentacja.
5. Sprawdza, czy GitHub pokazuje właściwe zmiany.
6. Kliknie `Create pull request`.
7. Wprowadza tytuł:

   `Dodanie opisu własnego projektu`

   (pozostali dostosowują tytuł do swoich zmian).

8. W opisie krótko informuje, co zostało wykonane.
9. Kliknie `Create pull request`.

### Krok 5.2. Przegląd zmian przez innego członka zespołu

Nie zatwierdzaj samodzielnie wszystkich swoich zmian.

Ustalcie następujący podział:

| Wariant          | Podział przeglądu |
|------------------|-------------------|
| Zespół 2-osobowy | Osoba 1 sprawdza PR Osoby 2, a Osoba 2 sprawdza PR Osoby 1. |
| Zespół 3-osobowy | Osoba 1 sprawdza PR Osoby 2, Osoba 2 sprawdza PR Osoby 3, a Osoba 3 sprawdza PR Osoby 1. |

Osoba sprawdzająca:

1. Otwiera Pull Request kolegi lub koleżanki.
2. Przechodzi do zakładki `Files changed`.
3. Przegląda dodane pliki i ich zawartość.
4. Sprawdza, czy zmiany odpowiadają opisowi.
5. Dodaje komentarz, jeżeli zauważy błąd lub ma sugestię.

W ramach tego ćwiczenia wystarczy zwykły komentarz lub informacja zwrotna. Jeśli repozytorium i uprawnienia pozwalają na zatwierdzanie recenzji, można również skorzystać z `Review changes` → `Approve`.

# 8. Zadanie 6. Połączenie zmian z main (15 minut)

Po sprawdzeniu zmian należy połączyć je z główną gałęzią projektu.

### Krok 6.1. Wykonaj Merge

Koordynator zespołu:

1. Otwiera pierwszy Pull Request.
2. Sprawdza, czy nie ma konfliktów.
3. Kliknie `Merge pull request`.
4. Potwierdza operację przyciskiem `Confirm merge`.

Powtórzcie czynności dla wszystkich pozostałych Pull Requestów – dwóch w zespole 3-osobowym lub jednego w zespole 2-osobowym.

Jeżeli pojawi się komunikat `Able to merge`, oznacza to, że GitHub nie wykrywa konfliktu uniemożliwiającego połączenie zmian.

### Krok 6.2. Sprawdź zawartość main

1. Przejdź do zakładki `Code`.
2. Wybierz gałąź `main`.
3. Sprawdź, czy widoczne są wszystkie utworzone pliki.

Oczekiwana struktura:

    nazwa-wasze-projektu/
    |
    |-- README.md
    |
    |-- dokumentacja/
    |   |-- opis_projektu.md
    |
    |-- src/
    |   |-- main.py
    |
    |-- testy/
        |-- przypadki_testowe.md

Jeśli wszystkie pliki znajdują się w `main`, oznacza to, że udało się połączyć pracę całego zespołu – dwóch lub trzech osób.

# 9. Zadanie dodatkowe – zapoznanie się z historią zmian (10 minut)

Przejdźcie do zakładki `Commits` w repozytorium.

Odpowiedzcie na pytania:

1. Ile commitów wykonaliście w ramach ćwiczenia i kto je utworzył?
2. Kto wykonał pierwszy commit?
3. Jakie informacje można znaleźć przy każdym commicie?
4. Czy można sprawdzić, jakie dokładnie zmiany zostały wprowadzone w danym commicie?

Sprawdźcie również zakładkę `Pull requests`. Zobaczcie, które zgłoszenia zostały połączone (Merged).

# 10. Podsumowanie – pytania kontrolne

Odpowiedzcie wspólnie na poniższe pytania.

**1. Czym różni się Git od GitHuba?**

............................................................................

............................................................................

**2. Do czego służy repozytorium?**

............................................................................

............................................................................

**3. Co oznacza commit?**

............................................................................

............................................................................

**4. Dlaczego warto pracować na osobnych branchach?**

............................................................................

............................................................................

**5. Jaką funkcję pełni Pull Request?**

............................................................................

............................................................................

**6. Co oznacza operacja Merge?**

............................................................................

............................................................................

**7. Czy można sprawdzić, kto i kiedy zmodyfikował plik?**

............................................................................

............................................................................

# 11. Checklista – warunki zaliczenia ćwiczenia

Zespół sprawdza, czy wykonał wszystkie wymagane czynności.

- [ ] Utworzyliśmy repozytorium na GitHubie.
- [ ] Dodaliśmy wszystkich pozostałych członków zespołu (jedną osobę w zespole 2-osobowym lub dwie osoby w 3-osobowym).
- [ ] Wszyscy członkowie mają dostęp do repozytorium.
- [ ] Uzupełniliśmy plik README.md.
- [ ] Utworzyliśmy po jednej niezależnej gałęzi roboczej dla każdego członka zespołu.
- [ ] Każdy członek zespołu wykonał przynajmniej jeden commit.
- [ ] Każdy członek utworzył lub współtworzył plik zgodnie z przydzielonym zadaniem.
- [ ] Utworzyliśmy po jednym Pull Request na osobę (2 lub 3 PR-y).
- [ ] Każdy członek sprawdził zmiany innej osoby.
- [ ] Połączyliśmy wszystkie gałęzie robocze z `main`.
- [ ] Sprawdziliśmy końcową zawartość repozytorium.

**Końcowy adres repozytorium:**

............................................................................

**Czy wszystkie zadania zostały wykonane?**

TAK / NIE

---

