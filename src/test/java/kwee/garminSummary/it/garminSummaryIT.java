package kwee.garminSummary.it;

import kwee.testutils.it.AbstractIT;

public class garminSummaryIT extends AbstractIT {
  private String c_MainClass = "kwee.garminSummary.main.Main";
  private String c_MainClassPath = "kwee/garminSummary/main/Main.class";

  @Override
  protected String mainClassName() {
    return c_MainClass;
  }

  @Override
  protected String mainClassPath() {
    return c_MainClassPath;
  }
}
