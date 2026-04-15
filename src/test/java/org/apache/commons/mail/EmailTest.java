package org.apache.commons.mail;

import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class EmailTest {
	private static final String[] TEST_EMAILS = {"ab@bc.com", "a.b@c.org", "abcdefghijklmnopqrst@abcedfghijklmnopqrst.com.bd"};
	private static final String[] TEST_EMAIL_NULL = null;
	private static final String	  TEST_EMAIL_EMPTY = "";
	
	// private String[] testValidChars = {" ", "a","A","\uc5ec","0123456789","012345678901234567890", "\n"};
	private EmailConcrete email;
	@Before
	public void setUpEmailTest() throws Exception{
		email = new EmailConcrete();
	}
	@After
	public void tearDownEmailTest() throws Exception {
	
	}
	@Test
	public void testAddBCC() throws Exception{
		email.addBcc(TEST_EMAILS);
		assertEquals(3, email.getBccAddresses().size());
	//	email.addBcc();
	//	assertEquals(0, email.getBccAddresses().size());
	}
	@Test(expected = EmailException.class)
	public void testAddBCCNull() throws Exception {
	    email.addBcc(TEST_EMAIL_NULL);
	}

	@Test(expected = EmailException.class)
	public void testAddBCCEmpty() throws Exception {
	    email.addBcc(TEST_EMAIL_EMPTY);
	}
}
