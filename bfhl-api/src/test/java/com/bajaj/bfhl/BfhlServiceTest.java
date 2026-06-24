package com.bajaj.bfhl;

import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;
import com.bajaj.bfhl.service.BfhlServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BfhlServiceTest {

    private BfhlServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new BfhlServiceImpl();
    }

    // ── Example A ────────────────────────────────────────────────────────────
    @Test
    @DisplayName("Example A: mixed numbers, alphabets, special chars")
    void testExampleA() {
        BfhlRequest req = new BfhlRequest(Arrays.asList("a", "1", "334", "4", "R", "$"));
        BfhlResponse res = service.processData(req);

        assertTrue(res.isSuccess());
        assertEquals(List.of("1"),         res.getOddNumbers());
        assertEquals(List.of("334", "4"),  res.getEvenNumbers());
        assertEquals(List.of("A", "R"),    res.getAlphabets());
        assertEquals(List.of("$"),         res.getSpecialCharacters());
        assertEquals("339",                res.getSum());
        assertEquals("Ra",                 res.getConcatString());
    }

    // ── Example B ────────────────────────────────────────────────────────────
    @Test
    @DisplayName("Example B: larger mixed dataset")
    void testExampleB() {
        BfhlRequest req = new BfhlRequest(
                Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));
        BfhlResponse res = service.processData(req);

        assertTrue(res.isSuccess());
        assertEquals(List.of("5"),             res.getOddNumbers());
        assertEquals(List.of("2", "4", "92"),  res.getEvenNumbers());
        assertEquals(List.of("A", "Y", "B"),   res.getAlphabets());
        assertEquals(List.of("&", "-", "*"),   res.getSpecialCharacters());
        assertEquals("103",                    res.getSum());
        assertEquals("ByA",                    res.getConcatString());
    }

    // ── Example C ────────────────────────────────────────────────────────────
    @Test
    @DisplayName("Example C: only multi-char alphabets")
    void testExampleC() {
        BfhlRequest req = new BfhlRequest(Arrays.asList("A", "ABCD", "DOE"));
        BfhlResponse res = service.processData(req);

        assertTrue(res.isSuccess());
        assertTrue(res.getOddNumbers().isEmpty());
        assertTrue(res.getEvenNumbers().isEmpty());
        assertEquals(List.of("A", "ABCD", "DOE"), res.getAlphabets());
        assertTrue(res.getSpecialCharacters().isEmpty());
        assertEquals("0",        res.getSum());
        assertEquals("EoDdCbAa", res.getConcatString());
    }

    // ── Edge cases ───────────────────────────────────────────────────────────
    @Test
    @DisplayName("Empty data array")
    void testEmptyData() {
        BfhlRequest req = new BfhlRequest(List.of());
        BfhlResponse res = service.processData(req);

        assertTrue(res.isSuccess());
        assertTrue(res.getOddNumbers().isEmpty());
        assertTrue(res.getEvenNumbers().isEmpty());
        assertTrue(res.getAlphabets().isEmpty());
        assertTrue(res.getSpecialCharacters().isEmpty());
        assertEquals("0", res.getSum());
        assertEquals("",  res.getConcatString());
    }

    @Test
    @DisplayName("Only special characters")
    void testOnlySpecialChars() {
        BfhlRequest req = new BfhlRequest(Arrays.asList("@", "#", "!"));
        BfhlResponse res = service.processData(req);

        assertEquals(List.of("@", "#", "!"), res.getSpecialCharacters());
        assertTrue(res.getAlphabets().isEmpty());
        assertEquals("0", res.getSum());
        assertEquals("",  res.getConcatString());
    }

    @Test
    @DisplayName("Zero is classified as even")
    void testZeroIsEven() {
        BfhlRequest req = new BfhlRequest(List.of("0"));
        BfhlResponse res = service.processData(req);

        assertEquals(List.of("0"), res.getEvenNumbers());
        assertTrue(res.getOddNumbers().isEmpty());
        assertEquals("0", res.getSum());
    }

    @Test
    @DisplayName("Numbers returned as strings in response")
    void testNumbersAsStrings() {
        BfhlRequest req = new BfhlRequest(Arrays.asList("7", "12"));
        BfhlResponse res = service.processData(req);

        // Odd
        assertTrue(res.getOddNumbers().contains("7"));
        // Even
        assertTrue(res.getEvenNumbers().contains("12"));
        assertEquals("19", res.getSum());
    }
}
