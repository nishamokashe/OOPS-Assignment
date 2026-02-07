package com.encapsulation;

public class User
{
  private String userName;
  
  private String passWord;
  
  public void setPassword(String passWord)
  {
	  this.passWord=passWord;
  }
  
  //getter
  //Security
  public String getUserName()
  {
	  //condition / validation
//	  if(passWord.equals(1212))
//	  {
	   return userName;
//	  }
//	  return "Password not match";
  }
  
  //Setter
  public void setUserName(String userName)
  {
	  if(passWord.equals(1212))
	  {
		  this.userName=userName;
	  }
	  else
	  {
		  this.userName="Password not mathched";
	  }
  }
  
}
