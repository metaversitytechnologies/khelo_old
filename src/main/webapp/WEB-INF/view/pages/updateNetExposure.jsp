<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="s"%> 
 
  <!-- Withdraw -->
  <div class="credit-popUp" id="updatenetexpomaindiv">
    <h4>Update NetExposure</h4> 
    <div class="w-cancel-btn" id="updatenetexpomaincancelbtn"><i class="fa fa-times" aria-hidden="true"></i></div>
    <form action="" id="netexposuref-form" class="mt-4">
    <!-- <div class="client-D-box client-popUp" >
      <div class="clientN-left"><label for="netexposuref-user-id" id="netexposuref-user-id"></label></div>
      <div class="clientN-right">
      <input type="hidden" class="frst-input oldcredithidden" id="oldnetexposurefhidden"  readonly>
        <input type="text" id="oldnetexposuref"  name="oldnetexposuref" class="frst-input">
      </div>
    </div> -->
    <input type='hidden' name = "childidnetexpo" id = "childidnetexpo">
    <div class="client-D-box client-popUp">
      <div class="clientN-left"><label for="ammount">Old NetExposure:</label></div>
      <div class="clientN-right">
        <input type="text" class="frst-input full-input newcredit"  id="oldnetexposuref" disabled>
      </div> 
    </div>
    <div class="client-D-box client-popUp">
      <div class="clientN-left"><label for="ammount">New NetExposure:</label></div>
      <div class="clientN-right">
        <input type="number" min = "0" class="frst-input full-input newcredit" name ="newnetexposuref"  id="newnetexposuref">
      </div> 
    </div>
    
    <div class="client-D-box client-popUp">
      <div class="clientN-left"><label for="m-password">Master Password:</label></div>
      <div class="clientN-right">
        <input type="password" class="frst-input full-input" name="parentpassnetexposuref" id="parentpassnetexposuref">
      </div>
    </div>
    <div class="deposit-btn-box">
      <div class="back-d-btn  deposit-button">
        <i class="fa fa-undo text-white" ></i>
        <input type="button" class="back-d-btn"  value="Back" id="netexposureupbackbutton">
      </div>
      <div class="submit-d-btn deposit-button">
        <input type="button" class="submit-d-btn" value="Submit" onclick="updatenetexposurefun()">
        <i class="fa fa-sign-in text-white"></i>
      </div>
     
    </div>
  </form>
  </div>
  <!-- withdraw end -->
  
  <script>
  
  $(document).ready(function(){
  	
	
	  
  	  	 $("#netexposuref-form").validate({
  			  rules: {
  			    
  				newnetexposuref: {
  			      required: true,
  			      minlength: 3
  			    },parentpassnetexposuref: {
  			      required: true,
  			      minlength: 3
  			    }
  			  },
  			     messages: {
  			    	newnetexposuref: {required:"Please Enter New NetExposure"},
  			    	parentpassnetexposuref: {required: "Please Enter You Password"},
  		          },
  			  errorPlacement: function(label, element) {
  					$('<span class="arrow"></span>').insertBefore(element);
  					$('<span class="error"></span>').insertAfter(element).append(label)
  				}
  			});
  });
  
      
    
  function updatenetexposurefun(){
	
  	var $valid = $("#netexposuref-form").valid();
  	if($valid){
  	  $(".credit-popUp").removeClass("active");
  		var data = {userid:$("#childidnetexpo").val(),newexposure:$("#newnetexposuref").val(),password:$("#parentpassnetexposuref").val()}
  		$(".account-container").append('<div class="loader"></div>')    	
      	$.ajax({
  			type:'POST',
  			url:'<s:url value="api/update-netexpsore"/>',
  			data: JSON.stringify(data),
  			dataType: "json",
  			contentType:"application/json; charset=utf-8",
  			success: function(jsondata, textStatus, xhr) 
  			{
  				 //$("#userListDiv").html('');
  				 $(".credit-popUp").removeClass("active");
  				 showMessage(jsondata.message,jsondata.type,jsondata.title);
  				 document.getElementById("netexposuref-form").reset();
  				 userList(false);
  				$(".loader").fadeOut("slow");
  			},
  			complete: function(jsondata,textStatus,xhr) {
  				$(".loader").fadeOut("slow");
  		    }
  	});
  	}
  	 
 }
  	 

  </script>