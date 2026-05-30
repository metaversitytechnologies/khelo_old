<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="s"%>

<!-- The core Firebase JS SDK is always required and must be listed first -->
<script src="https://www.gstatic.com/firebasejs/7.16.0/firebase.js"></script>
<script
	src="https://www.gstatic.com/firebasejs/7.16.0/firebase-analytics.js"></script>

<script id="oddshandler" type="text/x-handlebars-template">
<input type="hidden" value="{{data.t1.0.C1}}" id="cardc1text">
<input type="hidden" value="{{data.t1.0.C2}}" id="cardc2text">
<input type="hidden" value="{{data.t1.0.C2}}" id="cardc3text">


<input type="hidden" id="roundid" value="{{data.t1.0.mid}}">
<div class="game-heading rounded-right-2">
					<span class="card-header-title">Dragon Tiger Lion &nbsp; 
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
							<div class="title text-center">Dragon Tiger Lion</div>
							<div class="card-box amar-akbar-card-row">
<div class="card-1">
	<div class="card-title">
		Dragon
	</div>
	<div id="vluckycard" class="card-wrap">
											<img src="../../images/backcover.png" width="70" id="vluckycard1"  />
										
									</div>	
</div>
								
<div class="card-2">
	<div class="card-title">
		Tiger
	</div>
	<div id="vluckycard" class="card-wrap">
											<img src="../../images/backcover.png" width="70" id="vluckycard2"  />
										
									</div>	
</div>
<div class="card-3">
	<div class="card-title">
		Lion
	</div>
<div id="vluckycard" class="card-wrap">
											<img src="../../images/backcover.png" width="70" id="vluckycard3"  />
										
									</div>	

</div>
													
							</div>
								<div id="holder">
									<div class="digits active">{{data.t1.0.autotime}}</div>
								</div>
						</div>						
					</div>
				</div>

				
				<div class="result-table-dragon-tiger-lion">
					<div class="left-col">
						<div class="table-row-col">
	
							<div class="col"></div>
							<div class="col dragon-table-col-clr">Dragon</div>
							<div class="col dragon-table-col-clr">Tiger</div>
							<div class="col dragon-table-col-clr">Lion</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col">Winner</div>
							<div class="col dragon-table-col-clr ">{{data.t2.0.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.18.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.36.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col">Balck</div>
							<div class="col dragon-table-col-clr ">{{data.t2.1.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.19.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.37.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col">Red</div>
							<div class="col dragon-table-col-clr ">{{data.t2.2.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.20.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.38.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col">Odd</div>
							<div class="col dragon-table-col-clr ">{{data.t2.3.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.21.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.39.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col">Even</div>
							<div class="col dragon-table-col-clr ">{{data.t2.4.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.22.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.40.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col"><img src="https://g1ver.sprintstaticdata.com/v40/static/front/img/cards/A.png" style="height: 35px;vertical-align: middle;" alt=""></div>
							<div class="col dragon-table-col-clr ">{{data.t2.5.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.23.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.41.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col"><img src="https://g1ver.sprintstaticdata.com/v40/static/front/img/cards/2.png" style="height: 35px;vertical-align: middle; alt=""></div>
							<div class="col dragon-table-col-clr ">{{data.t2.6.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.24.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.42.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col"><img src="https://g1ver.sprintstaticdata.com/v40/static/front/img/cards/3.png" style="height: 35px;vertical-align: middle; alt=""></div>
							<div class="col dragon-table-col-clr ">{{data.t2.7.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.25.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.43.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col"><img src="https://g1ver.sprintstaticdata.com/v40/static/front/img/cards/4.png" style="height: 35px;vertical-align: middle; alt=""></div>
							<div class="col dragon-table-col-clr ">{{data.t2.8.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.26.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.44.rate}}</div>
						</div>
					</div>
					<div class="right-col">
						<div class="table-row-col">
	
							<div class="col"></div>
							<div class="col dragon-table-col-clr">Dragon</div>
							<div class="col dragon-table-col-clr">Tiger</div>
							<div class="col dragon-table-col-clr">Lion</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col"><img src="https://g1ver.sprintstaticdata.com/v40/static/front/img/cards/5.png" style="height: 35px;vertical-align: middle; alt=""></div>
							
							<div class="col dragon-table-col-clr ">{{data.t2.9.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.27.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.45.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col"><img src="https://g1ver.sprintstaticdata.com/v40/static/front/img/cards/6.png" style="height: 35px;vertical-align: middle; alt=""></div>
							
							<div class="col dragon-table-col-clr ">{{data.t2.10.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.28.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.46.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col"><img src="https://g1ver.sprintstaticdata.com/v40/static/front/img/cards/7.png" style="height: 35px;vertical-align: middle; alt=""></div>
							
							<div class="col dragon-table-col-clr ">{{data.t2.11.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.29.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.47.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col"><img src="https://g1ver.sprintstaticdata.com/v40/static/front/img/cards/8.png" style="height: 35px;vertical-align: middle; alt=""></div>
							<div class="col dragon-table-col-clr ">{{data.t2.12.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.30.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.48.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col"><img src="https://g1ver.sprintstaticdata.com/v40/static/front/img/cards/9.png" style="height: 35px;vertical-align: middle; alt=""></div>
							<div class="col dragon-table-col-clr ">{{data.t2.13.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.31.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.49.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col"><img src="https://g1ver.sprintstaticdata.com/v40/static/front/img/cards/10.png" style="height: 35px;vertical-align: middle; alt=""></div>
							<div class="col dragon-table-col-clr ">{{data.t2.14.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.32.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.50.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col"><img src="https://g1ver.sprintstaticdata.com/v40/static/front/img/cards/J.png" style="height: 35px;vertical-align: middle; alt=""></div>
							<div class="col dragon-table-col-clr ">{{data.t2.15.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.33.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.51.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col"><img src="https://g1ver.sprintstaticdata.com/v40/static/front/img/cards/Q.png" style="height: 35px;vertical-align: middle; alt=""></div>
							<div class="col dragon-table-col-clr ">{{data.t2.16.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.34.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.52.rate}}</div>
						</div>
						<div class="table-row-col row-h">
	
							<div class="col"><img src="https://g1ver.sprintstaticdata.com/v40/static/front/img/cards/K.png" style="height: 35px;vertical-align: middle; alt=""></div>
							<div class="col dragon-table-col-clr ">{{data.t2.17.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.35.rate}}</div>
							<div class="col dragon-table-col-clr ">{{data.t2.53.rate}}</div>
						</div>
					</div>
				</div>
				</div>
			</div>



			
</script>

<script id="resulthandler" type="text/x-handlebars-template">
			{{#if_eq result.0.winner "1"}}  											
				<span class="ball-runs playera last-result" onclick="resultDeatil({{result.0.mid}})" >D</span> 
 			{{/if_eq}}

			{{#if_eq result.0.winner "2"}}  											
				<span class="ball-runs playera last-result" onclick="resultDeatil({{result.0.mid}})" >T</span> 
 			{{/if_eq}}


			{{#if_eq result.0.winner "3"}}  											
				<span class="ball-runs playera last-result" onclick="resultDeatil({{result.0.mid}})" >L</span> 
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
	
	getMyProfit();
	getAddminBet();
	loadHtml();
	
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
						url:'<s:url value="https://client-api.kalyanexch.com/casino/dtl20ResultOpen"/>',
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
						url:'https://client-api.kalyanexch.com/casino/dtl20DataOpen',
						success: function(jsondata, textStatus, xhr) {
							
							if(xhr.status == 200){ 		
								var data1 = JSON.parse(jsondata);
								var data =data1.data;
								 $("#tablediv").html('');
									 var source   = $("#oddshandler").html();
								     var template = Handlebars.compile(source);
								     $("#tablediv").append( template({data:data}) );
								    
                                    }
					}
				});
			  
		}
			


		function repateData(){

			$.ajax({
						type:'GET',
						url:'https://client-api.kalyanexch.com/casino/dtl20DataOpen',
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

								if(data.t1[0].C2 == ""){
									$("#vluckycard2").attr('src', '../../images/backcover.png');
									  $("#cardc2text").val('')
									}else{
										if($("#cardc2text").val().trim().length<1){
	
											 var imageUrl = '/images/cards/' + data.t1[0].C2 + '.png'; // Construct the image URL
										     $("#vluckycard2").attr('src', imageUrl);
									}else{
										 var imageUrl = '/images/cards/' + data.t1[0].C2 + '.png'; // Construct the image URL
									     $("#vluckycard2").attr('src', imageUrl);
										
										}
										$("#cardc2text").val(data.t1[0].C2)
								}



								if(data.t1[0].C3 == ""){
									$("#vluckycard3").attr('src', '../../images/backcover.png');
									  $("#cardc3text").val('')
									}else{
										if($("#cardc3text").val().trim().length<1){
	
											var imageUrl = '/images/cards/' + data.t1[0].C3 + '.png'; // Construct the image URL
										     $("#vluckycard3").attr('src', imageUrl);
									}else{
										var imageUrl = '/images/cards/' + data.t1[0].C3 + '.png'; // Construct the image URL
									     $("#vluckycard3").attr('src', imageUrl);
										
										}
										$("#cardc3text").val(data.t1[0].C3)
								}

								
								if(parseInt(data.t1[0].autotime) <3){
										$(".dragon-table-col-clr").addClass("suspend")
										$(".dragon-table-col-clr").addClass("suspend")
										
										}else{
											$(".dragon-table-col-clr").removeClass("suspend")
											$(".dragon-table-col-clr").removeClass("suspend")
											
											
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
 

</script>
<jsp:include page="resultdetail.jsp" />

<jsp:include page="handlebars.jsp" />