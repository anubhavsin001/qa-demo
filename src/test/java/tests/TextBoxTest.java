package tests;

import base.BaseTest;
import com.opencsv.exceptions.CsvValidationException;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.TextBoxPage;
import utils.CSVUtils;

import java.io.IOException;

public class TextBoxTest extends BaseTest {
    private TextBoxPage textBoxPage;

    @BeforeMethod(alwaysRun = true)
    public void openTextBoxPage() {
        textBoxPage = new TextBoxPage(getDriver());
        textBoxPage.open();
    }

    @DataProvider(name = "textBoxData")
    public Object[][] textBoxData() throws IOException, CsvValidationException {
        return CSVUtils.readCSV("testdata.csv");
    }

    @Test(dataProvider = "textBoxData", description = "Submitted text-box data matches every CSV input row.")
    public void submittedDataMatchesInput(String fullName, String email,
                                          String currentAddress, String permanentAddress) {
        textBoxPage.submitForm(fullName, email, currentAddress, permanentAddress);

        Assert.assertEquals(textBoxPage.getSubmittedName(), "Name:" + fullName);
        Assert.assertEquals(textBoxPage.getSubmittedEmail(), "Email:" + email);
        Assert.assertEquals(textBoxPage.getSubmittedCurrentAddress(), "Current Address :" + currentAddress);
        Assert.assertEquals(textBoxPage.getSubmittedPermanentAddress(), "Permananet Address :" + permanentAddress);
    }
}
