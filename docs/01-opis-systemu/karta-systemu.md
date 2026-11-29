# Karta Systemu – CS2 Tactical Assistant

## 1. Podstawowe informacje
* **Nazwa systemu:** CS2 autoexec
* **Zamawiający (założony):** Sekcja E-sportowa Counter-Strike 2 przy Akademickim Związku Sportowym (AZS) Uniwersytetu Rzeszowskiego.
* **Problem:** Zawodnicy i prowadzący grę (IGL – In-Game Leader) podczas rozgrywek turniejowych oraz treningów tracą cenny czas na przeszukiwanie rozproszonych źródeł (przeglądarki, arkusze, wiadomości na Discordzie) w celu przypomnienia sobie rzutów granatów (lineupów), komend konsolowych czy zmian po aktualizacjach gry. Brakuje lekkiego, spójnego narzędzia mobilnego działającego błyskawicznie w trybie offline.
* **Cel systemu:** Stworzenie natywnej aplikacji mobilnej dla systemu Android (zgodnej z Material Design 3), która agreguje w jednym miejscu bazę taktyczną CS2 (lineupy granatów z podziałem na mapy, prywatne notatki taktyczne, bazę komend konsolowych oraz powiadomienia o zmianach w aktualizacjach gry), skracając czas dostępu do kluczowych informacji podczas meczu do kilku sekund.

## 2. Kontekst i interesariusze
System powstaje na potrzeby akademickiej drużyny e-sportowej CS2, w której kluczowa jest szybka komunikacja, powtarzalność zagrywek oraz dostęp do materiałów taktycznych niezależnie od jakości połączenia internetowego na hali turniejowej. Z aplikacji korzystają zarówno szeregowi gracze (szukający konkretnych rzutów i komend treningowych), jak i kapitan drużyny (IGL) zarządzający notatkami taktycznymi oraz moderator dbający o aktualność bazy po łatkach gry.

* **Zarząd Sekcji E-sportowej AZS (Zamawiający):** Oczekuje terminowego dostarczenia stabilnego narzędzia wspierającego przygotowania drużyny do lig akademickich bez kosztów utrzymania drogiej infrastruktury serwerowej.
* **Gracze i IGL drużyny (Użytkownicy końcowi):** Oczekują intuicyjnego interfejsu (Dark Mode, duże kafelki nawigacyjne), działania offline oraz błyskawicznego dostępu do rzutów i notatek w trakcie przerw taktycznych.
* **Administrator / Moderator bazy taktycznej:** Oczekuje łatwej struktury danych umożliwiającej szybką aktualizację lineupów i opisów zmian po publikacji nowego patcha CS2.
* **Zespół wytwórczy (Deweloper):** Oczekuje jasno zdefiniowanego zakresu projektu możliwego do zrealizowania w ramach jednego semestru.

## 3. Aktorzy
1. **Gracz (Aktor główny):** Użytkownik końcowy przeglądający bazę granatów dla wybranych map, kopiujący komendy konsolowe, czytający informacje o aktualizacjach oraz tworzący własne notatki taktyczne.
2. **Moderator bazy (Aktor główny / administracyjny):** Osoba odpowiedzialna za aktualizowanie katalogu rzutów granatów, dodawanie nowych map z puli turniejowej oraz wprowadzanie podsumowań aktualizacji gry.
3. **Zewnętrzne API aktualizacji CS2 / Steam News API (Aktor wspierający):** Zewnętrzny system źródłowy, z którego aplikacja (opcjonalnie przy dostępie do sieci) pobiera informacje o najnowszych oficjalnych aktualizacjach gry.
4. **Systemowy Schowek Android (Aktor wspierający):** Wbudowany mechanizm systemu operacyjnego Android, do którego aplikacja przekazuje skopiowane przez gracza komendy konsolowe.

## 4. Moduły i wykaz funkcjonalności

### Moduł 1: Baza Granatów (Lineupy)
* **F1. Wybór mapy turniejowej:** Przeglądanie listy aktywnych map (np. Mirage, Inferno, Nuke, Ancient) wraz z liczbą dostępnych rzutów.
* **F2. Filtrowanie rzutów granatów:** Zawężanie listy rzutów na wybranej mapie według rodzaju granatu (Smoke, Flashbang, Molotov, HE) oraz strony (T / CT).
* **F3. Podgląd szczegółów rzutu:** Wyświetlanie instrukcji wykonania rzutu (pozycja startowa, punkt celowania, technika rzutu np. Jumpthrow, podgląd graficzny).

### Moduł 2: Notatki Taktyczne (IGL Notes)
* **F4. Tworzenie i edycja notatek:** Dodawanie własnych notatek taktycznych z przypisaniem do konkretnej mapy oraz kategorii (np. Pistol round, Execute A, Default).
* **F5. Przeglądanie i usuwanie notatek:** Wyszukiwanie zapisanych notatek na liście oraz usuwanie nieaktualnych schematów.

### Moduł 3: Komendy Konsolowe i Bindy
* **F6. Katalog komend z podziałem na kategorie:** Przeglądanie gotowych komend i bindów pogrupowanych tematycznie (Trening offline, Celownik, Dźwięk/HUD, Sieć).
* **F7. Kopiowanie komendy jednym kliknięciem:** Przekazanie wybranej komendy lub całego zestawu konfiguracyjnego bezpośrednio do schowka systemowego urządzenia.

### Moduł 4: Aktualizacje Gry (Updates)
* **F8. Przeglądanie listy zmian (Patch Notes):** Wyświetlanie chronologicznej listy aktualizacji CS2 z wyróżnieniem zmian wpływających na balans map, broni i granatów.
* **F9. Oznaczanie nieprzeczytanych aktualizacji:** Sygnalizowanie użytkownikowi nowych wpisów o aktualizacjach od czasu ostatniego uruchomienia aplikacji.

### Moduł 5: Zarządzanie Treścią i Systemem
* **F10. Zarządzanie lokalną bazą danych (CRUD dla Moderatora):** Dodawanie i aktualizacja wpisów w bazie granatów oraz aktualizacji w lokalnym magazynie danych.

## 5. Zakres i ograniczenia
* **W zakresie systemu:** Natywna aplikacja mobilna Android (Kotlin, Jetpack Compose, Material Design 3), lokalna baza danych SQLite/Room działająca w pełni offline, 4 główne moduły funkcjonalne (Granaty, Notatki, Komendy, Aktualizacje), obsługa trybu ciemnego (Dark Theme).
* **Poza zakresem systemu:** Aplikacja na system iOS, własny serwer backendowy w chmurze z kontami użytkowników i logowaniem, automatyczne analizowanie plików demonstracyjnych (`.dem`) z meczów, wbudowany czat głosowy dla drużyny.
* **Ograniczenia:**
  * *Technologiczne:* Docelowa platforma Android (min. API 26), interfejs zgodny ze specyfikacją Material Design 3.
  * *Czasowe i budżetowe:* Realizacja w ramach 1 semestru akademickiego (ok. 14 tygodni), zerowy budżet na płatne API i serwery zewnętrzne.
  * *Prawne:* Wykorzystanie wyłącznie własnych zrzutów ekranu z gry oraz materiałów zgodnych z zasadami Valve Fair Use.