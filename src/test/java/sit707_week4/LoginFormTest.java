package sit707_week4;

import org.junit.Assert;
import org.junit.Test;

/**
 * Tests functions in LoginForm.
 * @author Parth Vaghela
 */
public class LoginFormTest 
{

	@Test
	public void testStudentIdentity() {
		String studentId = "225139485";
		System.out.println("testStudentIdentity >> Student ID = " + studentId);

		Assert.assertNotNull("Student ID is null", studentId);
		Assert.assertFalse("Student ID is empty", studentId.trim().isEmpty());
	}

	@Test
	public void testStudentName() {
		String studentName = "Parth Vaghela";
		System.out.println("testStudentName >> Student Name = " + studentName);

		Assert.assertNotNull("Student name is null", studentName);
		Assert.assertFalse("Student name is empty", studentName.trim().isEmpty());
	}
	
	@Test
	public void testFailEmptyUsernameAndEmptyPasswordAndDontCareValCode() {
		LoginStatus status = LoginForm.login(null, null);
		System.out.println("testFailEmptyUsernameAndEmptyPasswordAndDontCareValCode >> " + status);

		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Empty Username", status.getErrorMsg());
	}

	@Test
	public void testFailEmptyUsernameAndWrongPasswordAndDontCareValCode() {
		LoginStatus status = LoginForm.login(null, "xyz");
		System.out.println("testFailEmptyUsernameAndWrongPasswordAndDontCareValCode >> " + status);

		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Empty Username", status.getErrorMsg());
	}

	@Test
	public void testFailEmptyUsernameAndCorrectPasswordAndDontCareValCode() {
		LoginStatus status = LoginForm.login(null, "ahsan_pass");
		System.out.println("testFailEmptyUsernameAndCorrectPasswordAndDontCareValCode >> " + status);

		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Empty Username", status.getErrorMsg());
	}

	@Test
	public void testFailWrongUsernameAndEmptyPasswordAndDontCareValCode() {
		LoginStatus status = LoginForm.login("abc", null);
		System.out.println("testFailWrongUsernameAndEmptyPasswordAndDontCareValCode >> " + status);

		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Empty Password", status.getErrorMsg());
	}

	@Test
	public void testFailWrongUsernameAndWrongPasswordAndDontCareValCode() {
		LoginStatus status = LoginForm.login("abc", "xyz");
		System.out.println("testFailWrongUsernameAndWrongPasswordAndDontCareValCode >> " + status);

		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Credential mismatch", status.getErrorMsg());
	}

	@Test
	public void testFailWrongUsernameAndCorrectPasswordAndDontCareValCode() {
		LoginStatus status = LoginForm.login("abc", "ahsan_pass");
		System.out.println("testFailWrongUsernameAndCorrectPasswordAndDontCareValCode >> " + status);

		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Credential mismatch", status.getErrorMsg());
	}

	@Test
	public void testFailCorrectUsernameAndEmptyPasswordAndDontCareValCode() {
		LoginStatus status = LoginForm.login("ahsan", null);
		System.out.println("testFailCorrectUsernameAndEmptyPasswordAndDontCareValCode >> " + status);

		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Empty Password", status.getErrorMsg());
	}

	@Test
	public void testFailCorrectUsernameAndWrongPasswordAndDontCareValCode() {
		LoginStatus status = LoginForm.login("ahsan", "xyz");
		System.out.println("testFailCorrectUsernameAndWrongPasswordAndDontCareValCode >> " + status);

		Assert.assertFalse(status.isLoginSuccess());
		Assert.assertEquals("Credential mismatch", status.getErrorMsg());
	}

	@Test
	public void testSuccessCorrectUsernameAndCorrectPasswordAndEmptyValidationCode() {
		LoginStatus status = LoginForm.login("ahsan", "ahsan_pass");
		boolean valid = LoginForm.validateCode(null);

		System.out.println("testSuccessCorrectUsernameAndCorrectPasswordAndEmptyValidationCode >> " + status);
		System.out.println("Validation with empty code >> " + valid);

		Assert.assertTrue(status.isLoginSuccess());
		Assert.assertEquals("123456", status.getErrorMsg());
		Assert.assertFalse(valid);
	}

	@Test
	public void testSuccessCorrectUsernameAndCorrectPasswordAndWrongValidationCode() {
		LoginStatus status = LoginForm.login("ahsan", "ahsan_pass");
		boolean valid = LoginForm.validateCode("abcd");

		System.out.println("testSuccessCorrectUsernameAndCorrectPasswordAndWrongValidationCode >> " + status);
		System.out.println("Validation with wrong code >> " + valid);

		Assert.assertTrue(status.isLoginSuccess());
		Assert.assertEquals("123456", status.getErrorMsg());
		Assert.assertFalse(valid);
	}

	@Test
	public void testSuccessCorrectUsernameAndCorrectPasswordAndCorrectValidationCode() {
		LoginStatus status = LoginForm.login("ahsan", "ahsan_pass");
		boolean valid = LoginForm.validateCode("123456");

		System.out.println("testSuccessCorrectUsernameAndCorrectPasswordAndCorrectValidationCode >> " + status);
		System.out.println("Validation with correct code >> " + valid);

		Assert.assertTrue(status.isLoginSuccess());
		Assert.assertEquals("123456", status.getErrorMsg());
		Assert.assertTrue(valid);
	}
}