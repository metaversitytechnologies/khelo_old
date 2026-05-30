<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Code Verification</title>
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
    <style>
      body{
        margin: 0;
      }
      .auth_main_boxes {
        background-color: #121818;
        color: white;
        font-family: sans-serif;
        height: 100vh;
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

      .auth-description {
        margin: 5px 0;
        color: #bbb;
        text-align: center;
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
  </head>
  <body>
    <div class="auth_main_boxes">
      <div class="auth-secure">
        <h1 class="auth-heading" id="webnameh"></h1>
        <p class="auth-description">Security Code Verification</p>
        <p class="auth-description">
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
            
            adminLogin(code);
          }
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
        
        document.addEventListener("DOMContentLoaded", function() {
        	var domain = window.location.hostname;
        	if (domain.startsWith("www.")) {
        		domain = domain.replace("www.", "");
        	}
        	if (domain.startsWith("admin.")) {
        		domain = domain.replace("admin.", "");
        	}
        	domain = domain.split('.')[0];
        	
        	document.getElementById("webnameh").textContent = domain.toUpperCase();
        });
        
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
            loginTransportKeyPromise = fetch('/api/auth/encryption/public-key', {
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
          var response = await fetch('/api/loginadmin', {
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

        async function adminLogin(code){
          var pendingUser = '';
          var pendingPass = '';
          try {
            pendingUser = localStorage.getItem("pendingLoginUser") || '';
            pendingPass = localStorage.getItem("pendingLoginPass") || '';
          } catch (e) {}
          if (!pendingUser || !pendingPass) {
            $(".auth-code-input").val('');
            $('.auth-code-input').first().focus();
            return;
          }
          var data = {userid: pendingUser, password: pendingPass, otp: code};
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
                $(".auth-code-input").val('');
                $('.auth-code-input').first().focus();
              }else{
                if (jsondata.message == 'oldpass'){
                  location.replace("<s:url value='/api/firstloingpasschange'/>");
                } else if (jsondata.message == 'authotprequired') {
                } else {
                  try {
                    localStorage.removeItem("pendingLoginUser");
                    localStorage.removeItem("pendingLoginPass");
                  } catch (e) {}
                  location.replace("/adminlogin");
                }
              }
            }
          } catch (e) {
            $(".auth-code-input").val('');
            $('.auth-code-input').first().focus();
          }
        }
      </script>
    </div>
