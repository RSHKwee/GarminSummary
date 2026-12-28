package kwee.garminSummary.gui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JLabel;
import javax.swing.JProgressBar;

// static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import kwee.garminSummary.gui.GUILayoutTest.CurrentCsvColumns;
import kwee.library.CsvFileComparator;
import kwee.library.FileUtils;
import kwee.library.TxtBestand;
import kwee.logger.MyLogger;

public class SummaryTest {
  private static final Logger LOGGER = MyLogger.getLogger();

  private String c_GPXFile = "362.gpx";
  private String c_ExpFile = "sum_gen.csv";
  private String c_GenFile = "sum_gen.csv";

  private JProgressBar m_pbarTracks = new JProgressBar();
  private JLabel m_Progresslabel = new JLabel();
  private JProgressBar m_pbarSegments = new JProgressBar();
  private File m_GPXFile;
  private Summary m_Summary = new Summary();
  private ArrayList<String> m_Regels = new ArrayList<String>();
  private String m_Directory = "";

  private String m_DirGen = "Summary";
  private String m_ExpFile = "";
  private String m_DirExp = "Summary_Exp";

  @BeforeEach
  protected void setUp() throws Exception {
    m_GPXFile = FileUtils.GetResourceFile(c_GPXFile);
    m_Directory = m_GPXFile.getParent();

    File lfile2 = FileUtils.GetResourceFile(m_DirExp + "/" + c_ExpFile);
    m_ExpFile = lfile2.getAbsolutePath();
  }

  @AfterEach
  protected void tearDown() throws Exception {
  }

  @Test
  public void testSummaryJProgressBarJLabelJProgressBar() {
    Summary v_sum = new Summary(m_pbarTracks, m_Progresslabel, m_pbarSegments);
    assertNotNull(v_sum);
  }

  @Test
  public void testSummaryFileJProgressBarJLabelJProgressBar() {
    Summary v_sum = new Summary(m_GPXFile, m_pbarTracks, m_Progresslabel,
        m_pbarSegments);
    assertNotNull(v_sum);
  }

  @Test
  public void testTripsSummaryFile() {
    Summary l_Summary = new Summary(m_GPXFile, m_pbarTracks, m_Progresslabel,
        m_pbarSegments);
    m_Regels = l_Summary.TripsSummary();
    assertEquals(m_Regels.size(), 8);
  }

  @Test
  public void testHeader() {
    String l_header = m_Summary.Header();
    String l_Expected = "Date;Origin;Finish;Longitude(origin);Latitude(origin);Longitude(finish);Latitude(finish);Address origin;Address finish;Distance (km);Duration;Avr speed (km/h)";
    assertTrue(l_header.equalsIgnoreCase(l_Expected));
  }

  @Test
  public void testTripsSummary() {
    Summary l_Summary = new Summary(m_GPXFile, m_pbarTracks, m_Progresslabel,
        m_pbarSegments);
    FileUtils.checkCreateDirectory(m_Directory + "/" + m_DirGen);

    TxtBestand tbest = new TxtBestand(
        m_Directory + "/" + m_DirGen + "/" + c_GenFile, l_Summary.Header());
    m_Regels = l_Summary.TripsSummary();
    tbest.DumpBestand(m_Regels, false);

    boolean bstat = false;
    try {
      //@formatter:off
      bstat = CsvFileComparator.assertFilesEqual(
        Path.of(m_Directory + "/" + m_DirGen + "/" + c_GenFile), 
        Path.of(m_ExpFile),
        CsvFileComparator.Options.builder()
              .ignoreColumns(
                  CurrentCsvColumns.ADDR_ORIGIN, 
                  CurrentCsvColumns.ADDR_FINISH, 
                  CurrentCsvColumns.DATE,
                  CurrentCsvColumns.START_TIME, 
                  CurrentCsvColumns.END_TIME)
              .ignoreCommentLines(true) // default al true
              .build());
        //@formatter:on
    } catch (IOException e) {
      LOGGER.log(Level.WARNING, e.getMessage());
    }
    assertTrue(bstat);
  }

}
