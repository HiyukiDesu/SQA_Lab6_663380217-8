package sqa.main;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LEDT_Test {

    @ParameterizedTest
    @CsvSource({
        // Standard Pack
        "STANDARD,true,true,true,300",
        "STANDARD,true,true,false,350",
        "STANDARD,true,false,true,200",
        "STANDARD,true,false,false,250",
        "STANDARD,false,true,true,200",
        "STANDARD,false,true,false,250",
        "STANDARD,false,false,true,100",
        "STANDARD,false,false,false,150",
        // Premium Pack
        "PREMIUM,true,true,true,500",
        "PREMIUM,true,true,false,550",
        "PREMIUM,true,false,true,400",
        "PREMIUM,true,false,false,450",
        "PREMIUM,false,true,true,400",
        "PREMIUM,false,true,false,450",
        "PREMIUM,false,false,true,300",
        "PREMIUM,false,false,false,350",
        // Family Pack
        "FAMILY,true,true,true,600",
        "FAMILY,true,true,false,650",
        "FAMILY,true,false,true,500",
        "FAMILY,true,false,false,550",
        "FAMILY,false,true,true,500",
        "FAMILY,false,true,false,550",
        "FAMILY,false,false,true,400",
        "FAMILY,false,false,false,450"
    })
    void testPricePerMonth(TVPlan.TVPackage tvPackage, boolean offline, boolean live, boolean discount, double expectedPrice) {
        TVPlan plan = new TVPlan(offline, live, discount);
        double actualPrice = plan.pricePerMonth(tvPackage);
        assertEquals(expectedPrice, actualPrice);
    }
}