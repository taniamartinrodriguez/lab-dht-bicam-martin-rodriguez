package biciam.app;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Test;

class SimulatedFailureTest {
    @Test
    void testSimulatedFailureForCiEvidence() {
        fail("Fallo simulado intencionalmente para evidenciar la detencion del pipeline CI (Practica 6).");
    }
}
