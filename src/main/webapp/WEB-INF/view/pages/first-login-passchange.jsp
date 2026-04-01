<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Change Password</title>
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.4.1/jquery.min.js"></script>
    <style>
      * {
        box-sizing: border-box;
      }
      .unicric-container_main {
        font-family: Arial, sans-serif;
        background: linear-gradient(#0088cc, #2c3e50);
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
        margin: 0;
      }

      .unicric-container {
        background: white;
        padding: 30px;
        border-radius: 10px;
        box-shadow: 0 0 10px rgba(0, 0, 0, 0.2);
        text-align: center;
        width: 300px;
      }

      .unicric-heading {
        margin-bottom: 20px;
        color: #0088cc;
        margin-top: 0px;
        font-size: 20px;
        text-transform: uppercase;
      }

      .unicric-input {
        width: 100%;
        padding: 10px;
        margin: 8px 0;
        border: 1px solid #ccc;
        border-radius: 5px;
      }

      .unicric-button {
        background-color: #0088cc;
        color: white;
        border: none;
        padding: 10px;
        width: 100%;
        margin-top: 10px;
        border-radius: 5px;
        cursor: pointer;
      }

      .unicric-error {
        color: red;
        font-size: 12px;
        text-align: left;
        margin-bottom: 5px;
        display: none;
      }
    </style>
  </head>
  <body class="unicric-container_main">
    <div class="unicric-container">
      <h2 class="unicric-heading">Change Password</h2>

      <input
        type="password"
        id="currentpass"
        class="unicric-input"
        placeholder="Old Password" />
      <div id="error-currentpass" class="unicric-error">
        Please enter current password
      </div>

      <input
        type="password"
        id="newpass"
        class="unicric-input"
        placeholder="New Password" />
      <div id="error-newpass" class="unicric-error">
        Please enter new password
      </div>

      <input
        type="password"
        id="confirmnewpass"
        class="unicric-input"
        placeholder="Confirm Password" />
      <div id="error-confirmnewpass" class="unicric-error">
        Passwords do not match
      </div>

		<div id="error-msgg" class="unicric-error">
      </div>
      <input
        type="button"
        class="unicric-button"
        value="Change Password"
        onclick="validatepass()" />
    </div>

    <script>
      function validatepass() {
        let valid = true;
        $(".unicric-error").hide();

        const current = $("#currentpass").val().trim();
        const newpass = $("#newpass").val().trim();
        const confirm = $("#confirmnewpass").val().trim();

        const regex = /^(?=.[A-Za-z])(?=.\d)[A-Za-z\d]{6,}$/;

        if (!current) {
          $("#error-currentpass").show();
          valid = false;
        }

       /*  if (!newpass) {
          $("#error-newpass").text("Please enter new password").show();
          valid = false;
        } else if (!regex.test(newpass)) {
          $("#error-newpass")
            .text("Password must be alphanumeric and at least 6 characters")
            .show();
          valid = false;
        } */

        if (newpass !== confirm) {
          $("#error-confirmnewpass").show();
          valid = false;
        }

        if (!valid) return;

        $.ajax({
          url: "/api/update-first-login-pass",
          type: "POST",
          contentType: "application/json",
          beforeSend: function(xhr) {
            var token = "";
            try {
              token = localStorage.getItem("jwtToken") || "";
            } catch (e) {}
            if (token) {
              xhr.setRequestHeader("Authorization", "Bearer " + token);
              xhr.setRequestHeader("X-Auth-Token", token);
            }
          },
          data: JSON.stringify({
            currentpassword: current,
            confirmpasswrod: newpass,
          }),
          success: function (response) {
            if (response == "ok") window.location.href = "/adminlogin";
            else window.location.href = "/api/showTransactionPaas/" + response;
          },
          error: function (xhr, status, error) {
            $("#error-msgg").text(xhr.responseText).show();
          },
        });
      }

      // Alphanumeric validation on blur and focusout
      function checkNewPass() {
        const newpass = $("#newpass").val().trim();
        const regex = /\d/.test(newpass);

        if (newpass.length < 8) {
        	$("#error-newpass")
            .text("Password minimum length is 8 charater")
            .show();
        } else if (newpass && !regex) {
          $("#error-newpass")
            .text("Password must have 1 numeric value")
            .show();
        } else if (newpass && !/[a-zA-Z]/.test(newpass)) {
        	$("#error-newpass")
            .text("Password must have 1 alphabet")
            .show();
        } else {
          $("#error-newpass").hide();
        }
      }

      $("#newpass").on("focusout blur", checkNewPass);
    </script>
  </body>
</html>