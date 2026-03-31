<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.4.1/jquery.min.js"></script>
    <title>Password Change Success</title>
    <style>
      body {
        font-family: Arial, sans-serif;
        background: #fff;
        color: #000;
        text-align: center;
        padding: 50px 20px;
      }

      .unicric-container {
        max-width: 800px;
        margin: auto;
      }

      .unicric-heading {
        color: green;
        font-size: 26px;
        margin-bottom: 10px;
      }

      .unicric-password {
        color: #007bff;
        font-weight: bold;
      }

      .unicric-paragraph {
        margin: 10px 0;
        font-size: 18px;
      }

      .unicric-section {
        margin-top: 40px;
      }

      .unicric-button {
        margin-top: 30px;
        padding: 10px 30px;
        background-color: #343a40;
        color: white;
        border: none;
        border-radius: 5px;
        cursor: pointer;
        font-size: 16px;
      }

      .unicric-button:hover {
        background-color: #23272b;
      }
    </style>
  </head>
  <body>
    <div class="unicric-container">
      <h2 class="unicric-heading">
        Success! Your password has been updated successfully.
      </h2>
      <p class="unicric-paragraph">
        Your transaction password is
        <span class="unicric-password transactionPass"></span>.
      </p>
      <p class="unicric-paragraph">
        Please remember this transaction password, from now on all transaction
        of the website can be done only with this password and keep one thing in
        mind, do not share this password with anyone.
      </p>
      <p class="unicric-paragraph">Thank you, Team <span class='domainnamespan'></span></p>

      <div class="unicric-section">
        <h2 class="unicric-heading">Success! आपका पासवर्ड बदल जा चुका है।</h2>
        <p class="unicric-paragraph">
          आपका लेनदेन पासवर्ड <span class="unicric-password transactionPass"></span> है।
        </p>
        <p class="unicric-paragraph">
          कृपया इस लेन-देन के पासवर्ड को याद रखें, अब से वेबसाइट के सभी
          हस्तांतरण केवल इस पासवर्ड से किए जा सकते हैं और एक बात का ध्यान रखें,
          इस पासवर्ड को किसी के साथ साझा न करें।
        </p>
        <p class="unicric-paragraph">धन्यवाद, टीम <span class='domainnamespan'></span></p>
      </div>

      <button class="unicric-button" onclick="backButton()">← Back</button>
    </div>
  </body>
  <script>
  window.onload = function() {
		var domain = window.location.hostname;
		if (domain.startsWith("www.")) {
			domain = domain.replace("www.", "");
		}
		if (domain.startsWith("admin.")) {
			domain = domain.replace("admin.", "");
		}
		domain = domain.split('.')[0];
		console.log(domain);
		$('.domainnamespan').html(domain);
		};
		
		$(document).ready(function () {
	        var url = window.location.href; 
	        var parts = url.split("/"); 
	        var id = parts[parts.length - 1]; 

	        $(".transactionPass").text(id); // example: show in an element
	    });
		
		function backButton() {
			window.location.href = window.location.protocol + "//" + window.location.hostname; 
			
  }
  </script>
</html>