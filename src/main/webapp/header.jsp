<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
    
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252" />
<title>Pet Shop</title>
<link rel="stylesheet" type="text/css" href="css/style.css" />
</head>
<body>
<div id="wrap">

       <div class="header">
       		<div class="logo"><a href="index.html"><img src="images/logo.gif" alt="" title="" border="0" /></a></div>            
        <div id="menu">
            <ul>                                                                       
            <li><a href="index.ma">home</a></li>
            <li><a href="about.ma">about us</a></li>
            <li><a href="pets.ma">pets</a></li>
            <li><a href="specials.ma">specials pets </a></li>
            
         
           
             <c:if test="${ empty sessionScope.userid }">
            	<li><a href="myaccount.ma">my accout</a></li>
	            <li><a href="register.ma">register</a></li>
            </c:if>
 	
          
            
          
            
           
            
            <li><a href="contact.ma">contact</a></li>
            
            	 <c:if test="${ !empty sessionScope.userid }">
            	 	              <li><a href="cart.ma?userid=${sessionScope.userid }">prices</a></li>    
            	 
            	  <li> <a href="logout.ma">logout</a>
            	   </c:if>
           
            </ul>
        </div>     
            
            
       </div> 
       
       