package lastdictionarystring;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LastStringTests {

    @Test
    public void testExamples() {
        LastString ls = new LastString();
        assertEquals("ddccccbba", ls.lastDictionaryString("ab5bcc*ccdd"));
        assertEquals("zfedc", ls.lastDictionaryString("cd2ez-f"));
        assertEquals("wroig", ls.lastDictionaryString("Rg^w4io"));
    }
}
