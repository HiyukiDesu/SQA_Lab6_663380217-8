package sqa.main;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class EEDT_Test {

	@ParameterizedTest
	@CsvSource({
	    // STANDARD
	    "P1, A3, true, 300",
	    "P1, A3, false, 350",
	    "P1, A1, true, 200",
	    "P1, A1, false, 250",
	    "P1, A2, true, 200",
	    "P1, A2, false, 250",
	    "P1, A0, true, 100",
	    "P1, A0, false, 150",

	    // PREMIUM
	    "P2, A3, true, 500",
	    "P2, A3, false, 550",
	    "P2, A1, true, 400",
	    "P2, A1, false, 450",
	    "P2, A2, true, 400",
	    "P2, A2, false, 450",
	    "P2, A0, true, 300",
	    "P2, A0, false, 350",

	    // FAMILY
	    "P3, A3, true, 600",
	    "P3, A3, false, 650",
	    "P3, A1, true, 500",
	    "P3, A1, false, 550",
	    "P3, A2, true, 500",
	    "P3, A2, false, 550",
	    "P3, A0, true, 400",
	    "P3, A0, false, 450"
	})
	void testTVPlanWithCsvSource(String pack, String addon, boolean contract, double expected) {
	    String select_pack = switch (pack) {
	    	case "P2" -> "PREMIUM";
	    	case "P3" -> "FAMILY";
	    	default -> "STANDARD";
	    };
		
		TVPlan.TVPackage tvPackage = TVPlan.TVPackage.valueOf(select_pack);

	    boolean offline = switch (addon) {
	        case "A1", "A3" -> true;
	        default -> false;
	    };
	    boolean live = switch (addon) {
	        case "A2", "A3" -> true;
	        default -> false;
	    };
	    TVPlan plan = new TVPlan(offline, live, contract);
	    double actual = plan.pricePerMonth(tvPackage);
	    assertEquals(expected, actual);
	};
}
