import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LangileaTest {

        @Test
        public void testLangileaBaliozkoKasuenak() {
                // PK1
                assertEquals("2500",
                                new LangileaTerminalean(200, 0, "Analista").balioztatuEtaSoldataEzarri());

                // PK2
                assertEquals("2000",
                                new LangileaTerminalean(200, 0, "Programatzailea").balioztatuEtaSoldataEzarri());

                // PK3
                assertEquals("1500",
                                new LangileaTerminalean(200, 0, "Diseinatzailea").balioztatuEtaSoldataEzarri());

                // PK5
                assertEquals("2500",
                                new LangileaTerminalean(200, 10, "Analista").balioztatuEtaSoldataEzarri());

                // PK6
                assertEquals("2000",
                                new LangileaTerminalean(200, 10, "Programatzailea").balioztatuEtaSoldataEzarri());

                // PK7
                assertEquals("1500",
                                new LangileaTerminalean(200, 10, "Diseinatzailea").balioztatuEtaSoldataEzarri());
        }

        @Test
        public void testLanaEzHautatua() {
                // PK4
                assertEquals("Lana ez da zuzena",
                                new LangileaTerminalean(200, 0, "Elige Oficio").balioztatuEtaSoldataEzarri());

                // PK8
                assertEquals("Lana ez da zuzena",
                                new LangileaTerminalean(200, 10, "Elige Oficio").balioztatuEtaSoldataEzarri());
        }

        @Test
        public void testLangileaEzZuzena() {
                // PK9
                assertEquals("Langilea ez da zuzena",
                                new LangileaTerminalean(99, 10, "Analista").balioztatuEtaSoldataEzarri());

                // PK10
                assertEquals("Langilea ez da zuzena",
                                new LangileaTerminalean(1500, 10, "Analista").balioztatuEtaSoldataEzarri());
        }

        @Test
        public void testSailaEzZuzena() {
                // PK12
                assertEquals("Saila ez da zuzena",
                                new LangileaTerminalean(200, 1, "Analista").balioztatuEtaSoldataEzarri());

                // PK13
                assertEquals("Saila ez da zuzena",
                                new LangileaTerminalean(200, 100, "Analista").balioztatuEtaSoldataEzarri());
        }

        @Test
        public void testLanaEzZuzena() {
                // PK14
                assertEquals("Lana ez da zuzena",
                                new LangileaTerminalean(200, 10, "AAA").balioztatuEtaSoldataEzarri());
        }
}
