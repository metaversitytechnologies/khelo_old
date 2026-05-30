<%@ page language="java" contentType="text/html; " pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/core" prefix = "s" %>
<%@ taglib prefix="base" uri="http://www.springframework.org/tags"%>
<!DOCTYPE html>
<html lang="en">
    <head>
      <meta charset="UTF-8">
    <!-- <meta name="viewport" content="width=device-width, initial-scale=1.0"> -->
    <title>Exchange</title>
    <!-- Latest compiled and minified CSS -->
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/font-awesome/4.7.0/css/font-awesome.min.css">
    <link href="https://fonts.googleapis.com/css?family=Roboto&display=swap" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css?family=Oswald|Roboto&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="<base:url value="/cssnew/admin.css"/>" media="screen" type="text/css" />
     <link rel="stylesheet" href="<base:url value="/cssnew/bootstrap-datepicker.css"/>" media="screen" type="text/css" />
    <link rel="stylesheet" href="<base:url value="/cssnew/jquery.dataTables.min.css"/>" media="screen" type="text/css" />
    <link rel="stylesheet" href="<base:url value="/cssnew/responsive.css"/>" media="screen" type="text/css" />
    <link rel="stylesheet" href="<base:url value="/cssnew/table.css"/>" media="screen" type="text/css" />
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/sweetalert/1.1.3/sweetalert.min.css">
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.4.1/jquery.min.js"></script>

<!-- Latest compiled JavaScript -->
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.4.1/js/bootstrap.min.js"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/sweetalert/1.1.3/sweetalert.min.js"></script>
    
       
    </head>
    <body style="background-image: linear-gradient(#0088cc, #2c3e50); height: 100vh;">
          <script type="text/javascript">
           
             
            //Bind keypress event to document
            $(document).keypress(function(event){
                var keycode = (event.keyCode ? event.keyCode : event.which);
                if(keycode == '13'){
                	adminLogin();
                }
            });
        </script>
        
       <%-- <div id="app">
      <section class="login-mn">
        <div class="log-logo m-b-20">
          <img
            src="https://sitethemedata.com/sitethemes/diamondexch99.com/front/logo.png"
            style="max-width: 250px; max-height: 100px" />
        </div>
        <div class="log-fld">
          <h2 class="text-center">Sign In</h2>

          <form
            autocomplete="off"
            data-vv-scope="form-login"
            action=""
            method="POST"
            class="form-horizontal">
            <div id="input-group-1" role="group" class="form-group">
              <div>
                <input
                  id="input-1"
                  name="username"
                  type="text"
                  placeholder="Username"
                  class="form-control" />
              </div>
            </div>
            <div id="input-group-2" role="group" class="form-group">
              <div>
                <input
                  id="input-2"
                  name="password"
                  type="password"
                  placeholder="password"
                  class="form-control form-control" />
              </div>
            </div>
            <div class="form-group text-center">
              <button
                type="submit"
                class="btn btn btn-submit btn-login btn-secondary">
                Login <i class="fas fa-sign-in-alt"></i>
              </button>
            </div>
          </form>
        </div>
        <!---->
      </section>
    </div> --%>
       <div class="login-page">
        <div class="login">
        <div id="domainidspan"></div>
        <div style= "display: flex; justify-content: center; align-items: center; gap: 6px;">
        <!--<img src="/images/cricketball_img.png" class="imgclasslogo"/>
        <img src="/images/tennisball_img.png" class="imgclasslogo"/>
        <img src="/images/soccer_img.png" class="imgclasslogo"/>
        <img src="/images/tennisball_img.png" class="imgclasslogo"/>
        <img src="/images/cricketball_img.png" class="imgclasslogo"/>-->
        <span class="dotcssclass"></span>
        <span class="dotcssclass"></span>
        <span class="dotcssclass"></span>
        <span class="dotcssclass"></span>
        <span class="dotcssclass"></span>
        <span class="dotcssclass"></span>
        </div>
            <div>
                <div class="row">
                    <div class="col-12">
                        <div class="login-content">
						<div class="logo float-none d-block text-center">
							<h4 style="color:white;" id="logo"></h4> 
						</div>
                            <div class="form-box" style="background-color:#eee;">
                                <form>
                                    <div class="hand-box">
                                        <div class="linebox-1"></div>
                                        <span class="sign-in-heading-cls">Sign In</span>
                                        <div class="linebox-2"></div>
                                    </div>
                                    <div class="user-box ubox">
                                        <input type="text" class="form-control" name="userid"  placeholder=" User Name" id="userid">
                                       
                                    </div>
                                    <div class="password-box ubox">
                                        <input type="password" class="form-control" placeholder="Password" name="password" id="password">
                                       
                                    </div>
                                    <div class="submit-box sbox" onclick="adminLogin()" style="pointer: cursor;" >
                                        <button type="button" class="btn login-news-class" >Login</button>
                                        <i class="fa fa-sign-in icn-new-class"></i>
                                    </div>
                                   
                                </form>
                                
                            </div>
                            <div class="c-right">
                               <!--  <p> &copy TIMEXSPORT</p> -->
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        </div>
        
        
        
<script>

/*  if('${user.usertype}'!=''){
 $("#logout").show();
 
 } */
$(document).ready(function() {

	  $.getJSON("https://api.ipify.org?format=json", 
              function(data) { 

console.log(data.ip)
var  appName='${appName}';
$("#logo").html(appName);
//$("#userid").val(data.ip)

}) 
/* 	 if ($(window).width() <= 767){	
		  var  imageUrl='${mobimageimage}';
		$('.login-page').css('background-image', 'url(' + imageUrl + ')');
	}else{
		  var  imageUrl='${desktopimage}';
		  $('.login-page').css('background-image', 'url(' + imageUrl + ')');
		
	  }
	 $(window).resize(function(){
			if ($(window).width() <= 767){	
				var  imageUrl='${mobimageimage}';
				$('.login-page').css('background-image', 'url(' + imageUrl + ')');
			}else{
				  var  imageUrl='${desktopimage}';
				  $('.login-page').css('background-image', 'url(' + imageUrl + ')');
				  //alert()
			  }	
			
		}); */
});
	

 function showMessage(message,type,title){
	 swal({
		  	position: 'top-end',  
			title: title,
           text: message,
           type: type,
           timer: 3000,
           showConfirmButton: false
       });
	 
}
 async function selfLogoutUser(){
    try {
      var response = await fetch('<s:url value="/api/logout?id="/>' + "${user.id}", {
        method: 'POST',
        headers: {
			'Accept': 'application/json',
			'X-Internal-Method-Override': 'GET'
        },
        credentials: 'same-origin'
      });
      if (response.status === 200) {
        try { localStorage.removeItem("jwtToken"); } catch (e) {}
        $.removeCookie("pop");
        location.replace("<s:url value="/login"/>");
      }
    } catch (e) {
      console.log('selfLogoutUser failed', e);
    }
  }
function supportsLoginEncryption(){
	return !!(window.crypto && window.crypto.subtle && window.TextEncoder);
}

function bytesToBase64(bytes){
	var binary = '';
	var chunkSize = 0x8000;
	for (var i = 0; i < bytes.length; i += chunkSize) {
		var chunk = bytes.subarray(i, Math.min(i + chunkSize, bytes.length));
		binary += String.fromCharCode.apply(null, chunk);
	}
	return window.btoa(binary);
}

var loginTransportKeyPromise = null;

async function fetchLoginTransportKey(){
	if (!loginTransportKeyPromise) {
		loginTransportKeyPromise = fetch('<s:url value="/api/auth/encryption/public-key"/>', {
      method: 'POST',
      headers: {
        'X-Internal-Method-Override': 'GET'
      },
			credentials: 'same-origin'
		}).then(function(response) {
			return response.json();
		});
	}
	return loginTransportKeyPromise;
}

async function importLoginTransportPublicKey(){
	var keyPayload = await fetchLoginTransportKey();
	var binaryKey = window.atob(keyPayload.publicKey);
	var keyBytes = new Uint8Array(binaryKey.length);
	for (var i = 0; i < binaryKey.length; i++) {
		keyBytes[i] = binaryKey.charCodeAt(i);
	}
	return window.crypto.subtle.importKey('spki', keyBytes.buffer, {
		name: 'RSA-OAEP',
		hash: 'SHA-256'
	}, false, ['encrypt']);
}

async function buildEncryptedLoginPayload(data){
	var publicKey = await importLoginTransportPublicKey();
	var payloadBytes = new TextEncoder().encode(JSON.stringify(data));
	var encryptedBytes = await window.crypto.subtle.encrypt({ name: 'RSA-OAEP' }, publicKey, payloadBytes);
	return { payload: bytesToBase64(new Uint8Array(encryptedBytes)) };
}

async function submitLoginPayload(data){
	var headers = {
		'Accept': 'application/json',
		'Content-Type': 'application/json; charset=utf-8'
	};
  if (!supportsLoginEncryption()) {
    throw new Error('Secure transport is unavailable in this browser/context');
  }
  headers['X-Encrypted-Login'] = '1';
  var body = JSON.stringify(await buildEncryptedLoginPayload(data));
	var response = await fetch('<s:url value="/api/loginadmin"/>', {
		method: 'POST',
		headers: headers,
		body: body,
		credentials: 'same-origin'
	});
	var responseData = await response.json();
	return {
		status: response.status,
		data: responseData,
		headers: response.headers
	};
}

async function adminLogin(){
	var data = {userid:$("#userid").val(),password:$("#password").val()};
	try {
		var result = await submitLoginPayload(data);
		var jsondata = result.data || {};
		if(result.status == 200){
			var headerToken = result.headers.get('X-Auth-Token');
			var bodyToken = jsondata.token;
			if (headerToken || bodyToken) {
				var effectiveToken = headerToken || bodyToken;
				console.log("JWT Token:", effectiveToken);
				try { localStorage.setItem("jwtToken", effectiveToken); } catch (e) {}
			}
			if(jsondata.type =="error"){
				showMessage(jsondata.message,jsondata.type,jsondata.title);
			}else{
				if (jsondata.message == 'oldpass'){
					location.replace('<s:url value="/api/firstloingpasschange"/>');
				} else if (jsondata.message == 'authotprequired') {
					try {
						localStorage.setItem("pendingLoginUser", $("#userid").val());
						localStorage.setItem("pendingLoginPass", $("#password").val());
					} catch (e) {}
					location.replace('<s:url value="/api/secureOtpLogin"/>');
				} else {
					try {
						localStorage.removeItem("pendingLoginUser");
						localStorage.removeItem("pendingLoginPass");
					} catch (e) {}
					location.replace('<s:url value="/adminlogin"/>');
				}
			}
		}
  } catch (e) {
    showMessage('Secure login requires modern browser crypto support (HTTPS/secure context)','error','Oops...');
	}
}

window.onload = function() {
	var domain = window.location.hostname;
	if (domain.startsWith("www.")) {
		domain = domain.replace("www.", "");
	}
	if (domain.startsWith("admin.")) {
		domain = domain.replace("admin.", "");
	}
	domain = domain.split('.')[0];
	$('#domainidspan').text(domain.toUpperCase());
};

</script>
    </body>
    <style>
    .imgclasslogo {
		height: 8%;
		width: 8%;    
    }
    .dotcssclass {
    height: 26px;
    width: 26px;
    background-color: #FFA500;
    border-radius: 50%;
    }
    </style>
</html>