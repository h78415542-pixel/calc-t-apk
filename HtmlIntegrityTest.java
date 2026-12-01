package com.zuot.calculator;

import org.junit.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

import static org.junit.Assert.assertTrue;

/**
 * 内置页面的费率与计算逻辑完整性校验。
 *
 * @author AI-Generated
 */
public class HtmlIntegrityTest {

    private static final String ASSET_PATH = "src/main/assets/index.html";

    @Test
    public void fixedRatesAreUnchanged() throws IOException {
        String html = readHtml();
        assertTrue(html.contains("const COMM_RATE = 0.0001;"));
        assertTrue(html.contains("const MIN_COMM = 5.00;"));
        assertTrue(html.contains("const TRANSFER_RATE = 0.00001;"));
        assertTrue(html.contains("const STAMP_RATE = 0.0005;"));
    }

    @Test
    public void coreFunctionsAreUnchanged() throws IOException {
        String html = readHtml();
        assertTrue(html.contains("function round2(num)"));
        assertTrue(html.contains("function calcBuyFees(amount, market)"));
        assertTrue(html.contains("function calcSellFees(amount, market)"));
        assertTrue(html.contains("function calculate()"));
        assertTrue(html.contains("function selectMarket(market)"));
        assertTrue(html.contains("function resetForm()"));
    }

    @Test
    public void marketRulesAreUnchanged() throws IOException {
        String html = readHtml();
        assertTrue(html.contains("market === 'SH'"));
        assertTrue(html.contains("amount * TRANSFER_RATE"));
        assertTrue(html.contains("amount * STAMP_RATE"));
        assertTrue(html.contains("comm < MIN_COMM"));
    }

    @Test
    public void layoutStructureIsUnchanged() throws IOException {
        String html = readHtml();
        assertTrue(html.contains("<!DOCTYPE html>"));
        assertTrue(html.contains("id=\"resultBox\""));
        assertTrue(html.contains("id=\"finalCostPrice\""));
        assertTrue(html.contains("id=\"tNetProfit\""));
        assertTrue(html.contains("id=\"totalFee\""));
        assertTrue(html.contains("id=\"formulaTip\""));
    }

    private String readHtml() throws IOException {
        return new String(Files.readAllBytes(Paths.get(ASSET_PATH)), StandardCharsets.UTF_8);
    }
}
