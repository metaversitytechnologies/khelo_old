<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
    <%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

  
    
    
     <script id="activematchhandle" type="text/x-handlebars-template">
			  			 
             	 <table id="activeMatchTable" class="table table-striped table-bordered " style="width:100%">
                <thead>
                  <tr>
                  <th>Market Name</th>
				  <th class="action">Min Bet Rate</th>
					
                    <th>Max Bet Rate</th>
 					<th>Bet Delay</th>
 					<th>Min Bet</th>
					<th>Max Bet</th>
					<th>Display Massage</th>	
					<th>Action</th>
					
                  </tr>
                </thead>
                <tbody id="myTable">
  			{{#each data}}
                  <tr>
                <td>
                    {{marketname}}
                     </td>
                       
                   	   <td>
						<div class="form-group ">
                   			<select class="form-control" name="sport" id="minbetrate{{id}}" onchange=updateMinMaxBetDelay("{{id}}","minbetrate")></select>
                        </div>
						</td>

					   <td>
					    <div class="form-group ">
                   			<select class="form-control" name="sport" id="maxbetrate{{id}}" onchange=updateMinMaxBetDelay("{{id}}","maxbetrate")></select>
                        </div>
						</td>

						
						<td>
						<div class="form-group ">
                   			<select class="form-control" name="sport" id="betdelay{{id}}" onchange=updateMinMaxBetDelay("{{id}}","betdelay")></select>
                        </div>
						</td>
						
					   
							<td>
						<div class="form-group ">
                   			<select class="form-control" name="sport" id="minbet{{id}}" onchange=updateMinMaxBetDelay("{{id}}","minbet")></select>
                        </div>
						</td>

						<td>
						<div class="form-group ">
                   			<select class="form-control" name="sport" id="maxbet{{id}}" onchange=updateMinMaxBetDelay("{{id}}","maxbet")></select>
                        </div>
						</td>
					
						
						<td class="action">
							<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2" onClick=openModal({{id}})>Display Message</a>
						</td>
 
                    	
						<td class="action">
							{{#if_eq betlock true}}  
							<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2"onclick="betUnLockMarket('{{id}}')">UnBetLock</a>
							{{else}}
							<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2" onclick="betLockMarket('{{id}}')">BetLock</a>
							{{/if_eq}}						

						{{#if_eq is_odd_suspended 1}}  
							<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2"onclick="oddsOpen('{{id}}')">Open</a>
							{{else}}
							<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2" onclick="oddsSuspend('{{id}}')">Suspend</a>
							{{/if_eq}}	

						
							</td>

					
                        	
                  	 
                   </tr>
 			{{/each}}        
                </tbody>
              </table>
            
    </script>
    
    
         <script id="fancyHandler" type="text/x-handlebars-template">


<span><h1> Fancy Market 2 <button type="button" id="on_rs_auto_fancy_button"  class="btn" style="display:none;" onclick="AddAutoFancy('RS')">Add AutoFancy</button> <button type="button" id="off_rs_auto_fancy_button"  style="display:none;" class="btn" onclick="AddAutoFancy('RS')">Stop AutoFancy</button></h1> </span>
 <table id="fancyListTable" class="table table-striped table-bordered " style="width:100%">
   
             	 <thead>
                  <tr>
                  <th>Fancy Name</th>
                  
                    <th class="action">Action</th>
<th>active Lib/Market</th>
                   </tr>
                </thead>
                <tbody id="matchbetslist">
  			{{#each data.fancyMarket2}}
  			
                   <tr>
                    <td>{{name}}</td>


                    <td class="text-right">
					{{#if_eq isActive true}}  
					
			{{#if_eq mtype "player"}} 
 					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: green;" >Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: red;" onclick="switchFancy('{{fancyid}}','session','{{eventid}}')">Run</a>
		    {{else}}
					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: red;" onclick="switchFancy('{{fancyid}}','player','{{eventid}}')">Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2green " style="background-color: green;" >Run</a>
		
			{{/if_eq}}			
	{{else}}
					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2" onclick="saveFancy('{{ids}}','{{ids}}','{{eventid}}','player','RS')">Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2" onclick="saveFancy('{{ids}}','{{ids}}','{{eventid}}','session','RS')">Run</a>
				
	{{/if_eq}}	
					</td>

					<td>
						<div class="form-group ">
                   			<select class="form-control" name="sport" id="maxlibpermarket{{removedot fancyid}}" onchange=updateMaxLibPerMarket("{{fancyid}}","{{removedot fancyid}}")></select>
                        </div>
						</td>
                   </tr>
                      
 			{{/each}}        
                </tbody>
              </table>



<h1> Fancy Market 3</h1>
 <table id="fancyListTable" class="table table-striped table-bordered " style="width:100%">
   
             	 <thead>
                  <tr>
                  <th>Fancy Name</th>
                  
                    <th class="action">Action</th>
<th>active Lib/Market</th>
                   </tr>
                </thead>
                <tbody id="matchbetslist">
  			{{#each data.fancyMarket3}}
  			
                   <tr>
                    <td>{{name}}</td>


                    <td class="text-right">
					{{#if_eq isActive true}}  
					
			{{#if_eq mtype "player"}} 
 					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: green;" >Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: red;" onclick="switchFancy('{{fancyid}}','session','{{eventid}}')">Run</a>
		    {{else}}
					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: red;" onclick="switchFancy('{{fancyid}}','player','{{eventid}}')">Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2green " style="background-color: green;" >Run</a>
		
			{{/if_eq}}			
	{{else}}
					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2" onclick="saveFancy('{{ids}}','{{ids}}','{{eventid}}','player','RS')">Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2" onclick="saveFancy('{{ids}}','{{ids}}','{{eventid}}','session','RS')">Run</a>
				
	{{/if_eq}}	
					</td>

					<td>
						<div class="form-group ">
                   			<select class="form-control" name="sport" id="maxlibpermarket{{removedot fancyid}}" onchange=updateMaxLibPerMarket("{{fancyid}}","{{removedot fancyid}}")></select>
                        </div>
						</td>
                   </tr>
                      
 			{{/each}}        
                </tbody>
              </table>
           
<h1>oddEvenMarket</h1>
 <table id="fancyListTable" class="table table-striped table-bordered " style="width:100%">
   
             	 <thead>
                  <tr>
                  <th>Fancy Name</th>
                  
                    <th class="action">Action</th>
<th>active Lib/Market</th>
                   </tr>
                </thead>
                <tbody id="matchbetslist">
  			{{#each data.oddEvenMarket}}
  			
                   <tr>
                    <td>{{name}}</td>


                    <td class="text-right">
					{{#if_eq isActive true}}  
					
			{{#if_eq mtype "player"}} 
 					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: green;" >Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: red;" onclick="switchFancy('{{fancyid}}','session','{{eventid}}')">Run</a>
		    {{else}}
					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: red;" onclick="switchFancy('{{fancyid}}','player','{{eventid}}')">Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2green " style="background-color: green;" >Run</a>
		
			{{/if_eq}}			
	{{else}}
					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2" onclick="saveFancy('{{ids}}','{{ids}}','{{eventid}}','player','RS')">Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2" onclick="saveFancy('{{ids}}','{{ids}}','{{eventid}}','session','RS')">Run</a>
				
	{{/if_eq}}	
					</td>

					<td>
						<div class="form-group ">
                   			<select class="form-control" name="sport" id="maxlibpermarket{{removedot fancyid}}" onchange=updateMaxLibPerMarket("{{fancyid}}","{{removedot fancyid}}")></select>
                        </div>
						</td>
                   </tr>
                      
 			{{/each}}        
                </tbody>
              </table>
           

<h1> ballByBallMarket</h1>
 <table id="fancyListTable" class="table table-striped table-bordered " style="width:100%">
   
             	 <thead>
                  <tr>
                  <th>Fancy Name</th>
                  
                    <th class="action">Action</th>
<th>active Lib/Market</th>
                   </tr>
                </thead>
                <tbody id="matchbetslist">
  			{{#each data.ballByBallMarket}}
  			
                   <tr>
                    <td>{{name}}</td>


                    <td class="text-right">
					{{#if_eq isActive true}}  
					
			{{#if_eq mtype "player"}} 
 					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: green;" >Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: red;" onclick="switchFancy('{{fancyid}}','session','{{eventid}}')">Run</a>
		    {{else}}
					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: red;" onclick="switchFancy('{{fancyid}}','player','{{eventid}}')">Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2green " style="background-color: green;" >Run</a>
		
			{{/if_eq}}			
	{{else}}
					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2" onclick="saveFancy('{{ids}}','{{ids}}','{{eventid}}','player','RS')">Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2" onclick="saveFancy('{{ids}}','{{ids}}','{{eventid}}','session','RS')">Run</a>
				
	{{/if_eq}}	
					</td>

					<td>
						<div class="form-group ">
                   			<select class="form-control" name="sport" id="maxlibpermarket{{removedot fancyid}}" onchange=updateMaxLibPerMarket("{{fancyid}}","{{removedot fancyid}}")></select>
                        </div>
						</td>
                   </tr>
                      
 			{{/each}}        
                </tbody>
              </table>
           
           


           



    </script>
           
           
                    <script id="fancyHandlerDiamond" type="text/x-handlebars-template">

           

<span><h1> Diamond Fancy  <button type="button" id="on_diamond_auto_fancy_button"  class="btn" style="display:none;" onclick="AddAutoFancy('Diamond')">Add AutoFancy</button> <button type="button" id="off_diamond_auto_fancy_button"  style="display:none;" class="btn" onclick="AddAutoFancy('Diamond')">Stop AutoFancy</button></h1> </span>
<table id="fancyListTable" class="table table-striped table-bordered " style="width:100%">
   
             	 <thead>
                  <tr>
                  <th>Fancy Name</th>
                  
                    <th class="action">Action</th>
<th>active Lib/Market</th>
                   </tr>
                </thead>
                <tbody id="matchbetslist">
  			{{#each data.Daimonfancy}}
  			
                   <tr>
                    <td>{{name}}</td>


                    <td class="text-right">
					{{#if_eq isActive true}}  
					
			{{#if_eq mtype "player"}} 
 					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: green;" >Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: red;" onclick="switchFancy('{{fancyid}}','session','{{eventid}}')">Run</a>
		    {{else}}
					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2 " style="background-color: red;" onclick="switchFancy('{{fancyid}}','player','{{eventid}}')">Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2green " style="background-color: green;" >Run</a>
		
			{{/if_eq}}			
	{{else}}
					<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2" onclick="saveFancy('{{ids}}','{{ids}}','{{eventid}}','player','Diamond')">Player</a>
				 	<a href="javascript:void(0);" class="btn btn-info blue-btn btn-sm mr-2 mb-2" onclick="saveFancy('{{ids}}','{{ids}}','{{eventid}}','session','Diamond')">Run</a>
				
	{{/if_eq}}	
					</td>

					<td>
						<div class="form-group ">
                   			<select class="form-control" name="sport" id="maxlibpermarket{{removedot fancyid}}" onchange=updateMaxLibPerMarket("{{fancyid}}","{{removedot fancyid}}")></select>
                        </div>
						</td>


                   </tr>
                      
 			{{/each}}        
                </tbody>
              </table>
           



    </script>
   
    
 <div class="account-container client-record pt-2">

         <div class="account-record market-result">
         
           <div class="acont-box">
             <span class="acont-left ">
                <h4>Market Result</h4>
             </span>
           <form id="activematcheslist">
           	 <div class="form-row">
                   
					 <div class="col-sm-2 col-lg-1 mb-2 mb-sm-0">
						 <div class="acont-right w-100">
							<label class="d-none d-sm-block">&nbsp;</label>
							<button type="button" id="back_button" style="display:none;" class="btn">Back</button>
						</div>
					</div>
					<div class="col-sm-2 col-lg-1 mb-3 mb-sm-0">
						<div class="acont-right w-100">
							<label class="d-none d-sm-block">&nbsp;</label>
							<button type="button" id="refresh_button" style="display:none;" class="btn">Refresh</button>
						</div>
					</div>
				
               </div>
           </form>
           </div>
           
            <div class="account-table table-responsive" id=activematch></div>
            
            
              	 <div class="form-row">
                 
					 <div class="form-group col-sm-6">
						 <div class="acont-right w-100">
							<label class="d-none d-sm-block">&nbsp;</label>
							<button type="button" id="back_button" style="display:none;" class="btn">Back</button>
						</div>
					</div>
					
				
               </div>
            
            <div class ="form-row">
             <div class="form-group col-sm-6" id=fancyMarket2></div>
              <div class="form-group col-sm-6" id=dfancyMarket> </div></div>
             <div class="account-table table-responsive" id=fancyMarket3></div>
              <div class="account-table table-responsive" id=oddEvenmarket></div>
               <div class="account-table table-responsive" id=ballByMarket></div>
         </div>
         
          <!-- Modal -->
  <div class="modal fade" id="myModal" role="dialog">
    <div class="modal-dialog">
    
      <!-- Modal content-->
      <div class="modal-content">
        <div class="modal-header">
          <button type="button" class="close" data-dismiss="modal">&times;</button>
          <h4 class="modal-title">Modal Header</h4>
        </div>
        <div class="modal-body">
         <div class="form-group">
  <label for="usr">Message:</label>
  <input type="text" class="form-control" id="display_message">
</div>
        </div>
        <div class="modal-footer">
          <button type="button" class="btn btn-default" onclick="displayMessage()">Save</button>
        </div>
      </div>
      
    </div>
  </div>
  
</div>
  </div>
  
   <script>
    
    var subadminid = "";
    var subadminappid;
    $(document).ready(function(){
        $("#backtoActiveMatch").hide();	
        $("#activematchbets").hide();
        $("#suspendBets").hide();
        $("#myInput").show();
  		 $("#activematch").show();
	     $("#activematch").html('');
	     getmarketList(${eventid})
	     $('body').on('click','#back_button',function(){
	    
	    	 $("#back_button").hide();
	    	 $("#fancyMarket2").hide();
	    	 $("#dfancyMarket").hide();
	    	 $("#activematch").show();
	    	 $("#refresh_button").hide();
	     });

	     $('body').on('click','#refresh_button',function(){
	 	    
	    	 loadFancyList($("#eventId").val(),'Diamond')
	 	    
	     });
	     $("#sport").change(function(){
	    	 getActiveMatchList("Match Odds", true,$("#sport").val());
	     });
	 });

    function AddAutoFancy(fancyType){

   	 $.ajax({
			type:'POST',
			url:'<s:url value="api/updateAddAutoFancy"/>/'+$("#eventId").val()+'/'+fancyType,
			
			
			contentType:"application/json; charset=utf-8",
			success: function(jsondata, textStatus, xhr) {
				
				showMessage(jsondata.message,jsondata.type,jsondata.title);
				 showHideAddAutoFancyButton($("#eventId").val())
			},
			complete: function(jsondata,textStatus,xhr) {
				showMessage(jsondata.responseJSON.message,jsondata.responseJSON.type,jsondata.responseJSON.title);
				 showHideAddAutoFancyButton($("#eventId").val())
				
		    } 
		});
	}

    function openModal(id) {
        $('#myModal').modal('show');
        $("#id").val(id);
     
      }
    function displayMessage(id){

      	 $.ajax({
   			type:'POST',
			url:'<s:url value="/api/displayMessage"/>',
			data: JSON.stringify({id:$("#id").val(),message:$("#display_message").val()}),
   			contentType:"application/json; charset=utf-8",
			encryptRequest:true,
   			success: function(jsondata, textStatus, xhr) {
   				
   				showMessage(jsondata.message,jsondata.type,jsondata.title);
   			  $('#myModal').modal('hide');
   				
   			},
   			complete: function(jsondata,textStatus,xhr) {
   				showMessage(jsondata.responseJSON.message,jsondata.responseJSON.type,jsondata.responseJSON.title);
   			  $('#myModal').modal('hide');
   		    } 
   		});
   	}



    function showHideAddAutoFancyButton(eventId) {

       
	 	 $.ajax({
	   	 
				type:'GET',
				url:'<s:url value="/api/getFancyProvider/"/>'+eventId,
				contentType:"application/json; charset=utf-8",
				success: function(jsondata, textStatus, xhr) {

				
					if(jsondata.addautoFancy){
						console.log("Fancy Provider==>"+jsondata.addautoFancy)
						
							$("#on_rs_auto_fancy_button").hide()
						    $("#off_rs_auto_fancy_button").show()
						}else{
							console.log("Fancy Provider==>"+jsondata.addautoFancy)
							
							$("#on_rs_auto_fancy_button").show()
							$("#off_rs_auto_fancy_button").hide()
							}

					if(jsondata.addautoFancyDiamond){
						$("#on_diamond_auto_fancy_button").hide()
						$("#off_diamond_auto_fancy_button").show()
						}else{
							$("#on_diamond_auto_fancy_button").show()
							$("#off_diamond_auto_fancy_button").hide()
					}
					
				},
				complete: function(jsondata,textStatus,xhr) {
					
			    } 
			});     	    	
   }
   

    function getmarketList(eventid)
    {
         
    	     $.ajax({
	    					type:'GET',
	    					url:'<s:url value="/api/marketList/"/>'+eventid,
	    					success: function(jsondata, textStatus, xhr) {
	    					{
	    						if(xhr.status == 200)
	    						{     
	    							//  var arr = $.parseJSON(jsondata);
	    							$("#noActiveMatch").hide();
	    							$("#activematch").show();
	    							$("#activematch").html('');
	    							  var source   = $("#activematchhandle").html();
	    					    	  var template = Handlebars.compile(source);
	    					    	  $("#activematch").append( template({data:jsondata}));
	    					    	  $("#fancyListTable").DataTable();


	    					    	   $.each(jsondata, function( key, value ) { 
	    					    		  getMinBet("minbet",value.id,value.minbet);
	    					    		  getMaxBet("maxbet",value.id,value.maxbet);
	    					    		  getBetDelay("betdelay",value.id,value.betdelay); 
	    					    		  getMinBetRate("minbetrate",value.id,value.minbetrate);
	    					    		  getMaxBetRate("maxbetrate",value.id,value.maxbetrate);
		    					    		 	
	    					    		 // lo	var i=0;adCricExchMatches(value.cricexchageId,value.eventid);
	    					    	}); 

	    					    	   
	    					    	
	    						}else{
	    							$("#noActiveMatch").show();
	    							$("#activematch").hide();
	    						}
	    						
	    					}
	    				}
	    			});
    }
    
    

    
 


    function updateMaxLibPerMarket(fancyid,id){		

	   	
      	 $.ajax({
   				type:'POST',
   				url:'<s:url value="api/updateMaxLibPerMarket"/>?fancyid='+fancyid+"&Lib="+$("#maxlibpermarket"+id).val(),
   				
   				
   				contentType:"application/json; charset=utf-8",
   				success: function(jsondata, textStatus, xhr) {
   					
   					showMessage(jsondata.message,jsondata.type,jsondata.title);
   					loadFancyList(eventid,'RS');
   				},
   				complete: function(jsondata,textStatus,xhr) {
   					showMessage(jsondata.responseJSON.message,jsondata.responseJSON.type,jsondata.responseJSON.title);
   					loadFancyList(eventid,'RS')
   			    } 
   			});
   			
   			
      
      
   }
    


  

    function getMinBet(type,eventid,minbet) {

    	var i=0;
	 	 $.ajax({
	   	 
				type:'POST',
				url:'<s:url value="/api/getMinMaxBetSetAmount"/>',
				data: JSON.stringify({type:type}),
				contentType:"application/json; charset=utf-8",
				success: function(jsondata, textStatus, xhr) {
					
				   $.each(jsondata, function( key, value ) {
					
						if(minbet ==value.amount){
							  $("#minbet"+eventid).append('<option value="'+value.amount+'" selected>'+value.amount+'</option>')
						}else{
							   $("#minbet"+eventid).append('<option value="'+value.amount+'">'+value.amount+'</option>')
							   
						}  
				

						
				});
				},
				complete: function(jsondata,textStatus,xhr) {
					
			    } 
			});     	    	
    }
    function getMaxBet(type,eventid,maxbet) {


 	
    	var i=0;
	 	 $.ajax({
	   	 
				type:'POST',
				url:'<s:url value="/api/getMinMaxBetSetAmount"/>',
				data: JSON.stringify({type:type}),
				contentType:"application/json; charset=utf-8",
				success: function(jsondata, textStatus, xhr) {
					
				   $.each(jsondata, function( key, value ) {
						if(maxbet ==value.amount){
							  $("#maxbet"+eventid).append('<option value="'+value.amount+'" selected>'+value.amount+'</option>')
							  
						}else{
							   $("#maxbet"+eventid).append('<option value="'+value.amount+'">'+value.amount+'</option>')
							 
						} 

						
				});
				},
				complete: function(jsondata,textStatus,xhr) {
					
			    } 
			});     	    	
   }


    function getMinBetRate(type,eventid,minbetrate) {

    	var i=0;
	 	 $.ajax({
	   	 
				type:'POST',
				url:'<s:url value="/api/getMinMaxBetSetAmount"/>',
				data: JSON.stringify({type:type}),
				contentType:"application/json; charset=utf-8",
				success: function(jsondata, textStatus, xhr) {
					
				   $.each(jsondata, function( key, value ) {
					
						if(minbetrate ==value.amount){
							  $("#minbetrate"+eventid).append('<option value="'+value.amount+'" selected>'+value.amount+'</option>')
						}else{
							   $("#minbetrate"+eventid).append('<option value="'+value.amount+'">'+value.amount+'</option>')
							   
						}  

				});
				},
				complete: function(jsondata,textStatus,xhr) {
					
			    } 
			});     	    	
    }
 

    function getMaxBetRate(type,eventid,maxbetrate) {

    	var i=0;
	 	 $.ajax({
	   	 
				type:'POST',
				url:'<s:url value="/api/getMinMaxBetSetAmount"/>',
				data: JSON.stringify({type:type}),
				contentType:"application/json; charset=utf-8",
				success: function(jsondata, textStatus, xhr) {
					
				   $.each(jsondata, function( key, value ) {
					
						if(maxbetrate ==value.amount){
							  $("#maxbetrate"+eventid).append('<option value="'+value.amount+'" selected>'+value.amount+'</option>')
						}else{
							   $("#maxbetrate"+eventid).append('<option value="'+value.amount+'">'+value.amount+'</option>')
							   
						}  

				});
				},
				complete: function(jsondata,textStatus,xhr) {
					
			    } 
			});     	    	
    }
    
    function getBetDelay(type,eventid,betdelay) {

    	var i=0;
	 	 $.ajax({
	   	 
				type:'POST',
				url:'<s:url value="/api/getMinMaxBetSetAmount"/>',
				data: JSON.stringify({type:type}),
				contentType:"application/json; charset=utf-8",
				success: function(jsondata, textStatus, xhr) {
					
				   $.each(jsondata, function( key, value ) {
						if(betdelay ==value.amount){
							  $("#betdelay"+eventid).append('<option value="'+value.amount+'" selected>'+value.amount+'</option>')
							  
						}else{
							   $("#betdelay"+eventid).append('<option value="'+value.amount+'">'+value.amount+'</option>')
							    
						}  
						
						
				});
				},
				complete: function(jsondata,textStatus,xhr) {
					
			    } 
			});     	    	
  }


    

    function updateMinMaxBetDelay(eventid,type){
	      var text =""
	      var url ="";

	    	if(type=="minbet"){
	    		text='You Want to Change Min Bet Amount!';
	    		url ='<s:url value="/api/updateMinMaxBetdelayEvent"/>?eventid='+eventid+"&type=minbet&amount="+$("#minbet"+eventid).val();
	    	}else if(type=="maxbet"){
	    		text='You Want to Change Max Bet Amount!';
	    		url ='<s:url value="/api/updateMinMaxBetdelayEvent"/>?eventid='+eventid+"&type=maxbet&amount="+$("#maxbet"+eventid).val();
	    	}else if(type=="betdelay"){
	    		text='You Want to Change Bet Delay Time!';
	    		url ='<s:url value="/api/updateMinMaxBetdelayEvent"/>?eventid='+eventid+"&type=betdelay&amount="+$("#betdelay"+eventid).val();
	    	}else if(type=="minbetrate"){
	    		text='You Want to Change Bet Delay Time!';
	    		url ='<s:url value="/api/updateMinMaxBetdelayEvent"/>?eventid='+eventid+"&type=minbetrate&amount="+$("#minbetrate"+eventid).val();
	    	}else if(type=="maxbetrate"){
	    		text='You Want to Change Bet Delay Time!';
	    		url ='<s:url value="/api/updateMinMaxBetdelayEvent"/>?eventid='+eventid+"&type=maxbetrate&amount="+$("#maxbetrate"+eventid).val();
	    	}

	    swal({
  	      title: 'Are you sure?',
  	      text: text,
  	      type: 'warning',
  	      showCancelButton: true,
  	      confirmButtonColor: '#3085d6',
  	      cancelButtonColor: '#d33',
  	      confirmButtonText: 'Yes',
  	      closeOnConfirm: false
  	    }).then(function(isConfirm) {
  	      if (isConfirm) {
  	    	  $("#lotusmatch").append('<div class="loader"></div>')
  	    	  $.ajax({
  					type:'POST',
  					url:url,
  					success: function(jsondata, textStatus, xhr) {
  					$(".loader").fadeOut("slow");
  						showMessage(jsondata.message,jsondata.type,jsondata.title);
  					},
  					complete: function(jsondata,textStatus,xhr) {
  					$(".loader").fadeOut("slow");
  						showMessage(jsondata.responseJSON.message,jsondata.responseJSON.type,jsondata.responseJSON.title);
  						
  				    } 
  				});
  	    	
  			} 
  	         else{
  	        	 $.ajax({
  				   	 
						type:'GET',
						url:'<s:url value="/api/getevent"/>?eventid='+eventid,
						contentType:"application/json; charset=utf-8",
						success: function(jsondata, textStatus, xhr) {
						
							
						
							if(type=="minbet"){
								$("#minbet"+eventid).val(jsondata.minbet)
							}else if(type=="maxbet"){
								$("#maxbet"+eventid).val(jsondata.max)
							}else if(type=="betdelay"){
								$("#betdelay"+eventid).val(jsondata.betdelay)
							}
						},
						complete: function(jsondata,textStatus,xhr) {
							
					    } 
					});    
  				 }
  		});
	    			   	 
	    	
	    }





    function updateLiveTv(eventId,tvStatus){
    	 $("#lotusmatch").append('<div class="loader"></div>')
        $.ajax({
		type:'POST',
		url:'<s:url value="api/TvOnOff/"/>'+tvStatus+"/"+eventId,
		contentType:"application/json; charset=utf-8",
		success: function(jsondata, textStatus, xhr) {
					if(xhr.status == 200){  
						$(".loader").fadeOut("slow");
  						showMessage(jsondata.message,jsondata.type,jsondata.title);
  						getActiveMatchList("Match Odds", true,'4');
			     }
      	}
	    
    });
}
    function betLockMarket(id){
   	 $("#lotusmatch").append('<div class="loader"></div>')
       $.ajax({
		type:'POST',
		url:'<s:url value="/api/betLockMarket"/>',
		data: JSON.stringify({id:id}),
		contentType:"application/json; charset=utf-8",
		encryptRequest:true,
		success: function(jsondata, textStatus, xhr) {
					if(xhr.status == 200){  
						$(".loader").fadeOut("slow");
 						showMessage(jsondata.message,jsondata.type,jsondata.title);
 						location.reload();
			     }
     	}
	    
   });
}


    function oddsSuspend(id){
      	 $("#lotusmatch").append('<div class="loader"></div>')
          $.ajax({
   		type:'POST',
   		url:'<s:url value="/api/oddsSuspend/"/>'+id,
   		contentType:"application/json; charset=utf-8",
   		success: function(jsondata, textStatus, xhr) {
   					if(xhr.status == 200){  
   						$(".loader").fadeOut("slow");
    						showMessage(jsondata.message,jsondata.type,jsondata.title);
    						location.reload();
   			     }
        	}
   	    
      });
   }

    function oddsOpen(id){
     	 $("#lotusmatch").append('<div class="loader"></div>')
         $.ajax({
  		type:'POST',
  		url:'<s:url value="/api/oddsOpen/"/>'+id,
  		contentType:"application/json; charset=utf-8",
  		success: function(jsondata, textStatus, xhr) {
  					if(xhr.status == 200){  
  						$(".loader").fadeOut("slow");
   						showMessage(jsondata.message,jsondata.type,jsondata.title);
   						location.reload();
  			     }
       	}
  	    
     });
  }
    


    function betUnLockMarket(id){
      	 $("#lotusmatch").append('<div class="loader"></div>')
          $.ajax({
   		type:'POST',
		url:'<s:url value="/api/betUnLockMarket"/>',
		data: JSON.stringify({id:id}),
   		contentType:"application/json; charset=utf-8",
		encryptRequest:true,
   		success: function(jsondata, textStatus, xhr) {
   					if(xhr.status == 200){  
   						$(".loader").fadeOut("slow");
    						showMessage(jsondata.message,jsondata.type,jsondata.title);
    						location.reload();
   			     }
        	}
   	    
      });
   }
       
    



    function getMaxBetLib(Id,maxlibpermarket) {

    	//alert(Id)
        console.log(maxlibpermarket)
     	
    	var i=0;
	 	 $.ajax({
	   	 
				type:'POST',
				url:'<s:url value="/api/getMinMaxBetSetAmount"/>',
				data: JSON.stringify({type:'maxbet'}),
				contentType:"application/json; charset=utf-8",
				success: function(jsondata, textStatus, xhr) {
					
				   $.each(jsondata, function( key, value ) {
						if(maxlibpermarket ==value.amount){
							  $("#maxlibpermarket"+Id).append('<option value="'+value.amount+'" selected>'+value.amount+'</option>')
							  
						}else{
							   $("#maxlibpermarket"+Id).append('<option value="'+value.amount+'">'+value.amount+'</option>')
							 
						} 

							 
						
				});
				},
				complete: function(jsondata,textStatus,xhr) {
					
			    } 
			});     	    	
   } 

    
    </script>
    
    <input type="hidden" id="eventId">
     <input type="text" id="id">
    <input type="hidden" id="fancyproviderHidden">
    <jsp:include page="handlebars.jsp" />  
    