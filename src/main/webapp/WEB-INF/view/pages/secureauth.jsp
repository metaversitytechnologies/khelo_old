<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
  <head>
    <meta charset="UTF-8" />
    <title>Secure Auth Verification</title>
    <style>
      .main-sav-div {
        font-family: Arial, sans-serif;
        text-align: center;
        padding: 40px;
        background-color: #fff;
      }

      .sav-title {
        font-size: 24px;
        margin-bottom: 10px;
      }

      .sav-status {
        font-size: 14px;
        margin-bottom: 20px;
      }

      .sav-status span {
        background-color: #f44336;
        color: white;
        padding: 2px 6px;
        border-radius: 4px;
        font-size: 12px;
      }

      .sav-tabs {
        display: inline-flex;
        border: 1px solid #ccc;
        border-bottom: none;
        border-radius: 4px 4px 0 0;
        overflow: hidden;
        margin-bottom: 10px;
      }

      .sav-tab {
        padding: 10px 20px;
        cursor: pointer;
        border-right: 1px solid #ccc;
        background-color: #f5f5f5;
        font-size: 16px;
      }

      .sav-tab:last-child {
        border-right: none;
      }

      .sav-tab.sav-active {
        background-color: white;
        border-bottom: 1px solid white;
        font-weight: bold;
      }

      .sav-auth-code {
        display: flex;
        justify-content: center;
        align-items: center;
        margin: 20px auto;
        background-color: #333;
        border-radius: 8px;
        width: fit-content;
        padding: 10px;
      }

      .sav-auth-code div {
        color: white;
        font-size: 48px;
        margin: 0 5px;
        min-width: 30px;
        letter-spacing: 20px;
        margin: auto;
      }

      .sav-download-section {
        margin-top: 20px;
        font-size: 16px;
      }

      .sav-download-button {
        display: inline-block;
        margin-top: 10px;
        padding: 10px 20px;
        background-color: #008cff;
        color: white;
        text-decoration: none;
        border-radius: 4px;
      }
    </style>
  </head>
  <body>
    <div class="main-sav-div">
      <h2 class="sav-title">Secure Auth Verification</h2>

      <div class="sav-status">
        Secure Auth Verification Status: <span id="enablebuttoncss" onclick="showdisableauthfun()">${authAppActiveStatus}</span>
      </div>

      <!-- Tabs -->
      <div class="sav-tabs hideifenabled">
        <div class="sav-tab sav-active">Enable Using Mobile App</div>
      </div>

      <p class="hideifenabled">
        Please enter below auth code in your 'Secure Auth Verification App'.
      </p>

      <div class="sav-auth-code hideifenabled">
        <div id="otpdiv"></div>
      </div>

      <div class="sav-download-section">
        <p>
          If you haven't downloaded, <br />
          please download 'Secure Auth Verification App' from below link.
        </p>
        <p>
          Using this app you will receive auth code during login authentication
        </p>
        <a class="sav-download-button" href="https://s3buket.blr1.cdn.digitaloceanspaces.com/app-debug.apk">
        <img src="https://upload.wikimedia.org/wikipedia/commons/d/d7/Android_robot.svg" alt="Android Logo" style="height: 20px; width: 20px; margin-right: 10px;">Download on the Android</a>
      </div>
      
      <div id="disableauthdiv" style="display: none;">
      <div class="auth_main_boxes_success">
      <div class="auth-secure">
        <p class="auth-description-h1">Security Code Verification</p>
        <p class="auth-description-sus">
          Enter 6-digit code from your security auth verification App
        </p>

        <div class="auth-input-container">
          <input type="text" maxlength="1" class="auth-code-input" />
          <input type="text" maxlength="1" class="auth-code-input" />
          <input type="text" maxlength="1" class="auth-code-input" />
          <input type="text" maxlength="1" class="auth-code-input" />
          <input type="text" maxlength="1" class="auth-code-input" />
          <input type="text" maxlength="1" class="auth-code-input" />
        </div>
      </div>

      <script>
        const inputs = document.querySelectorAll(".auth-code-input");

        function checkAndCallAPI() {
          const code = Array.from(inputs)
            .map((input) => input.value)
            .join("");
          if (code.length === 6 && /^[0-9]{6}$/.test(code)) {
            console.log("Calling API with code:");
            disableUserAuthOtp(code);
          }
        }
        
        function disableUserAuthOtp(code){
        	data = {otp:code}
        	
        	$.ajax({
        	type:'POST',
        	url:'/api/disableAuthApp',
        	data: JSON.stringify(data),
        	dataType: "json",
        	contentType:"application/json; charset=utf-8",
        	
        			success: function(jsondata, textStatus, xhr) {
        				if(xhr.status == 200){
	        				if(jsondata.success){
	        					location.reload();
	        				}else{
	        					$(".auth-code-input").val('');
	        					$('.auth-code-input').first().focus();
	        					//showMessage(jsondata.message,"error","");
	        						//location.replace("/adminlogin");
	        					
	        					
	        				}  	
        				}
        		}
        	});
        }

        inputs.forEach((input, index) => {
          input.addEventListener("input", () => {
            if (input.value.length === 1 && index < inputs.length - 1) {
              inputs[index + 1].focus();
            }
            checkAndCallAPI();
          });

          input.addEventListener("keydown", (e) => {
            if (e.key === "Backspace" && !input.value && index > 0) {
              inputs[index - 1].focus();
            }
          });
        });
      </script>
    </div>
    </div>
    </div>
    <script>
	function fetchOtp(status,marketId){
			$.ajax({
				type:'POST',
				url:'/api/getOtpToEnableAuthApp',
				dataType: "json",
				contentType:"application/json; charset=utf-8",
				success: function(jsondata, textStatus, xhr) {
					if(xhr.status == 200)
					{     
						//showMessage(jsondata.message,jsondata.type,jsondata.title);
						$("#otpdiv").text(jsondata.data.otp);
					}
			}
		});  
	}
	
	
	
	
	 $(document).ready(function() {
		 if ('${authAppActiveStatus}' == "Enabled") {
			 $(".hideifenabled").hide();
			 $('#enablebuttoncss').css({
				 'padding': '7px 10px',
				 'background-color': 'rgb(48, 187, 124)',
				 'font-size':'15px'
			 });
			 
		} else {
			fetchOtp();
		}
		 
	 });
	 
	 function showdisableauthfun() {
		 if ('${authAppActiveStatus}' == "Enabled") {
		 	$("#disableauthdiv").show();
		 }
	 }
	 
	 setInterval(function() {
		  $.ajax({
		    url: '/api/logoutUserFromSecureAuthPage',
		    method: 'POST', // or 'POST' if needed
		    success: function(response) {
		    	console.log(response);
		    	if (response == "true") {
		    		location.reload();
		    	}
		    	
		    },
		    error: function(xhr, status, error) {
		      
		    }
		  });
		}, 1000);
	 
    </script>
    <style>
    .auth_main_boxes_success {
        background-color: #fff;
        color: white;
        font-family: sans-serif;
        display: flex;
        align-items: center;
        justify-content: center;
      }

      .auth-secure {
        display: flex;
        flex-direction: column;
        align-items: center;
      }

      .auth-heading {
        font-size: 64px;
        margin-bottom: 10px;
      }

      .auth-description-sus {
        margin: 5px 0;
        color: #000;
        text-align: center;
      }
      .auth-description-h1{
        color: #000;
        text-align: center;
        margin: 5px 0;
        font-size: 18px;
      }

      .auth-input-container {
        display: flex;
        gap: 10px;
        margin-top: 20px;
      }

      .auth-code-input {
        width: 50px;
        height: 60px;
        font-size: 28px;
        text-align: center;
        background-color: #2b2f2f;
        color: white;
        border: none;
        border-radius: 5px;
        outline: none;
      }

      .auth-code-input:focus {
        outline: 2px solid #555;
      }
    </style>
  </body>