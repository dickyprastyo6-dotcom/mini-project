package tests;
import core.BaseTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import page.ResetPasswordPage;



public class ResertPasswordTest extends BaseTest{


    @Test
    public void testEmptyEmail() {
        page.LoginPage loginPage = new page.LoginPage(driver);
        loginPage.clickLinkResetPassword();
        ResetPasswordPage resetPage = new ResetPasswordPage(driver);

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(resetPage.isOnResetPage(), "Tidak berada di halaman reset password");

        resetPage.clickReset();

        softAssert.assertTrue(resetPage.isToastVisible(), "Toast tidak muncul");

        String toastMessage = resetPage.captureToastMessage();
        System.out.println("Isi toast: " + toastMessage);

        softAssert.assertAll();
    }

    @Test
    public void testInvalidEmail() {
        page.LoginPage loginPage = new page.LoginPage(driver);
        loginPage.clickLinkResetPassword();
        ResetPasswordPage resetPage = new ResetPasswordPage(driver);

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(resetPage.isOnResetPage(), "Tidak berada di halaman reset password");

        resetPage.enterEmail("invalid-email");
        resetPage.clickReset();

        softAssert.assertTrue(resetPage.isToastVisible(), "Toast tidak muncul");

        String toastMessage = resetPage.captureToastMessage();
        System.out.println("Isi toast: " + toastMessage);

        softAssert.assertAll();
    }

    @Test
    public void testResetSuccess() {
        page.LoginPage loginPage = new page.LoginPage(driver);
        loginPage.clickLinkResetPassword();
        ResetPasswordPage resetPage = new ResetPasswordPage(driver);

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(resetPage.isOnResetPage(), "Tidak berada di halaman reset password");

        resetPage.enterEmail("work.herupenyu@gmail.com");
        resetPage.clickReset();

        softAssert.assertTrue(resetPage.isToastVisible(), "Toast tidak muncul");

        String toastMessage = resetPage.captureToastMessage();
        System.out.println("Isi toast: " + toastMessage);

        softAssert.assertAll();
    }
}
