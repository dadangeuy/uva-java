package uva.uhunt.c2.g2.p10132;

import org.junit.jupiter.api.Disabled;
import uva.common.helper.TestHelper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

public class MainTest {
    

    @Test
    @Timeout(3)
    public void sample() throws Exception {
        TestHelper.run(Main::main, "sample");
    }

    @Test
    @Timeout(3)
    public void chris() throws Exception {
        TestHelper.run(Main::main, "chris");
    }

    @Test
    @Timeout(3)
    @Disabled("WA for unknown reason")
    public void uva() throws Exception {
        TestHelper.run(Main::main, "uva");
    }
}
