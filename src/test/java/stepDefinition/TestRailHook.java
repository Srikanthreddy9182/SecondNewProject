package stepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import utils.TestRailUtil;

import java.util.Collection;

public class TestRailHook {

    private static final int RUN_ID = 35; // Replace with your TestRail Run ID

    @After
    public void afterScenario(Scenario scenario) {
        int statusId = scenario.isFailed() ? 5 : 1;
        Collection<String> tags = scenario.getSourceTagNames();

        System.out.println("Scenario finished: " + scenario.getName());
        System.out.println("Status: " + (scenario.isFailed() ? "FAILED" : "PASSED"));
        System.out.println("Tags: " + tags);

        for (String tag : tags) {
            if (tag.startsWith("@C")) {
                int caseId = Integer.parseInt(tag.replace("@C", ""));
                try {
                    TestRailUtil.sendResult(RUN_ID, caseId, statusId);
                } catch (AssertionError e) {
                    System.err.println("TestRail API returned non-200 response for case " + caseId);
                    e.printStackTrace();
                } catch (Exception e) {
                    System.err.println("Failed to send result to TestRail for case " + caseId);
                    e.printStackTrace();
                }
            }
        }
    }
}
