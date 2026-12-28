# Architektura Komponentów i Diagramy Sekwencji – Autoexec

## 1. Wyodrębnienie komponentów i uzasadnienie podziału (Zadanie 4.1)

Architektura systemu **Autoexec** została podzielona na **4 główne komponenty wewnętrzne** oraz **3 komponenty zewnętrzne/infrastrukturalne**, co realizuje wymagania niefunkcjonalne **NFR-01** (niezawodność offline-first) oraz **NFR-05** (łatwość utrzymania i rozbudowy).

| Komponent | Odpowiedzialność | Interfejsy dostarczane (Provided) | Interfejsy wymagane (Required) | Uzasadnienie podziału |
| :--- | :--- | :--- | :--- | :--- |
| **Aplikacja Mobilna UI (Jetpack Compose M3)** | Renderowanie ekranów w standardzie Material Design 3, obsługa gestów i formularzy użytkownika. | – *(warstwa prezentacji)* | `ITacticalService`, `IClipboardService` | Oddzielenie widoku od logiki pozwala modyfikować układ kafelków M3 bez ingerencji w modele danych i bazę SQLite. |
| **Moduł Logiki Taktycznej (Domain & ViewModels)** | Przetwarzanie reguł biznesowych, filtrowanie granatów, walidacja notatek oraz zarządzanie stanem ekranów. | `ITacticalService` | `IRepository` | Zapewnia testowalność logiki (np. algorytmów filtrowania) niezależnie od biblioteki UI oraz sposobu składowania danych. |
| **Moduł Dostępu do Danych (Repository & Offline Cache)** | Zarządzanie lokalnym zapisem/odczytem danych oraz opcjonalną synchronizacją aktualizacji CS2. | `IRepository` | Połączenie z `SQLite/Room` oraz `Steam News API` | Realizuje wymóg **NFR-01 (offline-first)** – ukrywa przed resztą aplikacji, czy dane pochodzą z lokalnej pamięci, czy z sieci. |
| **Adapter Systemowy (Platform Bridge)** | Izolacja wywołań natywnego API systemu Android (obsługa schowka systemowego). | `IClipboardService` | `Systemowy Schowek Android` | Zamyka zależności od bibliotek systemowych Androida w jednym wymiennym komponencie, ułatwiając testowanie jednostkowe. |

### Komponenty zewnętrzne i infrastrukturalne:
- **Lokalna Baza SQLite / Room:** Trwały magazyn przechowujący mapy, rzuty granatów, kroki instrukcji, komendy oraz notatki taktyczne offline.
- **Steam News API:** Zewnętrzny serwis sieciowy udostępniający oficjalne komunikaty o aktualizacjach gry CS2 (opcjonalne źródło synchronizacji).
- **Systemowy Schowek Android:** Mechanizm systemu operacyjnego przyjmujący skopiowane komendy konsolowe.

## 2. Diagram komponentów (Zadanie 4.2)
![Diagram komponentów](diagram-komponentow.png)

---

## 3. Wybór kluczowych scenariuszy do analizy (Zadanie 4.3)
Do szczegółowej analizy dynamicznej wybrano dwa najbardziej złożone scenariusze systemu:
1. **Wyszukiwanie, filtrowanie i wyświetlenie instrukcji rzutu granatu (`UC2`, `UC3`, `UC4`):** Jest to najważniejsza i najczęściej używana funkcjonalność podczas meczu. Wymaga obsłużenia opcjonalnego filtrowania (`opt`), iteracji po kolekcji obiektów (`loop`) oraz przypadku braku wyników (`alt`).
2. **Utworzenie i zapis nowej notatki taktycznej (`UC5`):** Jest to główny proces zapisu danych przez użytkownika, wymagający walidacji formularza, utworzenia obiektu domenowego oraz obsługi błędu pustych pól (`alt`).

## 4. Diagramy sekwencji (Zadanie 4.4)

### 4.1. Przeglądanie i filtrowanie rzutów granatów
![Diagram sekwencji - Granaty](sekwenacja-granatow.png)

### 4.2. Tworzenie nowej notatki taktycznej
![Diagram sekwencji - Notatki](sekwenacja-notatek.png)

---

## 5. Weryfikacja spójności modelu (Zadanie 4.5)

Poniższa tabela potwierdza, że każdy komunikat na diagramach sekwencji odpowiada konkretnej operacji z diagramu klas (Spotkanie 3) lub interfejsowi z diagramu komponentów.

| Komunikat na diagramie sekwencji | Uczestnik docelowy | Odpowiadająca operacja w diagramie klas / interfejs komponentu | Status |
| :--- | :--- | :--- | :---: |
| `zaladujRzutyDlaMapy(mapaId)` | `Moduł Logiki (ViewModel)` | Interfejs komponentu: `ITacticalService` | Zgodny |
| `pobierzRzuty(mapaId)` | `Repozytorium (Room DB)` | Interfejs komponentu: `IRepository` (relacja `Mapa` → `RzutGranatu`) | Zgodny |
| `dopasujFiltr(SMOKE, TERRORIST)` | `RzutGranatu` | Klasa `RzutGranatu`: `+ dopasujFiltr(typ, strona) : boolean` | Zgodny |
| `pobierzKrokiInstrukcji(rzutId)` | `Repozytorium (Room DB)` | Interfejs komponentu: `IRepository` (kompozycja `RzutGranatu` → `KrokInstrukcji`) | Zgodny |
| `zapiszNotatke(tytul, tresc, mapaId)` | `Moduł Logiki (ViewModel)` | Interfejs komponentu: `ITacticalService` | Zgodny |
| `aktualizujTresc(tytul, tresc)` | `NotatkaTaktyczna` | Klasa `NotatkaTaktyczna`: `+ aktualizujTresc(nowyTytul, nowaTresc) : void` | Zgodny |
| `zapiszWpis(notatka)` | `Repozytorium (Room DB)` | Interfejs komponentu: `IRepository` (dziedziczenie `NotatkaTaktyczna` po `WpisBazy`) | Zgodny |