import org.junit.Assert.*
import org.junit.Test

/**
 * Szkielety testów automatycznych dla systemu CS2 Autoexec (Spotkanie 5).
 * Zgodne z modelem klas (RzutGranatu, KomendaKonsolowa, MenedzerSchowka)
 * oraz architekturą komponentów (LOGIC, PLAT / IClipboardService).
 */
class Cs2AutoexecTests {

    /**
     * Test jednostkowy (TC-03, FR-03):
     * Izoluje logikę w komponencie LOGIC (Moduł Logiki Taktycznej).
     */
    @Test
    fun dopasujFiltr_dlaZgodnegoTypuIStrony_zwracaTrue() {
        // Arrange
        val rzut = RzutGranatu(
            id = 1L,
            nazwaCelu = "CT Spawn (Mirage)",
            pozycjaStartowa = "A Ramp / Tetris",
            typ = TypGranatu.SMOKE,
            strona = StronaMapy.TERRORIST,
            technikaRzutu = "Jumpthrow"
        )

        // Act
        val wynikPozytywny = rzut.dopasujFiltr(TypGranatu.SMOKE, StronaMapy.TERRORIST)
        val wynikNegatywny = rzut.dopasujFiltr(TypGranatu.MOLOTOV, StronaMapy.COUNTER_TERRORIST)

        // Assert
        assertTrue("Rzut powinien pasować do filtra SMOKE + TERRORIST", wynikPozytywny)
        assertFalse("Rzut nie powinien pasować do filtra MOLOTOV + COUNTER_TERRORIST", wynikNegatywny)
    }

    /**
     * Test integracyjny (TC-09, FR-08):
     * Weryfikuje współpracę klasy KomendaKonsolowa z atrapą komponentu
     * Adapter Systemowy (PLAT) / IClipboardService (bez natywnego Android ClipboardManager).
     */
    @Test
    fun kopiujDoSchowka_zapisujePoprawnaSkladnieKomendy() {
        // Arrange
        val skladnia = "sv_cheats 1; bot_kick; mp_roundtime_defuse 60"
        val komenda = KomendaKonsolowa(
            id = 10L,
            skladnia = skladnia,
            opis = "Konfiguracja serwera treningowego",
            kategoria = KategoriaKomendy.TRENING
        )
        val atrapaSchowka = FakeMenedzerSchowka()

        // Act
        val czySkopiowano = komenda.kopiujDoSchowka(atrapaSchowka)

        // Assert
        assertTrue("Operacja kopiowania powinna zakończyć się sukcesem", czySkopiowano)
        assertEquals("W schowku powinna znaleźć się dokładna składnia komendy", skladnia, atrapaSchowka.ostatniTekst)
    }

    // Prosta atrapa (Fake) do izolowanego testowania integracji ze schowkiem
    private class FakeMenedzerSchowka : MenedzerSchowka(etykieta = "CS2_CMD") {
        var ostatniTekst: String? = null
        override fun zapiszTekst(tekst: String): Boolean {
            ostatniTekst = tekst
            return true
        }
    }
}