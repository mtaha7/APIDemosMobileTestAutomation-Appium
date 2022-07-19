package com.fawry.corp.automation.dataModels;

public class MainDataModel {

	private String testCaseTitle;
	private String testScope;
	private String expectedMessage;
	private String testType;
	private String flag;
	private String userName;
	private String password;
	private String corpCode;

	public String getCorpCode() {
		return corpCode;
	}

	public void setCorpCode(String corpCode) {
		this.corpCode = corpCode;
	}

	public String getTestScope() {
		return testScope;
	}

	public void setTestScope(String testScope) {
		this.testScope = testScope;
	}

	public String getTestType() {
		return testType;
	}

	public void setTestType(String testType) {
		this.testType = testType;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}


	public String getTestCaseTitle() {
		return testCaseTitle;
	}

	public void setTestCaseTitle(String testCaseTitle) {
		this.testCaseTitle = testCaseTitle;
	}

	public String getExpectedMessage() {
		return expectedMessage;
	}
	public void setExpectedMessage(String expectedMessage) {

		this.expectedMessage = expectedMessage;
		}
}
