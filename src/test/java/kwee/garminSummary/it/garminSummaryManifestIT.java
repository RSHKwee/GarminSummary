package kwee.garminSummary.it;

import kwee.testutils.it.AbstractJarManifestIT;

public class garminSummaryManifestIT extends AbstractJarManifestIT {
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
