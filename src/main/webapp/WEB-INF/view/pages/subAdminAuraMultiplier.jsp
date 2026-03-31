<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<script id="userListhandler" type="text/x-handlebars-template">

	<table class="apl-table table-net-exposure transitionable-table-wrap">
	<thead>
		<tr>
		<th>User Name</th>
		<th>User ID</th>
		
		<th>IP</th>
		<th>Last Login</th>
		<th>Last Logout</th>
		<th>Logout By</th>
		<th>Action</th>
		</tr>
	</thead>
			<tbody id="myUserList">
{{#each data}}
			<tr>
			<td>{{username}}</td>
			<td>{{userid}}</td>
			
			<td>{{ipdetail}}</td>
			<td>{{lastlogin}}</td>
			<td>{{lastlogout}}</td>
			<td>{{logoutby}}</td>
			<td>
			<button type="button" class="btn btn-success btn-sm" onclick="logoutUser('{{id}}')">Logout User</button>	
			</td>
			</tr>
{{/each}}
			</tbody>

  </script>
  
  <div id="page-wrapper">
	<div class="inner-wrap live-bets-wrap">
		<div class="row">
			<div class="col-lg-12">
				<h3 class="page-header">SubAdmin List</h3>
				<div class="filterSection" style="margin-left: 15px;margin-right: 20px;margin-top: 15px;">
							<!-- <ul>
								<li>
								<input type="text" placeholder="Search.." id="searchByname"class="ng-pristine ng-untouched ng-valid"></th>
								</li>
							</ul> -->
				
				<section class="menu-content">
				<div class="account-table bethistory table-responsive" id="statement">

	    <table id="myTable" class="table table-striped table-bordered account-stment" style="width:100%">
       
               <thead>
                   <tr>
                       <th>userId</th>
 					   <th>Current Multiplier</th>
 					   <th>Update Multiplier</th>
                       <th>Action</th>
                   </tr>
               </thead>
               <tbody id="tbodyauramultiplier">	
             </tbody>       
           </table>


				</div>
				</section>
			</div>
			<!-- /.col-lg-12 -->
		</div>
		<!-- /.row -->
	</div>
</div>
<!-- /#page-wrapper -->
</div>

<script>
$(document).ready(function(){
	getActiveEventListBySportId();
	
});

function getActiveEventListBySportId()
{ 
	$('#tbodyauramultiplier').html("");
	$.ajax({
			type: 'POST',
			url:'<s:url value="/api/getallBetValue"/>',
		success: function(jsondata, textStatus, xhr) {
			//console.log(jsondata.data);
			//var data1 = JSON.parse(jsondata);
			//console.log(data1);
			//var data =data1.data;
			$.each(jsondata.data, function(key,value){
				
               $('#tbodyauramultiplier').append('<tr><td><h6>'+value.userId+'</h6></td><td>'+value.aura+'</td><td><select multipleselectt  class="form-control" id="newvalauras'+value.userId+'"></select></td>'
               +'<td class="positive"><span class="limit-btn background_green" onclick="updateAuraMultiplierfrdFun(\''+value.userId+'\', \''+value.id+'\')">Update</span></td></td></tr>')
			 });
			addOptionsToAll();
			
		}
	});
}

function updateAuraMultiplierfrdFun(userId, idToPass) {
	var newValue = $("#newvalauras"+userId).val();
	var url1 = window.location.origin + '/api/update_admin_Bet_value/'+idToPass+'/'+newValue;

	$.ajax({
		type: 'POST',
		url: url1,
		
		
	success: function(jsondata, textStatus, xhr) {
		//console.log(jsondata.data);
		//var data1 = JSON.parse(jsondata);
		//console.log(data1);
		//var data =data1.data;
		getActiveEventListBySportId();
		alert("Data Updated");
	}
});
	
}

function addOptionsToAll() {
    // Define the options you want to add
    const options = [
        { value: '1', text: '1' },
        { value: '2', text: '2' },
        { value: '3', text: '3' },
        { value: '4', text: '4' },
        { value: '5', text: '5' },
        { value: '6', text: '6' },
        { value: '7', text: '7' },
        { value: '8', text: '8' },
        { value: '9', text: '9' },
        { value: '10', text: '10' }
        
    ];
    
    // Get all select elements on the page (or use a specific class if you prefer)
    const selects = document.querySelectorAll('select[multipleselectt]');

    // Loop through all the select elements
    selects.forEach(function(select) {
        // Loop through the options array and add each one to the select
        options.forEach(function(option) {
            const newOption = document.createElement('option');
            newOption.value = option.value;
            newOption.textContent = option.text;
            select.appendChild(newOption);
        });
    });
}
</script>