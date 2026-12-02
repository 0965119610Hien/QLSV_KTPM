package vn.edu.dut.qlsv;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ModularityTests {

    private final ApplicationModules modules = ApplicationModules.of(QlsvApplication.class);

    @Test
    void verifiesModuleBoundaries() {
        modules.verify();
    }
}
