package MagedAcademy.Resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

    public  static ExtentReports GetreportObject()
    {
        String path=System.getProperty("user.dir")+"//reports/index.html"; //to get current project path
        ExtentSparkReporter spark = new ExtentSparkReporter(path); //expect path to put your report
        spark.config().setReportName("Tgtoga Automation Results"); //name of the report
        spark.config().setDocumentTitle("Tito Test Results"); //title of the report

        //ExtentReports extent = new ExtentReports(); //to create extent report executable
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);//will attach the report to the spark reporter
        extent.setSystemInfo("Tester", "Tito"); //to add system info to the
        extent.setSystemInfo("Environment", "Staging");
        return extent;

    }

}
