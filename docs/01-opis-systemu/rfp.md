# Request for Proposal (RFP) – Szkic Zapytania Ofertowego
**Projekt:** Wytworzenie i wdrożenie aplikacji mobilnej „CS2 autoexec”

## 1. Streszczenie i cel projektu
Przedmiotem zamówienia jest zaprojektowanie, zaprogramowanie oraz przetestowanie natywnej aplikacji mobilnej **CS2 Tactical Assistant** dla systemu Android, przeznaczonej dla zawodników sekcji e-sportowej Counter-Strike 2. Celem projektu jest dostarczenie niezawodnego narzędzia działającego w trybie offline, umożliwiającego szybki dostęp do bazy rzutów granatów, własnych notatek taktycznych, komend konsolowych oraz informacji o aktualizacjach gry.

## 2. Opis organizacji zamawiającej i interesariuszy
Zamawiającym jest Sekcja E-sportowa AZS Uniwersytetu Rzeszowskiego. Głównymi interesariuszami projektu są: zarząd sekcji (finansujący i odbierający projekt), zawodnicy oraz kapitanowie drużyn CS2 (użytkownicy końcowi) oraz opiekun merytoryczny bazy taktycznej.

## 3. Zakres projektu
* **W zakresie projektu:**
  * Projekt interfejsu użytkownika (UI/UX) zgodny ze specyfikacją Material Design 3 (w tym domyślny motyw ciemny – Dark Theme).
  * Implementacja aplikacji mobilnej dla systemu Android (Kotlin + Jetpack Compose).
  * Implementacja 4 modułów: Baza Granatów, Notatki Taktyczne, Komendy Konsolowe, Aktualizacje CS2.
  * Wypełnienie bazy startowej danymi dla minimum 4 map z aktywnej puli turniejowej (Mirage, Inferno, Nuke, Ancient).
  * Przygotowanie dokumentacji technicznej, instrukcji użytkownika oraz pakietu testów automatycznych.
* **Poza zakresem projektu:**
  * Wersja aplikacji na system Apple iOS.
  * Budowa dedykowanego serwera backendowego w chmurze oraz systemu rejestracji/logowania kont.
  * Publikacja aplikacji w płatnych kanałach dystrybucji oraz obsługa płatności wewnątrz aplikacji.

## 4. Wymagania wstępne i ograniczenia
### Wymagania funkcjonalne (wstępne):
1. **WF-01:** System umożliwia wybór mapy turniejowej z listy aktywnych map CS2.
2. **WF-02:** System umożliwia filtrowanie rzutów granatów na wybranej mapie według typu granatu (Smoke, Flash, Molotov) i strony (T/CT).
3. **WF-03:** System prezentuje instrukcję wykonania rzutu (opis pozycji, celowania oraz obraz podglądowy).
4. **WF-04:** System umożliwia tworzenie, edycję i usuwanie własnych notatek taktycznych przypisanych do map.
5. **WF-05:** System udostępnia kategoryzowaną listę komend konsolowych CS2.
6. **WF-06:** System umożliwia skopiowanie wybranej komendy do schowka systemowego jednym dotknięciem.
7. **WF-07:** System wyświetla listę informacji o aktualizacjach gry CS2 wraz z oznaczeniem nowych wpisów.
8. **WF-08:** System zapisuje wszystkie notatki użytkownika lokalnie w pamięci urządzenia.

### Wymagania niefunkcjonalne:
1. **WNF-01 (Dostępność offline):** 100% głównych funkcji aplikacji musi działać bez aktywnego połączenia z internetem.
2. **WNF-02 (Wydajność):** Czas przejścia od ekranu głównego do szczegółów wybranego rzutu granatu nie może przekraczać 3 kliknięć, a czas ładowania widoku musi być krótszy niż 500 ms.
3. **WNF-03 (Użyteczność):** Interfejs musi stosować komponenty Material Design 3 (m.in. karty nawigacyjne, paski górne, chipy filtrujące) z zachowaniem kontrastu zgodnego z WCAG AA.

### Ograniczenia:
* **Technologiczne:** Minimalna obsługiwana wersja systemu to Android 8.0 (API 26). Brak zależności od płatnych usług chmurowych.
* **Budżetowe i czasowe:** Maksymalny czas realizacji zamówienia wynosi 14 tygodni od podpisania umowy.

## 5. Oczekiwane rezultaty (Deliverables) i harmonogram
* **Kamień milowy 1 (Tydzień 2):** Zatwierdzona specyfikacja wymagań oraz makiety interfejsu (Wireframes M3).
* **Kamień milowy 2 (Tydzień 6):** Prototyp aplikacji zawierający nawigację główną oraz działający moduł Bazy Granatów.
* **Kamień milowy 3 (Tydzień 10):** Wersja Beta zawierająca wszystkie 4 moduły funkcjonalne oraz lokalną bazę danych.
* **Kamień milowy 4 (Tydzień 14):** Wersja produkcyjna (plik APK), kod źródłowy w repozytorium Git, wyniki testów automatycznych oraz dokumentacja techniczna.

## 6. Kryteria oceny ofert
Złożone oferty będą oceniane według następujących kryteriów (suma wag = 100%):

| Kryterium oceny | Waga | Sposób oceny |
| :--- | :---: | :--- |
| **Cena całkowita brutto za realizację zamówienia** | **40%** | Stosunek najniższej ceny oferowanej do ceny badanej oferty. |
| **Koncepcja techniczna i zgodność z Material Design 3** | **30%** | Ocena proponowanej architektury offline-first oraz jakości wstępnych makiet UI. |
| **Doświadczenie zespołu w tworzeniu aplikacji Android** | **20%** | Liczba i jakość zrealizowanych projektów w Kotlin / Jetpack Compose. |
| **Gwarancja i warunki wsparcia powdrożeniowego** | **10%** | Okres bezpłatnego usuwania błędów (minimum 6 miesięcy). |
| **RAZEM** | **100%** | |