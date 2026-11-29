# Analiza Struktury Klas – CS2 autoexec

## 1. Analiza tekstu i selekcja kandydatów na klasy

### Pojęcia zaakceptowane jako klasy:
1. **`Mapa`** – reprezentuje mapę turniejową CS2 (np. Mirage, Inferno) wraz z jej statusem w puli aktywnej.
2. **`RzutGranatu`** – reprezentuje pojedynczy lineup granatu przypisany do konkretnej mapy (typ, strona, technika rzutu).
3. **`KrokInstrukcji`** – pojedynczy etap wykonania rzutu granatu (np. pozycja stania, punkt celowania) zawierający opis i obrazek. Nie istnieje samodzielnie bez rzutu.
4. **`NotatkaTaktyczna`** – własna notatka utworzona przez gracza (IGL), opcjonalnie powiązana z wybraną mapą.
5. **`KomendaKonsolowa`** – pojedyncza komenda lub bind CS2 wraz z kategorią i opisem działania.
6. **`AktualizacjaGry`** – wpis opisujący oficjalny patch CS2 wraz ze statusem przeczytania przez gracza.
7. **`WpisBazy`** *(klasa abstrakcyjna)* – uogólnienie wspólnych cech elementów przechowywanych w lokalnym repozytorium (identyfikator, data modyfikacji), po której dziedziczą `NotatkaTaktyczna` oraz `AktualizacjaGry`.
8. **`MenedzerSchowka`** – klasa serwisowa/adapter pośrednicząca w przekazywaniu sformatowanych komend do systemowego schowka Android.

### Pojęcia odrzucone wraz z uzasadnieniem:
* **System / Aplikacja** – pojęcie zbyt ogólne, reprezentuje całość oprogramowania, a nie byt dziedzinowy.
* **Gracz / Moderator** – to aktorzy zewnętrzni wobec systemu (role użytkowników); w aplikacji offline bez logowania nie ma potrzeby przechowywania kont użytkowników jako klas.
* **Steam News API / Schowek Android** – zewnętrzne systemy/mechanizmy (aktorzy wspierający).
* **Tytuł, Treść, Data, Strona (T/CT), Typ granatu** – są jedynie atrybutami klas lub typami wyliczeniowymi (`enum`), a nie samodzielnymi klasami.
* **Filtr / Lista wyników** – elementy warstwy prezentacji (UI) lub kryteria zapytań, a nie byty dziedziny.

## 2. Diagram klas (UML)
![Diagram klas](diagram-klas.png)

## 3. Opis relacji na diagramie klas

| Klasa źródłowa | Relacja | Klasa docelowa | Krotność | Uzasadnienie wyboru relacji |
| :--- | :--- | :--- | :---: | :--- |
| `Mapa` | **Agregacja** (`o--`) | `RzutGranatu` | `1` do `0..*` | Mapa grupuje przypisane do niej rzuty granatów, ale usunięcie widoku/grupy mapy lub przeniesienie rzutu do archiwum nie niszczy samej definicji rzutu. |
| `RzutGranatu` | **Kompozycja** (`*--`) | `KrokInstrukcji` | `1` do `1..*` | Każdy rzut składa się z 1 lub więcej kroków (pozycja, celowanie). Krok instrukcji nie ma sensu ani bytu w systemie bez konkretnego rzutu granatu, do którego należy. |
| `Mapa` | **Asocjacja** (`-->`) | `NotatkaTaktyczna` | `0..1` do `0..*` | Notatka taktyczna może być przypisana do jednej konkretnej mapy, ale może też być notatką ogólną (`0..1`). Jedna mapa może mieć wiele notatek. |
| `WpisBazy` | **Uogólnienie** (`<\|--`) | `NotatkaTaktyczna`, `AktualizacjaGry` | dziedziczenie | Zarówno notatka, jak i wpis o aktualizacji gry są rekordami posiadającymi unikalne ID oraz datę modyfikacji. |
| `KomendaKonsolowa` | **Zależność** (`..>`) | `MenedzerSchowka` | użycie | Komenda nie przechowuje stałej referencji do schowka – obiekt `MenedzerSchowka` jest wykorzystywany wyłącznie podczas kopiowania. |

## 4. Diagram pakietów (UML)
![Diagram pakietów](diagram-pakietow.png)