# Specyfikacja Wymagań – CS2 autoexec

## 1. Wykaz aktorów
* **Gracz (Aktor główny):** Użytkownik końcowy korzystający z aplikacji do przeglądania granatów, zarządzania własnymi notatkami taktycznymi, kopiowania komend oraz czytania aktualizacji gry.
* **Moderator bazy (Aktor główny / administracyjny):** Osoba odpowiedzialna za aktualizowanie katalogu rzutów granatów, map oraz wpisów o aktualizacjach gry w bazie systemu.
* **Steam News API (Aktor wspierający – system zewnętrzny):** Zewnętrzne źródło danych udostępniające informacje o oficjalnych aktualizacjach gry Counter-Strike 2.
* **Systemowy Schowek Android (Aktor wspierający – system zewnętrzny):** Mechanizm systemu operacyjnego przyjmujący skopiowane z aplikacji komendy konsolowe.

## 2. Wymagania funkcjonalne (FR)

| ID | Typ | Opis | Priorytet | Aktor / źródło | Kryterium akceptacji |
| :--- | :---: | :--- | :---: | :--- | :--- |
| **FR-01** | FR | System umożliwia wybór mapy turniejowej z listy aktywnych map CS2. | Must | Gracz | Po wybraniu kafelka „Granaty” wyświetla się lista minimum 4 map (Mirage, Inferno, Nuke, Ancient) wraz z liczbą dostępnych rzutów. |
| **FR-02** | FR | System umożliwia wyświetlenie listy rzutów granatów przypisanych do wybranej mapy. | Must | Gracz | Po kliknięciu wybranej mapy system wyświetla wszystkie rzuty dla tej mapy zawierające nazwę celu, pozycję startową i typ granatu. |
| **FR-03** | FR | System umożliwia filtrowanie rzutów granatów według typu granatu (Smoke, Flash, Molotov) oraz strony (T / CT). | Should | Gracz | Zaznaczenie filtra (np. „Smoke” + „T”) zawęża wyświetlaną listę wyłącznie do rzutów spełniających wybrane kryteria w czasie poniżej 200 ms. |
| **FR-04** | FR | System prezentuje szczegółową instrukcję wykonania wybranego rzutu granatu. | Must | Gracz | Ekran szczegółów rzutu wyświetla opis słowny, technikę rzutu (np. Jumpthrow) oraz co najmniej dwa obrazy (pozycja stania i punkt celowania). |
| **FR-05** | FR | System umożliwia utworzenie nowej notatki taktycznej przypisanej do mapy. | Must | Gracz | Po wypełnieniu tytułu, treści i wyborze mapy oraz zatwierdzeniu formularza notatka zostaje zapisana i pojawia się na liście notatek. |
| **FR-06** | FR | System umożliwia edycję i usunięcie istniejącej notatki taktycznej. | Should | Gracz | Zmodyfikowana treść notatki nadpisuje poprzednią wersję, a usunięta notatka znika z listy po potwierdzeniu operacji przez użytkownika. |
| **FR-07** | FR | System udostępnia listę komend konsolowych CS2 pogrupowanych tematycznie. | Must | Gracz | Użytkownik widzi komendy podzielone na co najmniej 3 kategorie (Trening, Celownik, HUD/Dźwięk) wraz z krótkim opisem działania każdej komendy. |
| **FR-08** | FR | System umożliwia skopiowanie wybranej komendy konsolowej do schowka urządzenia. | Must | Gracz, Schowek Android | Po kliknięciu przycisku „Kopiuj” treść komendy trafia do schowka systemowego, a aplikacja wyświetla komunikat potwierdzający (Snackbar/Toast). |
| **FR-09** | FR | System wyświetla chronologiczną listę aktualizacji gry CS2 (Patch Notes) z oznaczeniem nieprzeczytanych wpisów. | Should | Gracz, Steam News API | Nowe aktualizacje posiadają wizualny znacznik (Badge), który znika po otwarciu szczegółów danego wpisu przez użytkownika. |
| **FR-10** | FR | System umożliwia dodawanie i aktualizowanie wpisów w bazie granatów oraz aktualizacji gry. | Could | Moderator bazy | Po wprowadzeniu poprawnych danych nowego rzutu lub aktualizacji wpis jest zapisywany i natychmiast widoczny w katalogu dla gracza. |

## 3. Wymagania niefunkcjonalne (NFR – ISO/IEC 25010)

| ID | Kategoria (ISO 25010) | Opis | Priorytet | Kryterium akceptacji |
| :--- | :--- | :--- | :---: | :--- |
| **NFR-01** | Niezawodność (Dostępność) | Aplikacja zapewnia pełny dostęp do zapisanych map, granatów, notatek i komend bez połączenia z internetem (tryb offline-first). | Must | Po włączeniu trybu samolotowego 100% funkcji przeglądania bazy, kopiowania komend i edycji notatek działa bez błędów. |
| **NFR-02** | Wydajność | Czas od uruchomienia ekranu głównego do wyświetlenia instrukcji wybranego rzutu granatu nie przekracza 3 kliknięć, a czas ładowania widoku jest krótszy niż 300 ms. | Must | Pomiar czasu renderowania widoku szczegółów rzutu na urządzeniu testowym (Android API 26+) wykazuje wartość poniżej 300 ms. |
| **NFR-03** | Użyteczność | Interfejs użytkownika jest zgodny ze specyfikacją Material Design 3 i obsługuje ciemny motyw (Dark Theme) z zachowaniem minimalnego kontrastu tekstu 4.5:1. | Must | Audyt dostępności (Accessibility Scanner) potwierdza brak błędów kontrastu oraz poprawne rozmiary obszarów dotykowych (min. 48x48 dp). |
| **NFR-04** | Przenośność | Aplikacja działa poprawnie na urządzeniach z systemem Android w wersji 8.0 (API 26) lub nowszej na ekranach o przekątnej od 5,5" do 6,8". | Should | Brak uciętych tekstów i nakładających się komponentów podczas testów na emulatorach o rozdzielczościach 720p oraz 1080p. |
| **NFR-05** | Utrzymywalność | Kod źródłowy aplikacji jest podzielony na niezależne warstwy (UI, Domain, Data), a baza danych pozwala na dodanie nowej mapy bez modyfikacji logiki ekranów. | Should | Dodanie nowej mapy i przypisanych do niej rzutów w źródle danych automatycznie generuje nowy kafelek w interfejsie bez zmian w kodzie widoku. |

## 4. Diagram przypadków użycia (UML)
![Diagram przypadków użycia](przypadki-uzycia.png)