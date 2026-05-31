package highlighting.regex;

import highlighting.core.HighlightRegion;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RegexHighlighterTest {

    @Test
    void shouldHighlightKeywords() {

        RegexHighlighter highlighter = new RegexHighlighter();

        List<HighlightRegion> regions =
            highlighter.computeRegions("public class Test");

        assertFalse(regions.isEmpty());
    }

    @Test
    void shouldHighlightStrings() {

        RegexHighlighter highlighter = new RegexHighlighter();

        List<HighlightRegion> regions =
            highlighter.computeRegions("\"hello\"");

        assertEquals(1, regions.size());
    }

    @Test
    void shouldHighlightLineComments() {

        RegexHighlighter highlighter = new RegexHighlighter();

        List<HighlightRegion> regions =
            highlighter.computeRegions("// comment");

        assertEquals(1, regions.size());
    }

    @Test
    void shouldResolveOverlappingRegions() {

        RegexHighlighter highlighter = new RegexHighlighter();

        List<HighlightRegion> regions =
            highlighter.computeRegions("// public");

        assertEquals(1, regions.size());
    }

    @Test
    void shouldHandleEmptyInput() {

        RegexHighlighter highlighter = new RegexHighlighter();

        List<HighlightRegion> regions =
            highlighter.computeRegions("");

        assertTrue(regions.isEmpty());
    }
}
