# Request for Information (RFI)
**Projekt:** Mobilny Asystent Taktyczny dla graczy Counter-Strike 2 (CS2 autoexec)

## 1. Informacje o zamawiającym i kontekst biznesowy
Zamawiającym jest Sekcja E-sportowa Counter-Strike 2 działająca przy Akademickim Związku Sportowym (AZS) Uniwersytetu Rzeszowskiego. Sekcja zrzesza zawodników reprezentujących uczelnię w rozgrywkach akademickich. W związku z rosnącym poziomem rywalizacji poszukujemy nowoczesnego, lekkiego narzędzia mobilnego wspierającego zawodników podczas treningów oraz turniejów LAN/online. Niniejsze zapytanie ma charakter wyłącznie informacyjny i służy rozpoznaniu dostępnych technologii oraz estymacji nakładów pracy przed przygotowaniem właściwego zapytania ofertowego (RFP).

## 2. Opis problemu i celu
Podczas meczów turniejowych przerwy taktyczne trwają zaledwie 30–60 sekund. W tym czasie zawodnicy muszą szybko zweryfikować rzuty granatów na daną pozycję lub przypomnieć sobie założenia taktyczne. Korzystanie z przeglądarek internetowych na telefonie wymaga stałego dostępu do internetu, ładuje się zbyt wolno i nie pozwala na przechowywanie własnych notatek w jednym spójnym interfejsie. Celem planowanego systemu jest dostarczenie aplikacji mobilnej działającej w trybie offline, opartej na nowoczesnym i czytelnym interfejsie (preferowany standard Material Design 3).

## 3. Wstępny zakres systemu
Planowany system powinien obejmować aplikację mobilną (priorytetowo platforma Android) składającą się z czterech głównych obszarów:
1. Interaktywnej bazy rzutów granatów (Smoke, Flash, Molotov) podzielonej na mapy turniejowe.
2. Modułu własnych notatek taktycznych dla kapitana drużyny (IGL) i zawodników.
3. Katalogu komend konsolowych i bindów z funkcją szybkiego kopiowania.
4. Modułu informującego o najnowszych aktualizacjach gry CS2.

## 4. Pytania do potencjalnych dostawców
1. **Architektura offline-first:** Jakie technologie lokalnego przechowywania danych (np. SQLite/Room, Realm, lokalne pliki JSON) rekomendują Państwo do przechowywania bazy kilkuset rzutów granatów wraz z grafikami instruktażowymi, aby aplikacja uruchamiała się poniżej 1 sekundy bez dostępu do sieci?
2. **Stos technologiczny UI:** Czy rekomendują Państwo podejście natywne (Kotlin + Jetpack Compose z biblioteką Material Design 3) czy framework wieloplatformowy (np. Flutter) biorąc pod uwagę płynność animacji i docelowe wsparcie głównie dla urządzeń z systemem Android?
3. **Optymalizacja rozmiaru aplikacji:** W jaki sposób proponują Państwo kompresję oraz ładowanie obrazów (zrzutów ekranu z pozycjami rzutów), aby rozmiar pliku instalacyjnego APK nie przekroczył 50–80 MB przy zachowaniu pełnej czytelności celownika na ekranie smartfona?
4. **Aktualizacja danych o patchach:** Jakie podejście (np. lekki plik konfiguracyjny pobierany przy wykryciu sieci lub integracja ze Steam News API) będzie najmniej kosztowne w utrzymaniu przy jednoczesnym zachowaniu pełnej funkcjonalności offline?
5. **Doświadczenie wykonawcy:** Czy posiadają Państwo w swoim portfolio realizacje aplikacji mobilnych opartych na wytycznych Material Design 3 lub narzędzi wspierających społeczności graczy / e-sport?
6. **Orientacyjny czas i koszt realizacji:** Jaki jest szacowany czas wytworzenia wersji MVP (Minimum Viable Product) obejmującej opisane 4 moduły oraz jaki jest orientacyjny przedział kosztów (lub nakład roboczogodzin) takiego wdrożenia?
7. **Wsparcie powdrożeniowe:** Jakie warunki gwarancji oraz wsparcia przy dostosowaniu aplikacji do kolejnych wersji systemu Android są Państwo w stanie zapewnić?

## 5. Termin i forma odpowiedzi
Prosimy o przesłanie odpowiedzi w formie dokumentu elektronicznego (PDF lub Markdown) w terminie **14 dni** od daty publikacji niniejszego zapytania na adres mailowy koordynatora sekcji e-sportowej. Dokument nie stanowi oferty handlowej w rozumieniu Kodeksu Cywilnego.