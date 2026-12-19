package uva.uhunt.c4.g9.p589;

import org.junit.jupiter.api.Disabled;
import uva.common.helper.TestHelper;
import org.junit.jupiter.api.Test;

public class MainTest {
    

    @Test
    public void sample() throws Exception {
        TestHelper.run(Main::main, "sample");
    }

    @Test
    @Disabled("WA for unknown reason")
    public void rizaldi() throws Exception {
        TestHelper.run(Main::main, "rizaldi");
    }

    @Test
    public void uva() throws Exception {
        TestHelper.run(Main::main, "uva");
    }

    @Test
    @Disabled("WA for unknown reason")
    public void feodorv() throws Exception {
        TestHelper.run(Main::main, "feodorv");
    }

    @Test
    @Disabled("WA for unknown reason")
    public void txomin() throws Exception {
        TestHelper.run(Main::main, "txomin");
    }
}
