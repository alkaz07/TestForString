import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class TestStrManipulation {
    @Test
    public void testGreet1(){
        Assertions.assertEquals("Приветик!", StringManipulation.greet("Елена"));
        Assertions.assertEquals("Приветик!", StringManipulation.greet("Катя"));
        Assertions.assertEquals("Приветик!", StringManipulation.greet("котики"));
    }

    @Test
    public void testGreet2(){
        Assertions.assertEquals("Здарова!", StringManipulation.greet("Игорь"));
    }

    @Test
    public void testJoin1(){
        Assertions.assertEquals("турбонаддув", StringManipulation.join("турбо", "наддув"));
        Assertions.assertEquals("наддувтурбо", StringManipulation.join( "наддув", "турбо"));
    }

    @Test
    public void testJoin2(){
        Assertions.assertEquals("xxx ", StringManipulation.join("xxx", " "));
    }
    @Test
    public void testJoin3(){
        Assertions.assertEquals("yyy", StringManipulation.join("yyy", ""));
    }
    @Test
    public void testJoin4() {
        Assertions.assertEquals("aaa  bbb", StringManipulation.join("aaa ", " bbb"));
    }

    @Test
    public void testFindLongest1(){
        Assertions.assertEquals("xxx", StringManipulation.findLongest(List.of("xxx", "yy", "z")));
    }

    @Test
    public void testFindLongest2(){
        Assertions.assertEquals("zzz", StringManipulation.findLongest(List.of("x", "yy", "zzz")));
    }

    @Test
    public void testFindLongest3(){
        Assertions.assertEquals("xyz", StringManipulation.findLongest(List.of("xyz")));
    }
    @Test
    public void testFindLongest4(){
        Assertions.assertEquals(null, StringManipulation.findLongest(List.of()));
    }
}
