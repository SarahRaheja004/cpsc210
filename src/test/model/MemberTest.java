package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
//
//public class MemberTest {
//
//    private Member member1;
//    private Member member2;
//
//
//    @BeforeEach
//    void runBefore() {
//        member1 = new Member("Name1", "23232323", true);
//        member2 = new Member("Name2", "89898989", true);
//    }
//
//    @Test
//    void testConstructor() {
//        assertEquals("Name1", member1.getName());
//        assertEquals("23232323", member1.getNumber());
//        assertEquals(true, member1.getValidity());
//    }
//
//    @Test
//    void testGetName() {
//        assertEquals("Name1", member1.getName());
//        assertEquals("Name2", member2.getName());
//    }
//
//    @Test
//    void testGetContact() {
//        assertEquals("23232323", member1.getNumber());
//        assertEquals("89898989", member2.getNumber());
//    }
//
//    @Test
//    void testGetValidity() {
//        assertEquals(true, member1.getValidity());
//        assertEquals(true, member2.getValidity());
//    }
//
//    @Test
//    void testSetName() {
//        member1.setName("Jace");
//        assertEquals("Jace", member1.getName());
//    }
//
//    @Test
//    void testSetContact() {
//        member1.setNumber("66666666");
//        assertEquals("66666666", member1.getNumber());
//    }
//
//    @Test
//    void testSetValidity() {
//        member1.setValidity(false);
//        assertEquals(false, member1.getValidity());
//    }
//
//
//}

class MemberTest {

    private Member member1;
    private Member member2;

    @BeforeEach
    void runBefore() {
        member1 = new Member("Name1", "23232323", true);
        member2 = new Member("Name2", "89898989", true);
    }

    @Test
    void testConstructor() {
        assertEquals("Name1", member1.getName());
        assertEquals("23232323", member1.getNumber());
        assertTrue(member1.getValidity());
    }

    @Test
    void testSetName() {
        member1.setName("Jace");
        assertEquals("Jace", member1.getName());
    }

    @Test
    void testSetNumber() {
        member1.setNumber("66666666");
        assertEquals("66666666", member1.getNumber());
    }

    @Test
    void testSetValidity() {
        member1.setValidity(false);
        assertFalse(member1.getValidity());
    }
}