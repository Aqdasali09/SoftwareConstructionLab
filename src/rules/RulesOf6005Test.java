/* Copyright (c) 2007-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package rules;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * JUnit tests for RulesOf6005.
 */
public class RulesOf6005Test {
    
    /**
     * Tests the mayUseCodeInAssignment method.
     */
    @Test
    public void testMayUseCodeInAssignment() {
        assertFalse("Expected false: un-cited publicly-available code",
                RulesOf6005.mayUseCodeInAssignment(false, true, false, false, false));
        assertTrue("Expected true: self-written required code",
                RulesOf6005.mayUseCodeInAssignment(true, false, true, true, true));
    }
    /**
     * Tests when code is available to others, cited, but written as course work.
     */
    @Test
    public void testCourseWorkCodeNotAllowed() {
        assertFalse("Expected false: even if cited and public, coursework cannot be reused",
                RulesOf6005.mayUseCodeInAssignment(false, true, true, true, false));
    }

    /**
     * Tests when code is available to others, cited, and not coursework.
     */
    @Test
    public void testPublicNonCourseworkCodeAllowed() {
        assertTrue("Expected true: publicly-available, cited, non-coursework code allowed",
                RulesOf6005.mayUseCodeInAssignment(false, true, false, true, false));
    }

}
