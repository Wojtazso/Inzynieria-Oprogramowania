# Procesy biznesowe i projektowanie testów – CS2 Autoexec

## 1. Opis procesu biznesowego
Wybranym procesem biznesowym jest **wyszukiwanie, przeglądanie instrukcji rzutu granatu oraz opcjonalne kopiowanie powiązanej komendy konsolowej** w trybie offline-first. Proces angażuje Gracza oraz cztery komponenty architektury systemu: `UI (Jetpack Compose)`, `LOGIC (Domain & ViewModels)`, `DATA (Repository & DB)` oraz `PLAT (Platform Bridge)`.

![Diagram aktywności – wyszukiwanie rzutu granatu](proces-biznesowy.png)

### Ścieżki przebiegu procesu
1. **Ścieżka podstawowa (P1):** Gracz uruchamia aplikację -> wybiera mapę -> ustawia filtr (np. Smoke + T) -> aplikacja znajduje pasujące rzuty -> Gracz wybiera rzut -> komponent `DATA` równolegle ładuje opis i obrazy kroków instrukcji -> Gracz kopiuje komendę przez `PLAT` -> `UI` wyświetla potwierdzenie.
2. **Ścieżka alternatywna (A1 – brak filtrowania):** Gracz pomija filtrowanie i wybiera rzut z pełnej listy przypisanej do mapy.
3. **Ścieżka alternatywna (A2 – brak wyników):** Po zastosowaniu restrykcyjnego filtra lista wyników jest pusta -> `UI` wyświetla komunikat o braku pasujących rzutów i kończy proces bez ekranu szczegółów.
4. **Ścieżka alternatywna (A3 – bez kopiowania komendy):** Gracz zapoznaje się z instrukcją rzutu i kończy przeglądanie bez kopiowania komendy do schowka.

---

## 2. Techniki projektowania testów (Klasy równoważności i wartości brzegowe)
Zastosowano dla pola **`tytul` w klasie `NotatkaTaktyczna`** (wymaganie `FR-05`, założony limit walidacji: **od 3 do 50 znaków**):

* **Klasa niepoprawna (za krótki):** 0–2 znaki (wartości brzegowe: `0`, `2`).
* **Klasa poprawna:** 3–50 znaków (wartości brzegowe: `3`, `50`).
* **Klasa niepoprawna (za długi):** >50 znaków (wartość brzegowa: `51`).

---

## 3. Tabela przypadków testowych

| ID | Wymaganie | Warunki wstępne | Dane / kroki | Wynik oczekiwany | Poziom |
| :--- | :---: | :--- | :--- | :--- | :---: |
| **TC-01** | FR-01 | Aplikacja uruchomiona (tryb offline) | Kliknięcie kafelka „Granaty” | Wyświetlenie listy min. 4 map (Mirage, Inferno, Nuke, Ancient) z liczbą rzutów | Akceptacyjny |
| **TC-02** | FR-02 | Wyświetlona lista map | Kliknięcie mapy „Mirage” | Wyświetlenie rzutów przypisanych wyłącznie do mapy Mirage (cel, pozycja, typ) | Integracyjny |
| **TC-03** | FR-03 | Wyświetlona lista rzutów dla mapy Mirage | Zastosowanie filtra: `typ = SMOKE`, `strona = TERRORIST` | `dopasujFiltr()` zwraca `true` wyłącznie dla smoke'ów strony T (< 200 ms) | Jednostkowy |
| **TC-04** | FR-03 | Wyświetlona lista rzutów | Zastosowanie filtra nieposiadającego rzutów | Lista pusta, aplikacja wyświetla komunikat o braku wyników | Jednostkowy |
| **TC-05** | FR-04 | Wybrany rzut granatu na liście | Otwarcie szczegółów rzutu | Wyświetlenie opisu, techniki (np. Jumpthrow) oraz min. 2 obrazów `KrokInstrukcji` | Akceptacyjny |
| **TC-06** | FR-05 | Otwarty formularz nowej notatki | `tytul = "Ex"` (2 znaki – wartość brzegowa < 3), treść poprawna | Walidacja odrzuca zapis, wyświetlony komunikat o zbyt krótkim tytule | Jednostkowy |
| **TC-07** | FR-05 | Otwarty formularz nowej notatki | `tytul = "Exe"` (3 znaki – dolna granica poprawna), mapa: Mirage | Notatka zostaje zapisana i pojawia się na liście | Integracyjny |
| **TC-08** | FR-06 | Istniejąca notatka na liście | Edycja treści i zapis, następnie usunięcie z potwierdzeniem | Nowa treść nadpisuje starą; po usunięciu notatka znika z listy | Integracyjny |
| **TC-09** | FR-08 | Wyświetlona lista komend | Kliknięcie „Kopiuj” przy komendzie z kategorii `TRENING` | `MenedzerSchowka.zapiszTekst()` zwraca `true`, wyświetla się Snackbar | Jednostkowy |
| **TC-10** | FR-09 | Lista aktualizacji z 1 nieprzeczytanym wpisem | Otwarcie szczegółów nowej aktualizacji | `czyPrzeczytana` zmienia się na `true`, znacznik (Badge) znika | Jednostkowy |

---

## 4. Macierz pokrycia testów i wymagań

| Wymaganie | Powiązane przypadki testowe | Pokrycie |
| :---: | :--- | :---: |
| FR-01 | TC-01 | ✅ |
| FR-02 | TC-02 | ✅ |
| FR-03 | TC-03, TC-04 | ✅ |
| FR-04 | TC-05 | ✅ |
| FR-05 | TC-06, TC-07 | ✅ |
| FR-06 | TC-08 | ✅ |
| FR-07 | *(weryfikacja manualna listy kategorii)* | Częściowe |
| FR-08 | TC-09 | ✅ |
| FR-09 | TC-10 | ✅ |
| FR-10 | *(poza MVP – priorytet Could)* | Planowane |
| NFR-01 | TC-01 (tryb offline) | ✅ |

---

## 5. Szkielety testów automatycznych (Kotlin / JUnit)
Kod testów znajduje się w pliku `docs/04-testy/szkielety-testow/Cs2AutoexecTests.kt`.