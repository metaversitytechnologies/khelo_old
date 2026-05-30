<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="s"%>




<script id="vluckyoddshandler" type="text/x-handlebars-template">
<input type="hidden" value="{{data.t1.0.C1}}" id="cardc1text">


<input type="hidden" id="roundid" value="">
<div class="game-heading rounded-right-2">
					<span class="card-header-title">CARDS32A  
						<small class="teenpatti-rules" data-toggle="modal" data-target="#modalrulesteenpatti"><u></u></small>
					</span>
					<span class="round-id">
                        Round ID:
                        <span id="roundid_span"></span>
                    </span>
				</div>

<div class="score-panel">
					<div class="lucky7-screen">
						<iframe _ngcontent-hnv-c80="" width="100%" height="420" style="border: 0px;" src="https://alpha-n.qnsports.live/route/raj.php?id=3034"></iframe>
						
<!--<iframe _ngcontent-hnv-c80="" width="100%" height="420" style="border: 0px;" src="https://cricexch.live/video/bollywoodcasino"></iframe>-->
						
					</div>
				</div>
<div id="oddsdata">
</div>


</script>


<script id="oddsHandler" type="text/x-handlebars-template">

<div class="paati-seven-cont-part-3 mb-2 mt-2 p-3 pb-0">
				<div class="form-row">
					<div class="col-md-6">   
						<div class="text-center">
							<div class="mb-1 aaa-title"><span></span> {{jdata.t2.0.nation}}</div>
							<div class="aaa-button clearfix patti-count-btn bet-info " id="don">
								<button class="back">
									<span class="back1 {{jdata.t2.0.sid}}">12.2</span>
								</button> 
								<button class="lay">
									<span class="lay1 {{jdata.t2.0.sid}}">13.7</span>
								</button>
							</div>
							<div style="color: black; font-weight: 700;" id="sid1">0</div>
						</div>                
					</div>
					<div class="col-md-6">   
						<div class="text-center">
							<div class="mb-1 aaa-title"><span></span> {{jdata.t2.2.nation}}</div>
							<div class="aaa-button clearfix patti-count-btn bet-info " id="aaa">
								<button class="back">
									<span class="back1 {{jdata.t2.2.sid}}">3.2</span>
								</button> 
								<button class="lay">
									<span class="lay1 {{jdata.t2.2.sid}}">3.45</span>
								</button>
							</div>
							<div style="color: black; font-weight: 700;"  id="sid2">0</div>
						</div>                
					</div>
					
				</div>
				<div class="form-row mt-2">
					<div class="col-md-6">   
						<div class="text-center">
							<div class="mb-1 aaa-title"><span></span>{{jdata.t2.1.nation}}</div>
							<div class="aaa-button clearfix patti-count-btn bet-info " id="dv">
								<button class="back">
									<span class="back1 {{jdata.t2.1.sid}}">5.95</span>
								</button> 
								<button class="lay">
									<span class="lay1 {{jdata.t2.1.sid}}">6.45</span>
								</button>
							</div>
							<div style="color: black; font-weight: 700;"  id="sid4">0</div>
						</div>                
					</div>
					<div class="col-md-6">   
						<div class="text-center">
							<div class="mb-1 aaa-title"><span></span> {{jdata.t2.3.nation}}</div>
							<div class="aaa-button clearfix patti-count-btn bet-info " id="kkkpk">
								<button class="back">
									<span class="back1 {{jdata.t2.3.sid}}">2.08</span>
								</button> 
								<button class="lay">
									<span class="lay1 {{jdata.t2.3.sid}}">2.18</span>
								</button>
							</div>
							<div style="color: black; font-weight: 700;"  id="sid5">0</div>
						</div>                
					</div>
				
				</div>
				<div class="form-row px-2 mt-2">
					<div class="col-sm-12 text-right">
						<ul class="cont-lenght mb-0">
							<li><span><b>Min:</b> </span>{{jdata.t2.[0].min}}</li>
							<li class="pr-0"><span><b>Max:</b> </span>{{jdata.t2.[0].max}}</li>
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
			{{#if_eq result.0.result "1"}}  											
				<span class="ball-runs playera last-result" onclick="resultDetailLiveCasino({{result.0.mid}})" >8</span> 
 			{{/if_eq}}

			{{#if_eq result.0.result "2"}}  											
				<span class="ball-runs playera last-result" onclick="resultDetailLiveCasino({{result.0.mid}})" >9</span> 
 			{{/if_eq}}
			
			{{#if_eq result.0.result "3"}}  											
				<span class="ball-runs playera last-result" onclick="resultDetailLiveCasino({{result.0.mid}})" >10</span> 
 			{{/if_eq}}
			
			{{#if_eq result.0.result "4"}}  											
				<span class="ball-runs playera last-result" onclick="resultDetailLiveCasino({{result.0.mid}})" >11</span> 
 			{{/if_eq}}

			{{#if_eq result.0.result "5"}}  											
				<span class="ball-runs playera last-result" onclick="resultDetailLiveCasino({{result.0.mid}})" >E</span> 
 			{{/if_eq}}

			{{#if_eq result.0.result "6"}}  											
				<span class="ball-runs playera last-result" onclick="resultDetailLiveCasino({{result.0.mid}})" >F</span> 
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
	
	  <jsp:include page="sbamaxbet.jsp" />
		
		
		
		<div class="row">
			<div class="col-md-8">
			
			
			
				<div class="coupon-card" id="vlucky7div"></div>		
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
	last10Result();

	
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
						url:'<s:url value="https://casino.rolex247.net/betfair_api/casino/result/meta-card32"/>',
						success: function(jsondata, textStatus, xhr) {
							if(xhr.status == 200){ 		
								
								$("#last-result").html('');
								var source   = $("#resulthandler").html();
						    	  var template = Handlebars.compile(source);
						    	  $("#last-result").append( template({result:jsondata}) );

							      }
					}
				});
			  
		}

		
	    
	 

		

var marketId =null;
		function loadHtml(){
			$.ajax({
						type:'GET',
						//url:'<s:url value="/api/BwtableData/"/>',
						url:'https://casino.rolex247.net/betfair_api/casino/data/meta-card32',
						success: function(jsondata, textStatus, xhr) {
							if(xhr.status == 200){ 		
								
								     $("#vlucky7div").html('');
									 var source   = $("#vluckyoddshandler").html();
								     var template = Handlebars.compile(source);
								    
								     var source1   = $("#oddsHandler").html();
								     var template1 = Handlebars.compile(source1);
									    
								     $("#vlucky7div").append(template({data:jsondata}) );
								     $("#oddsdata").append( template1({jdata:jsondata}) );

							      }
					         }
				        });
			  
		            }
			

		function dataRepete(){
			$.ajax({
						type:'GET',
						//url:'<s:url value="/api/BwtableData/"/>',
						url:'https://casino.rolex247.net/betfair_api/casino/data/meta-card32',
						success: function(jsondata, textStatus, xhr) {
							if(xhr.status == 200){ 		
								$("#roundid").val(jsondata.t1[0]['mid'])
						     	$("#roundid_span").html(jsondata.t1[0]['mid'])
								 
								 if(parseInt(jsondata.t1[0].autotime) <4){
									  $(".aaa-button").addClass("suspended")
									  
								    }else{
								    	$(".aaa-button").removeClass("suspended")
										 
										  

		  
							      }

		  
							      }
					         }
				        });
			  
		            }



function getMyProfit()
{
	
	
		
		$.ajax({
			type:'GET',
			url:expo_base_url+'/api/getMyProfitT20/'+$("#roundid").val(),
			success: function(jsondata, textStatus, xhr) {
				if(xhr.status == 200)
				{
					  var data = jsondata;
					  $("#sid1").html(jsondata.pnl1);
		  	          $("#sid3").html(jsondata.pnl3);
					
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
setInterval(function(){getAddminBet()},3000)
setInterval(function(){dataRepete()},1000)


</script>
<jsp:include page="resultdetail.jsp" />
<jsp:include page="handlebars.jsp" />