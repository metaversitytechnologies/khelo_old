<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="s"%>

<!-- The core Firebase JS SDK is always required and must be listed first -->
<script src="https://www.gstatic.com/firebasejs/7.16.0/firebase.js"></script>
<script
	src="https://www.gstatic.com/firebasejs/7.16.0/firebase-analytics.js"></script>

<script id="oddshandler" type="text/x-handlebars-template">
<input type="hidden" value="{{data.t1.0.C1}}" id="cardc1text">


<input type="hidden" id="roundid" value="{{data.t1.0.mid}}">
<div class="game-heading rounded-right-2">
					<span class="card-header-title">AMAR AKBAR ANTHONY &nbsp; 
						<small class="teenpatti-rules" data-toggle="modal" data-target="#modalrulesteenpatti"><u>Rules</u></small>
					</span>
					<span class="round-id">
                        Round ID:dd
                        <span id="roundid_span">{{data.t1.0.mid}}</span>
                    </span>
				</div>
				<div class="score-panel casino-bg-clr">
					<div class="videostream amar-pb-c">
						<div class="showcards">
							<div class="title text-center">AMAR AKBAR ANTHONY</div>
							<div class="card-box amar-akbar-card-row">
<div class="card-1">
	<div class="card-title">
		Amar
	</div>
	<div id="vluckycard" class="card-wrap">
								
									</div>	
</div>
								
<div class="card-2">
	<div class="card-title">
		Akbar
	</div>
	<div id="vluckycard" class="card-wrap">
											<img src="../../images/backcover.png" width="70" class="vluckycard"  />
										
									</div>	
</div>
<div class="card-3">
	<div class="card-title">
		Anthony
	</div>
<div id="vluckycard" class="card-wrap"></div>	

</div>
												
							</div>
								<div id="holder">
									<div class="digits active">{{data.t1.0.autotime}}</div>
								</div>
						</div>						
					</div>
				</div>

			
			<div class="paati-seven-cont-part-3 mb-2 mt-2 p-3 pb-0">
				<div class="form-row">
                <div class="col-md-4">   
                    <div class="text-center">
                        <div class="mb-1 aaa-title"><span>A.</span> Amar</div>

                        <div class="aaa-button clearfix patti-count-btn bet-info suspended" id="amar">
                            <button class="back ">
                                <span class="odd">{{data.t2.0.rate}}</span>
                            </button> 
                            <button class="lay">
                                <span class="odd">{{data.t2.0.layrate}}</span>
                            </button>
                        </div>
	
                        <div style="color: black; font-weight: 700;" id="sid1">0</div>
                    </div>                
                </div>
                <div class="col-md-4">   
                    <div class="text-center">
                        <div class="mb-1 aaa-title"><span>B.</span> Akbar</div>
			
                        <div class="aaa-button clearfix patti-count-btn bet-info suspended" id="akabar">
                            <button class="back">
                                <span class="odd">{{data.t2.1.rate}}</span>
                            </button> 
                            <button class="lay">
                                <span class="odd">{{data.t2.0.layrate}}</span>
                            </button>
                        </div>
					
                        <div style="color: black; font-weight: 700;" id="sid2">0</div>
                    </div>                
                </div>
                <div class="col-md-4">   
                    <div class="text-center">
                        <div class="mb-1 aaa-title"><span>C.</span> Anthony</div>
                    	
                        <div class="aaa-button clearfix patti-count-btn bet-info suspended" id="anthony">
                            <button class="back">
                                <span class="odd">{{data.t2.2.rate}}</span>
                            </button> 
                            <button class="lay">
                                <span class="odd">{{data.t2.2.layrate}}</span>
                            </button>
                        </div>
					
                        <div style="color: black; font-weight: 700;" id="sid3">0</div>
                    </div>                
                </div>
            </div>
            <div class="form-row px-2 mt-2">
                <div class="col-sm-12 text-right">
                    <ul class="cont-lenght mb-0">
                        <li><span><b>Min:</b> </span>{{data.t2.0.min}}</li>
                        <li><span><b>Max:</b> </span>{{data.t2.0.max}}</li>
                    </ul>
                </div>
            </div>
			</div>
			<div class="form-row">
				<div class="col-sm-6">
					<div class="paati-seven-cont-part-3 mb-2 p-3">
						<div class="text-center mt-0">

							<div class="mb-2"><b>{{data.t2.3.rate}}</b></div> 	
					   	<button type="button" id="odd" class="patti-count-btn bet-info d-block suspended">EVEN</button>
						 
							
							<div class="positive" id="sid4">0</div>
						</div>
						<div class="text-center mt-2">
							<div class="mb-2"><b>{{data.t2.4.rate}}</b></div> 	
							<button type="button" id="even" class="patti-count-btn bet-info d-block suspended">
								ODD
							</button>
 						
							<div class="positive" id="sid5">0</div>
						</div>
						<div class="form-row mt-2"> 
							<div class="col-sm-12 text-right">
								<ul class="cont-lenght mb-0">
									<li><span><b>Min:</b> </span>{{data.t2.4.min}}</li>
									<li class="pr-0"><span><b>Max:</b> </span>{{data.t2.4.max}}</li>
								</ul>
							</div>
						</div>
					</div>
				</div>
				<div class="col-sm-6">
					<div class="paati-seven-cont-part-3 mb-2 p-3">
						<div class="text-center mt-0">
							<div class="mb-2"><b>{{data.t2.5.rate}}</b></div> 
                       	<button type="button" id="red" class="patti-count-btn bet-info d-block suspended">
								<img src="../../images/cards/ccard-1.png" width="40" class="img-fluid" />
							</button>
                      
							<div class="positive" id="sid6">0</div>
						</div>
						<div class="text-center mt-2">
							<div class="mb-2"><b>{{data.t2.6.rate}}</b></div> 	
							<button type="button" id="black" class="patti-count-btn bet-info d-block suspended">
									<img src="../../images/cards/ccard-2.png" width="40" class="img-fluid" />
							</button>
 							
							
							<div class="positive" id="sid7">0</div>
						</div>
						<div class="form-row mt-2"> 
							<div class="col-sm-12 text-right">
								<ul class="cont-lenght mb-0">
									<li><span><b>Min:</b> </span>{{data.t2.5.min}}</li>
									<li class="pr-0"><span><b>Max:</b> </span>{{data.t2.5.max}}</li>
								</ul>
							</div>
						</div>
					</div>
				</div>
				
					</div>
				</div>
			</div>



			
</script>

<script id="resulthandler" type="text/x-handlebars-template">
			{{#if_eq result.0.winner "1"}}  											
				<span class="ball-runs playera last-result" onclick="resultDeatil({{result.0.mid}})" >A</span> 
 			{{/if_eq}}

			{{#if_eq result.0.winner "2"}}  											
				<span class="ball-runs playera last-result" onclick="resultDeatil({{result.0.mid}})" >B</span> 
 			{{/if_eq}}


			{{#if_eq result.0.winner "3"}}  											
				<span class="ball-runs playera last-result" onclick="resultDeatil({{result.0.mid}})" >C</span> 
 			{{/if_eq}}
							
				
</script>


  <script id="matchedBetsHandler" type="text/x-handlebars-template">
<button type="button" class="btn btn-info blue-btn btn-sm" onclick="getAdminViewMoreBets('Match Odds')">View More</button> 
			<div class="table-responsive">
				<table class="table table-s/triped table-bordered cash-trans dataTable no-footer" id="">
												   <thead>
													  <tr>
														{{#if_eq ${user.usertype} 4}}<th class="marketname">Series</th>{{/if_eq}}	
														<th>Odds</th>	
 														<th>Amount</th>
														<th>Mode</th>
 														<th>Selection</th>
														<th class="marketname">Member</th>
											
														
 											<th>Profit</th>
											<th>Loss</th>
											<th>Market</th>
											 
											 <th class="datetime">MatchedTime</th>
											 </tr>
												   </thead>
<tbody id="matchoddsbettable">
{{#each data}}
												   
													  <tr>
														  
 														{{#if_eq ${user.usertype} 4}}	  <td>{{series}}</td>{{/if_eq}}
														  <td>{{odds}} ->{{marketid}}</td>
														  <td>{{stake}}</td>
													{{#if_eq isback true}}
															<td class="back">L</td>
														  	{{else}}
															<td class="lay">k</td>
											 

														{{/if_eq}}	
														 	{{#if_eq isback true}}
															<td class="back">{{selectionname}}</td>
														  	{{else}}
															<td class="lay">{{selectionname}}</td>
														{{/if_eq}}	
															<td>{{userid}}</td>			 

															<td class="green">{{pnl}}</td>
														  <td class="red">{{liability}}</td>
 														<td>{{marketname}}</td>
														                                         
														  <td>{{matchedtime}}</td>
													  </tr>
												   
{{/each}}
			</tbody>									</table>
			</div>
  </script>



<div class="container-fluid">

	<div class="teenpatti-wrap mt-3">
	
		<div class="row">
			<div class="col-md-8">
			
			
				<div class="coupon-card" id="tablediv"></div>		
				
				<!--Newly Added-->
				<!--Newly Added-->
				<div class="fancy-marker-title pb-5">
					<h4>
						Last Result <a href="<s:url value="/casinoresult"/>" class="text-right">View All</a>
					</h4>
					<div id="last-result" class="last-result-wrap"></div>
				</div>
			</div>
		
		</div>	
		<div class="row">
			<div class="col-md-12">
				<div class="markets">
					<span id="matched-betsCount">Matched-Bets(0)</span>
					<div class="panel-group" id="accordion">
						<div class="panel panel-default">
							<div class="panel-heading" style="background: #0088cc;color: white;">
								<h4 class="panel-title">
									<a class="collapsed" style="color:white;" data-toggle="collapse" data-parent="#accordion" href="#collapsematchbet">
										Match Bet
									</a>
								</h4>
							</div>
							<div id="collapsematchbet" class="panel-collapse collapse">
								<div class="row no-gutters bookmaker-market" id="match-bet">
									<button type="button" class="btn btn-info blue-btn btn-sm" onclick="getAdminViewMoreBets('Match Odds')">View More</button> 
									<div class="table-responsive">
										<table class="table table-striped table-bordered cash-trans dataTable no-footer" id="">
											<thead>
												<tr>
													<th class="marketname">Series</th>	
													<th>Odds</th>	
													<th>Amount</th>
													<th>Mode</th>
													<th>Selection</th>
													<th class="marketname">Member</th>
													<th>Profit</th>
													<th>Loss</th>
													<th>Market</th>
													<th class="datetime">MatchedTime</th>
												</tr> 
											</thead>
											<tbody id="matchoddsbettable"></tbody>						
										</table>
									</div>
								</div>
							</div>
						</div>
					</div> 
				</div>
			</div>
		</div>
	</div>
</div>
<!-- Modal -->
<div class="modal fade" id="fancyBookModal" tabindex="-1" role="dialog"
	aria-labelledby="fancyBookModal" aria-hidden="true"
	style="margin-top: 130px;">
	<div class="modal-dialog" role="document">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="exampleModalLabel">Session Book</h5>
				<button type="button" class="close" data-dismiss="modal"
					aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<div class="modal-body">
				<div class="table-responsive">
					<table class="table table-borderless mb-1">
						<thead>
							<tr>
								<th></th>
								<th>Run</th>
								<th class="text-center">Profit/Loss</th>
							</tr>
						</thead>
						<tbody id="fancyBookTableBody"></tbody>
					</table>
				</div>
				<!-- 
				<div class="modal-footer">
				<button type="button" class="btn btn-secondary" data-dismiss="modal">Close</button>
				<button type="button" class="btn btn-primary">Save changes</button>
				</div> -->
			</div>
		</div>
	</div>
</div>

<script>
$(document).ready(function(){
	loadHtml();
	getMyProfit();
	getAddminBet();
	
/*
	db.collection("t_betlist").where("marketid", "==", $("#roundid").val()).where("isactive", "==", true).where(usertype, "==", '${user.id}')
	 .onSnapshot(function(querySnapshot) {
       var bets = [];
       querySnapshot.forEach(function(doc) {
         bets.push(doc.data());
          
       });

       $("#match-bet").html('')
     
       $("#matched-betsCount").text("Matched-Bets("+bets.length+")");
	      var source   = $("#matchedBetsHandler").html();
         var template = Handlebars.compile(source);
   	  $("#match-bet").append( template({data:bets}) );
   });
*/
	
});
	
	
var usertype =""
var userId =""
if(${user.usertype} ==4){
	usertype ="adminid";
	userId='${user.id}';
}else if(${user.usertype} ==5){
	usertype ="subadminid";
	userId='${user.id}';
} else if(${user.usertype} ==0){
	usertype ="supermasterid";
	userId='${user.id}';
} else if(${user.usertype} ==1){
	usertype ="masterid";
	userId='${user.id}';
} else if(${user.usertype} ==2){
	usertype ="dealerid";
	userId='${user.id}';
} else if(${user.usertype} ==6){
	usertype ="adminid";
	userId ='${user.parentid}';
} 


     




		function last10Result(){
			$.ajax({
						type:'GET',
						url:'<s:url value="https://virtual.kalyanexch.com/casautomation/GetData/aaaResult"/>',
						success: function(jsondata, textStatus, xhr) {
							if(xhr.status == 200){ 		
								 var result = JSON.parse(jsondata);
								$("#last-result").html('');
								var source   = $("#resulthandler").html();
						    	  var template = Handlebars.compile(source);
						    	  $("#last-result").append( template({result:result}) );
						    	 	
							      }
					}
				});
			  
		}
	    
	 

	

		
		function loadHtml(){

			$.ajax({
						type:'GET',
						url:'https://client-api.kalyanexch.com/casino/aaaDataOpen',
						success: function(jsondata, textStatus, xhr) {
							
						if(xhr.status == 200){ 		
								var data1 = JSON.parse(jsondata);
								var data =data1.data;
								 $("#tablediv").html('');
									 var source   = $("#oddshandler").html();
								     var template = Handlebars.compile(source);
								     $("#tablediv").append( template({data:data}) );
								     console.log("jsondata"+data)
								     
                                    }
					}
				});
			  
		}
		function repateData(){
			$.ajax({
						type:'GET',
						url:'https://client-api.kalyanexch.com/casino/aaaDataOpen',
						success: function(jsonObject, textStatus, xhr) {
							if(xhr.status == 200){ 		
								var data1 = JSON.parse(jsonObject);
								var data =data1.data;

							  	marketId =data.t1[0].mid;
								
								$("#roundid").val(data.t1[0].mid)
								$("#roundid_span").html(data.t1[0].mid);
								if(parseInt(data.t1[0].autotime) <3){
									$(".aaa-button").addClass("suspended");
									$(".patti-count-btn").addClass("suspended");
									
								}else{
									$(".aaa-button").removeClass("suspended");
									$(".patti-count-btn").removeClass("suspended");
								}
								if(parseInt(data.t1[0].autotime)== 0){
									$(".digits").html('GO!!');
									$(".digits").removeClass('active');
								if(data.t1[0].C1!=""){

									
									 var imageUrl = '/images/cards/' + data.t1[0].C1 + '.png'; // Construct the image URL
							        $(".vluckycard").attr('src', imageUrl);
							        
									}	
									
								 }else{
									 $(".digits").html(data.t1[0].autotime);
									 $(".digits").addClass('active');
									
									 $(".vluckycard").attr('src', '../../images/backcover.png');
									 
										
								}
							}
						}
			});
			last10Result();
		}
			

	



function getMyProfit()
{
	
	
		
		$.ajax({
			type:'GET',
			//url:'<s:url value="/api/getMyProfitVAAAP/"/>'+$("#roundid").val(),
			url:expo_base_url+'/api/getMyProfitVAAA/'+$("#roundid").val()+"/"+${user.usertype}+"/"+${user.id},
			success: function(jsondata, textStatus, xhr) {
				if(xhr.status == 200)
				{
					  if(jsondata.pnl1 < 0.00){
						    $("#sid1").removeClass("positive");
  						    $("#sid1").addClass("negative");
						  }else{
							$("#sid1").addClass("positive");
	  						$("#sid1").removeClass("negative");
						  }

					  if(jsondata.pnl2 < 0.00){
						    $("#sid2").removeClass("positive");
						    $("#sid2").addClass("negative");
						  }else{
							$("#sid2").addClass("positive");
	  						$("#sid2").removeClass("negative");
						  }

					  if(jsondata.pnl3 < 0.00){
						    $("#sid3").removeClass("positive");
						    $("#sid3").addClass("negative");
						  }else{
							$("#sid3").addClass("positive");
	  						$("#sid3").removeClass("negative");
						  }

					  if(jsondata.pnl4 < 0.00){
						    $("#sid4").removeClass("positive");
						    $("#sid4").addClass("negative");
						  }else{
							$("#sid4").addClass("positive");
	  						$("#sid4").removeClass("negative");
						  }

					  if(jsondata.pnl5 < 0.00){
						    $("#sid5").removeClass("positive");
						    $("#sid5").addClass("negative");
						  }else{
							$("#sid5").addClass("positive");
	  						$("#sid5").removeClass("negative");
						  }

					  if(jsondata.pnl6 < 0.00){
						    $("#sid6").removeClass("positive");
						    $("#sid6").addClass("negative");
						  }else{
							$("#sid6").addClass("positive");
	  						$("#sid6").removeClass("negative");
						  }
						  
					  if(jsondata.pnl7 < 0.00){
						    $("#sid7").removeClass("positive");
						    $("#sid7").addClass("negative");
						  }else{
							$("#sid7").addClass("positive");
	  						$("#sid7").removeClass("negative");
						  }

					  if(jsondata.pnl21 < 0.00){
						    $("#sid21").removeClass("positive");
						    $("#sid21").addClass("negative");
						  }else{
							$("#sid21").addClass("positive");
	  						$("#sid21").removeClass("negative");
						  }

					  if(jsondata.pnl22 < 0.00){
						    $("#sid22").removeClass("positive");
						    $("#sid22").addClass("negative");
						  }else{
							$("#sid22").addClass("positive");
	  						$("#sid22").removeClass("negative");
						  }

					 
					  $("#sid1").html(jsondata.pnl1);
					  $("#sid2").html(jsondata.pnl2);
		  	          $("#sid3").html(jsondata.pnl3);
		  	          $("#sid4").html(jsondata.pnl4);
		  	          $("#sid5").html(jsondata.pnl5);
		  	          $("#sid6").html(jsondata.pnl6);
		  	          $("#sid7").html(jsondata.pnl7);
		  	          $("#sid21").html(jsondata.pnl21);
		  	          $("#sid22").html(jsondata.pnl22);
						
					}
					
				}
		
	});
}

function matchbetUnLock(){
  	
	$.ajax({
   			type:'POST',
			url:'<s:url value="/api/betUnLockMatch"/>',
			data: JSON.stringify({eventId:${eventid}}),
			contentType:"application/json; charset=utf-8",
  			success: function(jsondata, textStatus, xhr) {
    				if(xhr.status == 200)
    				{   
    					showMessage(jsondata.message,jsondata.type,jsondata.title);
    					matchFancyStatus();
   					}else{
   						showMessage(jsondata.message,jsondata.type,jsondata.title);
   					}
    		}

 });
}
setInterval(function(){getMyProfit()},2000)
setInterval(function(){getAddminBet()},3000)
setInterval(function(){repateData()},1000)
 repateData

</script>

<jsp:include page="resultdetail.jsp" />

<jsp:include page="handlebars.jsp" />