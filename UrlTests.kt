package dev.nova.browser

import org.junit.Assert.assertEquals
import org.junit.Test

class UrlTests {
    @Test fun domainGetsHttps() {
        assertEquals("https://example.com", normalizeInput("example.com"))
    }
    @Test fun textBecomesSearch() {
        assertEquals("https://duckduckgo.com/?q=hello+world", normalizeInput("hello world"))
    }
    @Test fun explicitSchemeIsPreserved() {
        assertEquals("http://example.com", normalizeInput("http://example.com"))
    }
}
