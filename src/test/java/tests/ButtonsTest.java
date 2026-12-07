package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ButtonsPage;

public class ButtonsTest extends BaseTest {
    private ButtonsPage buttonsPage;

    @BeforeMethod(alwaysRun = true)
    public void openButtonsPage() {
        buttonsPage = new ButtonsPage(getDriver());
        buttonsPage.open();
    }

    @Test(description = "Double-clicking the button displays its confirmation message.")
    public void doubleClickDisplaysConfirmation() {
        Assert.assertEquals(buttonsPage.doubleClickButton(), "You have done a double click");
    }

    @Test(description = "Right-clicking the button displays its confirmation message.")
    public void rightClickDisplaysConfirmation() {
        Assert.assertEquals(buttonsPage.rightClickButton(), "You have done a right click");
    }

    @Test(description = "Clicking the dynamic button displays its confirmation message.")
    public void dynamicClickDisplaysConfirmation() {
        Assert.assertEquals(buttonsPage.clickDynamicButton(), "You have done a dynamic click");
    }
}
