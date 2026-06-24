package com.bfhl.bfhlapi;

import com.bfhl.bfhlapi.dto.BfhlRequest;
import com.bfhl.bfhlapi.dto.BfhlResponse;
import com.bfhl.bfhlapi.service.BfhlServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class BfhlServiceTest {

    private BfhlServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new BfhlServiceImpl();
    }

    // ----------------------------------------------------------------
    // Example A: ["a", "1", "334", "4", "R", "$"]
    // ----------------------------------------------------------------
    @Test
    void testExampleA() {
        BfhlRequest req = new BfhlRequest();
        req.setData(Arrays.asList("a", "1", "334", "4", "R", "$"));

        BfhlResponse res = service.processData(req);

        assertTrue(res.isSuccess());
        assertEquals(Arrays.asList("1"),        res.getOddNumbers());
        assertEquals(Arrays.asList("334", "4"), res.getEvenNumbers());
        assertEquals(Arrays.asList("A", "R"),   res.getAlphabets());
        assertEquals(Arrays.asList("$"),         res.getSpecialCharacters());
        assertEquals("339",                      res.getSum());
        assertEquals("Ra",                       res.getConcatString());
    }

    // ----------------------------------------------------------------
    // Example B: ["2","a","y","4","&","-","*","5","92","b"]
    // ----------------------------------------------------------------
    @Test
    void testExampleB() {
        BfhlRequest req = new BfhlRequest();
        req.setData(Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));

        BfhlResponse res = service.processData(req);

        assertTrue(res.isSuccess());
        assertEquals(Arrays.asList("5"),         res.getOddNumbers());
        assertEquals(Arrays.asList("2","4","92"),res.getEvenNumbers());
        assertEquals(Arrays.asList("A","Y","B"), res.getAlphabets());
        assertEquals(Arrays.asList("&","-","*"), res.getSpecialCharacters());
        assertEquals("103",                      res.getSum());
        assertEquals("ByA",                      res.getConcatString());
    }

    // ----------------------------------------------------------------
    // Example C: ["A", "ABCD", "DOE"]
    // ----------------------------------------------------------------
    @Test
    void testExampleC() {
        BfhlRequest req = new BfhlRequest();
        req.setData(Arrays.asList("A", "ABCD", "DOE"));

        BfhlResponse res = service.processData(req);

        assertTrue(res.isSuccess());
        assertTrue(res.getOddNumbers().isEmpty());
        assertTrue(res.getEvenNumbers().isEmpty());
        assertTrue(res.getSpecialCharacters().isEmpty());
        assertEquals(Arrays.asList("A","ABCD","DOE"), res.getAlphabets());
        assertEquals("0",          res.getSum());
        assertEquals("EoDdCbAa",   res.getConcatString());
    }

    // ----------------------------------------------------------------
    // Edge: empty data should not throw; controller catches it,
    // but service should still run gracefully if data is empty list
    // ----------------------------------------------------------------
    @Test
    void testOnlyNumbers() {
        BfhlRequest req = new BfhlRequest();
        req.setData(Arrays.asList("3", "6", "9", "12"));

        BfhlResponse res = service.processData(req);

        assertTrue(res.isSuccess());
        assertEquals(Arrays.asList("3","9"),    res.getOddNumbers());
        assertEquals(Arrays.asList("6","12"),   res.getEvenNumbers());
        assertTrue(res.getAlphabets().isEmpty());
        assertTrue(res.getSpecialCharacters().isEmpty());
        assertEquals("30",  res.getSum());
        assertEquals("",    res.getConcatString());
    }

    // ----------------------------------------------------------------
    // Edge: only special characters
    // ----------------------------------------------------------------
    @Test
    void testOnlySpecialChars() {
        BfhlRequest req = new BfhlRequest();
        req.setData(Arrays.asList("@", "#", "!"));

        BfhlResponse res = service.processData(req);

        assertTrue(res.isSuccess());
        assertTrue(res.getOddNumbers().isEmpty());
        assertTrue(res.getEvenNumbers().isEmpty());
        assertTrue(res.getAlphabets().isEmpty());
        assertEquals(Arrays.asList("@","#","!"), res.getSpecialCharacters());
        assertEquals("0", res.getSum());
        assertEquals("",  res.getConcatString());
    }
}
