# Tabela Pokrycia Funkcjonalności przez Klasy – CS2 autoexec

| ID | Funkcjonalność / Przypadek użycia (UC) | Klasy realizujące | Rola klas w realizacji |
| :--- | :--- | :--- | :--- |
| **FR-01** | Wybór mapy turniejowej (`UC1`) | `Mapa` | Dostarcza listę aktywnych map turniejowych oraz zlicza przypisane do nich rzuty (`pobierzLiczbeRzutow()`). |
| **FR-02** | Lista rzutów dla mapy (`UC2`) | `Mapa`, `RzutGranatu` | `Mapa` udostępnia kolekcję powiązanych obiektów `RzutGranatu` zawierających nazwę celu i pozycję startową. |
| **FR-03** | Filtrowanie rzutów po typie i stronie (`UC3`) | `RzutGranatu` | Metoda `dopasujFiltr()` weryfikuje zgodność typu granatu i strony mapy z kryteriami wybranymi przez gracza. |
| **FR-04** | Szczegółowa instrukcja rzutu (`UC4`) | `RzutGranatu`, `KrokInstrukcji` | `RzutGranatu` agreguje uporządkowaną listę kroków (`KrokInstrukcji`) z opisem i ścieżką do obrazu. |
| **FR-05** | Tworzenie nowej notatki taktycznej (`UC5`) | `NotatkaTaktyczna`, `Mapa`, `WpisBazy` | Tworzona jest instancja `NotatkaTaktyczna` dziedzicząca po `WpisBazy` i opcjonalnie powiązana z obiektem `Mapa`. |
| **FR-06** | Edycja i usuwanie notatki taktycznej (`UC5`) | `NotatkaTaktyczna`, `WpisBazy` | Metoda `aktualizujTresc()` modyfikuje pola notatki oraz aktualizuje `dataModyfikacji` z klasy bazowej. |
| **FR-07** | Katalog komend konsolowych (`UC6`) | `KomendaKonsolowa` | Przechowuje składnię, opis oraz przypisanie do kategorii tematycznej (`KategoriaKomendy`). |
| **FR-08** | Kopiowanie komendy do schowka (`UC7`) | `KomendaKonsolowa`, `MenedzerSchowka` | `KomendaKonsolowa` przekazuje swoją składnię poprzez zależność do `MenedzerSchowka.zapiszTekst()`. |
| **FR-09** | Lista aktualizacji CS2 z oznaczeniem nowych (`UC8`) | `AktualizacjaGry`, `WpisBazy` | Przechowuje numer wersji i opis patcha; flaga `czyPrzeczytana` oraz metoda `oznaczJakoPrzeczytana()` obsługują powiadomienia. |
| **FR-10** | Zarządzanie bazą granatów i aktualizacji (`UC9`) | `Mapa`, `RzutGranatu`, `KrokInstrukcji`, `AktualizacjaGry` | Moderator tworzy i modyfikuje obiekty domenowe zapisywane w lokalnej bazie danych. |