package com.omrbranch.report;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class Reporting {
	public static void generateJVMReport(String jsonFileReport) {
		// 1.Mention the path of the jvm report where to store

		// File file=new File(getProjectPath()+"\\target");
		File file = new File("" + "\\target");

		// 2.create the object for configuration class
		Configuration configuration = new Configuration(file, "OMR Automation");

		// 3.Pass k,v as Details --browser,os,versions ,sprint
		configuration.addClassifications("OS", "WIND11");
		configuration.addClassifications("Browser", "Chrome");
		configuration.addClassifications("Browser version", "104");
		configuration.addClassifications("Sprint", "34");

		// 4. Create the object for ReportBuilder Class to read res from JSON File
		List<String> jsonFiles = new ArrayList<String>();
		jsonFiles.add(jsonFileReport);
		ReportBuilder builder = new ReportBuilder(jsonFiles, configuration);

		// 5.generate the JVM Report
		builder.generateReports();
	}

}
