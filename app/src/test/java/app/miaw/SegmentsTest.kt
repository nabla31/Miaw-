package app.miaw
import org.junit.Assert.assertEquals
import org.junit.Test
class SegmentsTest {
 @Test fun coversWholeFile() = assertEquals(listOf(0L..3L, 4L..6L, 7L..9L), planSegments(10, 3))
 @Test fun neverMorePartsThanBytes() = assertEquals(2, planSegments(2, 8).size)
}