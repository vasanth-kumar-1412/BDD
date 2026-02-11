package com.omrbranch.report;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.omrbranch.utility.BaseClass;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class Reporting extends BaseClass {

  public static void generateJVmReport(String josnFile) {
    Configuration configuration = new Configuration(new File(getProjectPath() + "\\target"), "OMR Barnch Project");
    configuration.addClassifications("Browser", "Chrome");
    configuration.addClassifications("Browser Version", "123");
    configuration.addClassifications("OS", "WIN 11");

    List<String> jsonFiles = new ArrayList<>();
    jsonFiles.add(josnFile);
    ReportBuilder builder = new ReportBuilder(jsonFiles, configuration);
    builder.generateReports();
  }

}
