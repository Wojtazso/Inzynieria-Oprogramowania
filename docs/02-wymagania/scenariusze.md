# Scenariusze Przypadków Użycia – CS2 autoexec

## Scenariusz 1: UC2 / UC4 – Wyszukanie i wyświetlenie instrukcji rzutu granatu
| Pole | Treść |
| :--- | :--- |
| **Nazwa** | UC2 / UC4: Przeglądaj rzuty granatów i wyświetl instrukcję rzutu |
| **Aktor główny** | Gracz |
| **Warunki wstępne** | Aplikacja jest uruchomiona, lokalna baza map i granatów jest zainicjalizowana. |
| **Scenariusz główny** | 1. Gracz wybiera na ekranie głównym kafelek „Granaty”.<br>2. System wyświetla listę aktywnych map turniejowych (UC1).<br>3. Gracz wybiera konkretną mapę (np. *Mirage*).<br>4. System pobiera z lokalnej bazy i wyświetla listę rzutów przypisanych do tej mapy (UC2).<br>5. *(Opcjonalnie)* Gracz wybiera filtry „Smoke” oraz „T”, a system zawęża listę wyników (UC3).<br>6. Gracz klika wybrany rzut (np. *Window z T-Spawna*).<br>7. System wyświetla ekran instrukcji rzutu (UC4) zawierający opis, technikę rzutu oraz podgląd pozycji i celowania. |
| **Scenariusze alternatywne** | **5a. Brak wyników dla wybranych filtrów:** System wyświetla komunikat „Brak rzutów spełniających kryteria” oraz przycisk „Wyczyść filtry”, którego kliknięcie przywraca pełną listę dla danej mapy.<br>**3a. Gracz wraca do menu:** Kliknięcie przycisku wstecz w górnym pasku nawigacji cofa gracza do ekranu głównego. |
| **Warunki końcowe** | Gracz ma wyświetlony czytelny ekran instrukcji wybranego rzutu granatu. |
| **Powiązane wymagania** | FR-01, FR-02, FR-03, FR-04, NFR-01, NFR-02 |

## Scenariusz 2: UC5 – Zarządzanie notatkami taktycznymi (Dodanie nowej notatki)
| Pole | Treść |
| :--- | :--- |
| **Nazwa** | UC5: Zarządzaj notatkami taktycznymi (Utworzenie notatki) |
| **Aktor główny** | Gracz |
| **Warunki wstępne** | Aplikacja jest uruchomiona i znajduje się na ekranie głównym. |
| **Scenariusz główny** | 1. Gracz klika kafelek „Notatki” na ekranie głównym.<br>2. System wyświetla listę zapisanych notatek taktycznych.<br>3. Gracz klika przycisk dodawania nowej notatki (Floating Action Button `+`).<br>4. System wyświetla formularz tworzenia notatki (tytuł, wybór mapy, treść taktyki).<br>5. Gracz wpisuje tytuł (np. *Execute A – pistoletówka*), wybiera mapę (*Inferno*), uzupełnia treść i klika „Zapisz”.<br>6. System waliduje dane, zapisuje notatkę w lokalnej bazie danych i wraca do odświeżonej listy notatek. |
| **Scenariusze alternatywne** | **5a. Pusty tytuł lub treść notatki:** System blokuje zapis, podświetla puste pole komunikatem błędu i pozostaje w formularzu.<br>**5b. Gracz anuluje tworzenie notatki:** Po kliknięciu przycisku zamknięcia/wstecz system odrzuca niezapisane dane i wraca do listy notatek bez modyfikacji bazy. |
| **Warunki końcowe** | Nowa notatka taktyczna jest trwale zapisana w pamięci urządzenia i widoczna na liście. |
| **Powiązane wymagania** | FR-05, FR-06, NFR-01, NFR-03 |

## Scenariusz 3: UC6 / UC7 – Przeglądanie i kopiowanie komendy konsolowej
| Pole | Treść |
| :--- | :--- |
| **Nazwa** | UC6 / UC7: Przeglądaj komendy konsolowe i skopiuj do schowka |
| **Aktor główny** | Gracz |
| **Warunki wstępne** | Aplikacja jest uruchomiona, baza komend konsolowych jest dostępna offline. |
| **Scenariusz główny** | 1. Gracz wybiera kafelek „Komendy” na ekranie głównym.<br>2. System wyświetla listę komend pogrupowaną w zakładki/kategorie (Trening, Celownik, HUD/Dźwięk).<br>3. Gracz przełącza kategorię na „Trening” i odnajduje komendę `sv_grenade_trajectory_prac 1`.<br>4. Gracz klika ikonę kopiowania obok wybranej komendy (UC7).<br>5. System przekazuje ciąg znaków komendy do Systemowego Schowka Android.<br>6. System wyświetla na dole ekranu krótki komunikat potwierdzający „Skopiowano komendę do schowka”. |
| **Scenariusze alternatywne** | **4a. Kopiowanie całego zestawu komend treningowych:** Gracz klika przycisk „Kopiuj wszystko” w nagłówku kategorii – system łączy wszystkie komendy z danej sekcji średnikami (`;`) i umieszcza gotowy ciąg w schowku systemowym. |
| **Warunki końcowe** | Wybrana komenda lub zestaw komend znajduje się w schowku systemowym urządzenia i jest gotowy do użycia. |
| **Powiązane wymagania** | FR-07, FR-08, NFR-01, NFR-03 |