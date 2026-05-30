<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="s"%>




<script id="vdtoddshandler" type="text/x-handlebars-template">
<input type="hidden" value="{{data.t1.0.C1}}" id="cardc1text">
<input type="hidden" value="{{data.t1.0.C2}}" id="cardc2text">

<input type="hidden" id="roundid" value="{{data.t1.0.mid}}">
<div class="game-heading rounded-right-2">
				<span class="card-header-title">20-20 DRAGON TIGER Rules &nbsp; 
					<small class="teenpatti-rules" data-toggle="modal" data-target="#modalrulesteenpatti"><u>Rules</u></small>
				</span>
				<span class="round-id">
					Round ID:
					<span id="roundid_span">{{data.t1.0.mid}}</span>
				   
				</span>
			</div>
			<div class="score-panel casino-bg-clr">
				<div class="videostream lucky7-screen">
					<div class="showcards">
						<div class="title text-center">20-20 DRAGON TIGER</div>
						<div class="card-box vdragon-card-box">
							<div class="card-wrap" id="cardc1">
																		<img src="../../images/backcover.png" width="70" id="vluckycard1" />
																	
																</div>
											
						</div>
							<div id="holder">
								<div class="digits active">{{data.t1.0.autotime}}</div>
							</div>
					</div>						
				</div>
			</div>
            <div class="paati-seven-cont py-2 mt-2">
				<div class="pl-3 pr-3">
					<div class="row mt-2">
						<div class="col-md-9">
							<div class="row">
								<div class="col-sm-6 sm-mb-2 text-center">
									<div class="mb-2"><b>{{data.t2.0.rate}}</b></div>								
									  <button type="button" id="dragon" class="patti-count-btn bet-info ">Dragon</button>
									  <div id="sid1" class="positive">0</div>
								</div>
							
								<div class="col-sm-6 text-center">
									<div class="mb-2"><b>{{data.t2.1.rate}}</b></div>									
										 <button type="button" id="tiger" class="patti-count-btn bet-info ">Tiger</button>
										 <div id="sid2" class="positive">0</div>
								</div>
							</div>
						</div>
						<div class="col-sm-3  text-center">
							<div class="mb-2"><b>{{data.t2.3.rate}}</b></div>									
								<button type="button" id="pair" class="patti-count-btn bet-info ">PAIR</button>
								
							<div id="sid4" class="positive">0</div>
							</div>						
					</div>
				</div>
				<div class="row px-2">
					<div class="col-sm-12 text-right mt-2">
						<ul class="cont-lenght mb-0">
							<li><span><b>Min:</b> </span>{{data.t2.0.min}}</li>
							<li><span><b>Max:</b> </span>{{data.t2.0.max}}</li>
						</ul>
					</div>
				</div>
			</div>
			<div class="form-row mt-2">
				<div class="col-sm-6">
					<div class="paati-seven-cont py-2">
						<h5 class="text-center">DRAGON</h5>
						<div class="row pl-3 pr-3">
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{data.t2.4.rate}}</b></div>								
								 <button type="button" id="deven" class="patti-count-btn bet-info">Even</button>
								 <div id="sid5" class="positive">0</div>
							</div>
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{data.t2.5.rate}}</b></div>								
								<button type="button" id="dodd" class="patti-count-btn bet-info">Odd</button>
								<div id="sid6" class="positive">0</div>
							</div>
						</div>
						<div class="row px-2">
							<div class="col-sm-12 text-right mt-2">
								<ul class="cont-lenght mb-0">
									<li><span><b>Min:</b> </span>{{data.t2.5.min}}</li>
									<li><span><b>Max:</b> </span>{{data.t2.5.max}}</li>
								</ul>
							</div>
						</div>
						<div class="row pl-3 pr-3 mt-3">
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{data.t2.6.rate}}</b></div>								
								 <button type="button" id="dred" class="patti-count-btn bet-info ">
									<img src="../../images/cards/ccard-1.png" width="40" class="img-fluid" />
								  </button>
								 <div id="sid7" class="positive">0</div>
							</div>
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{data.t2.7.rate}}</b></div>								
								 <button type="button" id="dblack" class="patti-count-btn bet-info ">
									<img src="../../images/cards/ccard-2.png" width="40" class="img-fluid" />
								  </button>
								  <div id="sid8" class="positive">0</div>
							</div>
						</div>
						<div class="row px-2">
							<div class="col-sm-12 text-right mt-2">
								<ul class="cont-lenght mb-0">
									<li><span><b>Min:</b> </span>{{data.t2.7.min}}</li>
									<li><span><b>Max:</b> </span>{{data.t2.7.max}}</li>
								</ul>
							</div>
						</div>
					</div>
				</div>
				<div class="col-sm-6">
					<div class="paati-seven-cont py-2">
						<h5 class="text-center">TIGER</h5>
						<div class="row pl-3 pr-3">
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{data.t2.21.rate}}</b></div>								
								 <button type="button" id="teven" class="patti-count-btn bet-info">Even</button>
								 <div id="sid22" class="positive">0</div>
							</div>
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{data.t2.22.rate}}</b></div>								
								<button type="button" id="todd" class="patti-count-btn bet-info">Odd</button>
								<div id="sid23" class="positive">0</div>
							</div>
						</div>
						<div class="row px-2">
							<div class="col-sm-12 text-right mt-2">
								<ul class="cont-lenght mb-0">
									<li><span><b>Min:</b> </span>{{data.t2.22.min}}</li>
									<li><span><b>Max:</b> </span>{{data.t2.22.max}}</li>
								</ul>
							</div>
						</div>
						<div class="row pl-3 pr-3 mt-3">
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{data.t2.23.rate}}</b></div>								
								 <button type="button" id="tred" class="patti-count-btn bet-info suspended">
									<img src="../../images/cards/ccard-1.png" width="40" class="img-fluid" />
								  </button>
								 <div id="sid24" class="positive">0</div>
							</div>
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{data.t2.24.rate}}</b></div>								
								  <button type="button" id="tblack" class="patti-count-btn bet-info suspended">
									<img src="../../images/cards/ccard-2.png" width="40" class="img-fluid" />
								  </button>
								 <div id="sid25" class="positive">0</div>
							</div>
						</div>
						<div class="row px-2">
							<div class="col-sm-12 text-right mt-2">
								<ul class="cont-lenght mb-0">
									<li><span><b>Min:</b> </span>{{data.t2.24.min}}</li>
									<li><span><b>Max:</b> </span>{{data.t2.24.max}}</li>
								</ul>
							</div>
						</div>
					</div>
				</div>
			</div>




		<!--	<div class="form-row mt-2">
				<div class="col-sm-6">
					<div class="paati-seven-cont py-2">
						<h5 class="text-center">DRAGON 12.00</h5>						
						<ul class="card-list p-0">
							<li class="suspended">
								<img src="../../images/cards/casino/1.jpg" width="45" />
								<span>0</span>
							</li>
							<li class="suspended">
								<img src="../../images/cards/casino/2.jpg" width="45" />
								<span>0</span>
							</li>
							<li class="suspended">
								<img src="../../images/cards/casino/5.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/2.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/3.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/2.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/1.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/1.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/2.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/5.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/2.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/3.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/2.jpg" width="45" />
								<span>0</span>
							</li>
						</ul>
						<div class="row px-2">
							<div class="col-sm-12 text-right mt-2">
								<ul class="cont-lenght mb-0">
									<li><span><b>Min:</b> </span>100</li>
									<li><span><b>Max:</b> </span>300000</li>
								</ul>
							</div>
						</div>
					</div>
				</div>


				<div class="col-sm-6">
					<div class="paati-seven-cont py-2">
						<h5 class="text-center">TIGER 12.00</h5>						
						<ul class="card-list p-0">
							<li class="suspended">
								<img src="../../images/cards/casino/1.jpg" width="45" />
								<span>0</span>
							</li>
							<li class="suspended">
								<img src="../../images/cards/casino/2.jpg" width="45" />
								<span>0</span>
							</li>
							<li class="suspended">
								<img src="../../images/cards/casino/5.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/2.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/3.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/2.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/1.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/1.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/2.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/5.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/2.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/3.jpg" width="45" />
								<span>0</span>
							</li>
							<li>
								<img src="../../images/cards/casino/2.jpg" width="45" />
								<span>0</span>
							</li>
						</ul>
						<div class="row px-2">
							<div class="col-sm-12 text-right mt-2">
								<ul class="cont-lenght mb-0">
									<li><span><b>Min:</b> </span>100</li>
									<li><span><b>Max:</b> </span>300000</li>
								</ul>
							</div>
						</div>
					</div> -->
				</div>
			</div>
			
</script>

<script id="dt20oddsresulthandler" type="text/x-handlebars-template">
			{{#if_eq result.0.winner "1"}}  											
				<span class="ball-runs playera last-result" onclick="resultDeatil({{result.0.mid}})" >D</span> 
 			{{else}}
				<span class="ball-runs playerb last-result"  onclick="resultDeatil({{result.0.mid}})">T</span>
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
			
		
				<div class="coupon-card" id="vdtdiv"></div>		
				
				<!--Newly Added-->
				
				<!--Newly Added-->
				<div class="fancy-marker-title pb-5 mt-2">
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
	getMyProfit();
	getAddminBet();
	loadHtml();
	

	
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
				url:'<s:url value="https://client-api.kalyanexch.com/casino/dt20ResultOpen"/>',
				success: function(jsondata, textStatus, xhr) {
					if(xhr.status == 200){ 		
						 var result = JSON.parse(jsondata);
						$("#last-result").html('');
						var source   = $("#dt20oddsresulthandler").html();
				    	  var template = Handlebars.compile(source);
				    	  $("#last-result").append( template({result:result}) );
				    	 	
					      }
			}
		});
	  
}

		
function loadHtml(){

	$.ajax({
				type:'GET',
				url:'https://client-api.kalyanexch.com/casino/dt20DataOpen',
				success: function(jsondata, textStatus, xhr) {
					
					if(xhr.status == 200){ 		
						var data1 = JSON.parse(jsondata);
						var data =data1.data;
						 $("#vdtdiv").html('');
							 var source   = $("#vdtoddshandler").html();
						     var template = Handlebars.compile(source);
						     $("#vdtdiv").append( template({data:data}) );
						    
                            }
			}
		});
	  
}    

function repateData(){

	$.ajax({
				type:'GET',
				url:'https://client-api.kalyanexch.com/casino/dt20DataOpen',
				success: function(jsondata, textStatus, xhr) {
					
				if(xhr.status == 200){ 		
						var data1 = JSON.parse(jsondata);
						var data =data1.data;
						

					       
					 	if(data.t1[0].C1 == ""){
							$("#vluckycard1").attr('src', '../../images/backcover.png');
							  $("#cardc1text").val('')
							}else{
								if($("#cardc1text").val().trim().length<1){

			
									 var imageUrl = '/images/cards/' + data.t1[0].C1 + '.png'; // Construct the image URL
							        $("#vluckycard1").attr('src', imageUrl);
							}else{
								    var imageUrl = '/images/cards/' + data.t1[0].C1 + '.png'; // Construct the image URL
						            $("#vluckycard1").attr('src', imageUrl);
								}
								$("#cardc1text").val(data.t1[0].C1)
						}

					



						
						if(parseInt(data.t1[0].autotime) <3){
								$(".patti-count-btn").addClass("suspended")
								$(".patti-count-btn").addClass("suspended")
								
								}else{
									$(".patti-count-btn").removeClass("suspended")
									$(".patti-count-btn").removeClass("suspended")
									
									
									}
							
						     
							 if(parseInt(data.t1[0].autotime)== 0){
								$(".digits").html('GO!!');
								$(".digits").removeClass('active');
								
								
							 }else{
                                  
								 $(".digits").html(data.t1[0].autotime);
								 $(".digits").addClass('active');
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
			//url:'<s:url value="/api/getMyProfitVDT20/"/>'+$("#roundid").val(),
			url:expo_base_url+'/api/getMyProfitVDT20/'+$("#roundid").val()+"/"+${user.usertype}+"/"+${user.id},
			
			success: function(jsondata, textStatus, xhr) {
				if(xhr.status == 200)
				{
					  var data = jsondata;
					  $("#sid1").html(jsondata.pnl1);
					  $("#sid2").html(jsondata.pnl2);
		  	          $("#sid3").html(jsondata.pnl3);
		  	          $("#sid4").html(jsondata.pnl4);
		  	          $("#sid5").html(jsondata.pnl5);
		  	          $("#sid6").html(jsondata.pnl6);
		  	          $("#sid7").html(jsondata.pnl7);
		  	          $("#sid8").html(jsondata.pnl8);

		  	          $("#sid22").html(jsondata.pnl22);
		  	          $("#sid23").html(jsondata.pnl23);
		  	          $("#sid24").html(jsondata.pnl24);
		  	          $("#sid25").html(jsondata.pnl25);
						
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
 

</script>
<jsp:include page="resultdetail.jsp" />

<jsp:include page="handlebars.jsp" />
