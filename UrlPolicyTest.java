package com.zuot.calculator;

import com.zuot.calculator.common.AppConfig;
import com.zuot.calculator.common.UrlPolicy;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * 本地地址规则测试。
 *
 * @author AI-Generated
 */
public class UrlPolicyTest {

    @Test
    public void isInternal_acceptsAssetHost() {
        assertTrue(UrlPolicy.isInternal(AppConfig.ENTRY_URL));
        assertTrue(UrlPolicy.isInternal(AppConfig.PREFIX_INTERNAL + "style.css"));
    }

    @Test
    public void isInternal_rejectsExternalAndEmpty() {
        assertFalse(UrlPolicy.isInternal("https://example.com/index.html"));
        assertFalse(UrlPolicy.isInternal("file:///android_asset/index.html"));
        assertFalse(UrlPolicy.isInternal(""));
        assertFalse(UrlPolicy.isInternal(null));
    }

    @Test
    public void toAssetPath_stripsHostQueryAndFragment() {
        assertEquals("index.html", UrlPolicy.toAssetPath(AppConfig.ENTRY_URL));
        assertEquals("css/app.css", UrlPolicy.toAssetPath(AppConfig.PREFIX_INTERNAL + "css/app.css?v=1#top"));
    }

    @Test
    public void toAssetPath_rejectsExternal() {
        assertNull(UrlPolicy.toAssetPath("https://example.com/index.html"));
    }

    @Test
    public void guessMime_matchesExtension() {
        assertEquals("text/javascript", UrlPolicy.guessMime("app.js"));
        assertEquals("text/css", UrlPolicy.guessMime("app.css"));
        assertEquals("image/png", UrlPolicy.guessMime("logo.png"));
        assertEquals(AppConfig.MIME_HTML, UrlPolicy.guessMime("index.html"));
    }
}
