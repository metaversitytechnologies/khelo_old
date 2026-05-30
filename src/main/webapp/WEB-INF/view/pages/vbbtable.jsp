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
<input type="hidden" value="{{data.t1.0.C3}}" id="cardc3text">
<input type="hidden" value="{{data.t1.0.C4}}" id="cardc4text">
<input type="hidden" value="{{data.t1.0.C5}}" id="cardc5text">
<input type="hidden" value="{{data.t1.0.C6}}" id="cardc6text">

<input type="hidden" id="roundid" value="{{data.t1.0.mid}}">
<div class="game-heading rounded-right-2">
					<span class="card-header-title">1 BOLLYWOOD TABLE &nbsp; 
						<small class="teenpatti-rules" data-toggle="modal" data-target="#modalrulesteenpatti"><u>Rules</u></small>
					</span>
					<span class="round-id">
                        Round ID:
                        <span id="roundid_span">{{data.t1.0.mid}}</span>
                        | Min: <span>{{data.t1.0.min}}</span>
                        | Max: <span>{{data.t1.0.max}}</span>
					</span>
				</div>
				<div class="score-panel casino-bg-clr">
					<div class="videostream bolly-pb">
						<div class="showcards">
							<div class="title text-center">BOLLYWOOD TABLE</div>
							
							<div id="holder">
								<div class="digits active">{{data.t1.0.autotime}}</div>
							</div>
						</div>
					</div>
					<div class="bollywood-card-box-row">
					<div class="card-box">
												<div id="vbwtablecard" class="card-wrap">
													{{#if_eq data.t1.0.C1 ""}}  											
														<img src="../../images/backcover.png" width="70" class="vbwtablecard" />
													{{else}}
														<img  src="<s:url value="/images/cards/{{data.t1.0.C1}}.png"/>" width="70" class="vbwtablecard" />
													{{/if_eq}}
												</div>	
											
					                    </div>
										</div>
				</div>
			</div>
			

<div class="paati-seven-cont-part-3 mb-2 mt-2 p-3 pb-0">
				<div class="form-row">
					<div class="col-md-4">   
						<div class="text-center">
							<div class="mb-1 aaa-title"><span>A.</span> Don</div>
							<div class="aaa-button clearfix patti-count-btn bet-info suspended" id="don">
								<button class="back">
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
							<div class="mb-1 aaa-title"><span>B.</span> Amer Akbar Anthony</div>
							<div class="aaa-button clearfix patti-count-btn bet-info suspended" id="aaa">
								<button class="back">
									<span class="odd">{{data.t2.1.rate}}</span>
								</button> 
								<button class="lay">
									<span class="odd">{{data.t2.1.layrate}}</span>
								</button>
							</div>
							<div style="color: black; font-weight: 700;"  id="sid2">0</div>
						</div>                
					</div>
					<div class="col-md-4">   
						<div class="text-center">
							<div class="mb-1 aaa-title"><span>C.</span> Sahib Bibi Aur Ghulam</div>
							<div class="aaa-button clearfix patti-count-btn bet-info suspended" id="sbag">
								<button class="back">
									<span class="odd">{{data.t2.2.rate}}</span>
								</button> 
								<button class="lay">
									<span class="odd">{{data.t2.2.layrate}}</span>
								</button>
							</div>
							<div style="color: black; font-weight: 700;"  id="sid3">0</div>
						</div>                
					</div>
				</div>
				<div class="form-row mt-2">
					<div class="col-md-4">   
						<div class="text-center">
							<div class="mb-1 aaa-title"><span>D.</span> Dharam Veer</div>
							<div class="aaa-button clearfix patti-count-btn bet-info suspended" id="dv">
								<button class="back">
									<span class="odd">{{data.t2.3.rate}}</span>
								</button> 
								<button class="lay">
									<span class="odd">{{data.t2.3.layrate}}</span>
								</button>
							</div>
							<div style="color: black; font-weight: 700;"  id="sid4">0</div>
						</div>                
					</div>
					<div class="col-md-4">   
						<div class="text-center">
							<div class="mb-1 aaa-title"><span>E.</span> Kis KisKo Praar Karoon</div>
							<div class="aaa-button clearfix patti-count-btn bet-info suspended" id="kkkpk">
								<button class="back">
									<span class="odd">{{data.t2.4.rate}}</span>
								</button> 
								<button class="lay">
									<span class="odd">{{data.t2.4.layrate}}</span>
								</button>
							</div>
							<div style="color: black; font-weight: 700;"  id="sid5">0</div>
						</div>                
					</div>
					<div class="col-md-4">   
						<div class="text-center">
							<div class="mb-1 aaa-title"><span>F.</span> Ghulam</div>
							<div class="aaa-button clearfix patti-count-btn bet-info suspended" id="ghulam">
								<button class="back">
									<span class="odd">{{data.t2.5.rate}}</span>
								</button> 
								<button class="lay">
									<span class="odd">{{data.t2.5.layrate}}</span>
								</button>
							</div>
							<div style="color: black; font-weight: 700;"  id="sid6">0</div>
						</div>                
					</div>
				</div>
				<div class="form-row px-2 mt-2">
					<div class="col-sm-12 text-right">
						<ul class="cont-lenght mb-0">
							<li><span><b>Min:</b> </span>{{data.t2.0.min}}</li>
							<li class="pr-0"><span><b>Max:</b> </span>{{data.t2.0.max}}</li>
						</ul>
					</div>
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
			
			{{#if_eq result.0.winner "4"}}  											
				<span class="ball-runs playera last-result" onclick="resultDeatil({{result.0.mid}})" >D</span> 
 			{{/if_eq}}

			{{#if_eq result.0.winner "5"}}  											
				<span class="ball-runs playera last-result" onclick="resultDeatil({{result.0.mid}})" >E</span> 
 			{{/if_eq}}

			{{#if_eq result.0.winner "6"}}  											
				<span class="ball-runs playera last-result" onclick="resultDeatil({{result.0.mid}})" >F</span> 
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
			
			 
				<div class="coupon-card" id="tp20div"></div>
				
				
				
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



var starCountRefResult = secondaryApp.database().ref(vbwtbldata+"/result");
starCountRefResult.on('value', (snapshot) =>{
    const result = snapshot.val();
   
	$("#last-result").html('');
	var source   = $("#resulthandler").html();
	  var template = Handlebars.compile(source);
	  $("#last-result").append( template({result:result}) );
	  
  });


		
	    
	 


		
		function loadHtml(){
				
			$.ajax({
						type:'GET',
						url:'https://virtual.kalyanexch.com/casautomation/GetData/bwdtblData',
						success: function(jsondata, textStatus, xhr) {
							if(xhr.status == 200){ 		
								var data1 = JSON.parse(jsondata);
								var data =data1.data;
								 $("#tp20div").html('');
									 var source   = $("#oddshandler").html();
								     var template = Handlebars.compile(source);
								     $("#tp20div").append( template({data:data}) );

                                    }
					}
				});
			  
		}


		function repateData(){
			
			$.ajax({
						type:'GET',
						url:'https://virtual.kalyanexch.com/casautomation/GetData/bwdtblData',
						success: function(jsonObject, textStatus, xhr) {
							if(xhr.status == 200){ 		
								var data1 = JSON.parse(jsonObject);
								var data =data1.data;
								marketId =data.t1[0].mid;
								console.log(data.t1[0].autotime)
								$("#roundid").val(data.t1[0].mid)
								$("#roundid_span").html(data.t1[0].mid)
								 if(parseInt(data.t1[0].autotime) <3){
									 $("#don").addClass("suspended")
									  $("#aaa").addClass("suspended")	
									   $("#sbag").addClass("suspended")
									   $("#dv").addClass("suspended")
									    $("#kkkpk").addClass("suspended")
									    $("#ghulam").addClass("suspended")
									     $("#odds").addClass("suspended")
									     $("#dd").addClass("suspended")
									      $("#barati").addClass("suspended")
									       $("#red").addClass("suspended")
									        $("#black").addClass("suspended")
									         $("#card1").addClass("suspended")
									          $("#card2").addClass("suspended")
									           $("#card3").addClass("suspended")

									    
								    }else{
								    	$("#don").removeClass("suspended")
										  $("#aaa").removeClass("suspended")	
										   $("#sbag").removeClass("suspended")
										   $("#dv").removeClass("suspended")
										    $("#kkkpk").removeClass("suspended")
										    $("#ghulam").removeClass("suspended")
										     $("#odds").removeClass("suspended")
										     $("#dd").removeClass("suspended")
										      $("#barati").removeClass("suspended")
										       $("#red").removeClass("suspended")
										        $("#black").removeClass("suspended")
										         $("#card1").removeClass("suspended")
										          $("#card2").removeClass("suspended")
										           $("#card3").removeClass("suspended")

									  }
									
							
								 if(parseInt(data.t1[0].autotime)== 0){
									$(".digits").html('GO!!');
									$(".digits").removeClass('active');
									
									
								 }else{
									 $(".digits").html(data.t1[0].autotime);
									 $(".digits").addClass('active');
								 }
								
								 if(data.t1[0].C1!=""){

										 var imageUrl = '/images/cards/' + data.t1[0].C1 + '.png'; // Construct the image URL
								        $(".vbwtablecard").attr('src', imageUrl);
								       
										}else{
											 $(".digits").html(data.t1[0].autotime);
											 $(".digits").addClass('active');
											
											 $(".vbwtablecard").attr('src', '../../images/backcover.png');
											
										}	

                             }
					}
				});
			  
		}


	
	



function getMyProfit()
{
	
	
		
		$.ajax({
			type:'GET',
		//	url:'<s:url value="/api/getMyProfitVBWTable/"/>'+$("#roundid").val(),
			url:expo_base_url+'/api/getMyProfitVBWTable/'+$("#roundid").val()+"/"+${user.usertype}+"/"+${user.id},
			// url:'http://bm.com/api/getMyProfitVBWTable/'+$("#roundid").val(),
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

					  if(jsondata.pnl8 < 0.00){
						    $("#sid8").removeClass("positive");
						    $("#sid8").addClass("negative");
						  }else{
							$("#sid8").addClass("positive");
	  						$("#sid8").removeClass("negative");
						  }

					  if(jsondata.pnl9 < 0.00){
						    $("#sid9").removeClass("positive");
						    $("#sid9").addClass("negative");
						  }else{
							$("#sid9").addClass("positive");
	  						$("#sid9").removeClass("negative");
						  }


					  if(jsondata.pnl10 < 0.00){
						    $("#sid10").removeClass("positive");
						    $("#sid10").addClass("negative");
						  }else{
							$("#sid10").addClass("positive");
	  						$("#sid10").removeClass("negative");
						  }

					  if(jsondata.pn11 < 0.00){
						    $("#sid11").removeClass("positive");
						    $("#sid11").addClass("negative");
						  }else{
							$("#sid11").addClass("positive");
	  						$("#sid11").removeClass("negative");
						  }
					  if(jsondata.pn11 < 0.00){
						    $("#sid11").removeClass("positive");
						    $("#sid11").addClass("negative");
						  }else{
							$("#sid11").addClass("positive");
	  						$("#sid11").removeClass("negative");
						  }
					  if(jsondata.pn11 < 0.00){
						    $("#sid11").removeClass("positive");
						    $("#sid11").addClass("negative");
						  }else{
							$("#sid11").addClass("positive");
	  						$("#sid11").removeClass("negative");
						  }

					  if(jsondata.pn12 < 0.00){
						    $("#sid12").removeClass("positive");
						    $("#sid12").addClass("negative");
						  }else{
							$("#sid12").addClass("positive");
	  						$("#sid12").removeClass("negative");
						  }

					  if(jsondata.pn13 < 0.00){
						    $("#sid13").removeClass("positive");
						    $("#sid13").addClass("negative");
						  }else{
							$("#sid13").addClass("positive");
	  						$("#sid13").removeClass("negative");
						  }

					  if(jsondata.pn14 < 0.00){
						    $("#sid14").removeClass("positive");
						    $("#sid14").addClass("negative");
						  }else{
							$("#sid14").addClass("positive");
	  						$("#sid14").removeClass("negative");
						  }
					  
					 
					  $("#sid1").html(jsondata.pnl1);
					  $("#sid2").html(jsondata.pnl2);
		  	          $("#sid3").html(jsondata.pnl3);
		  	          $("#sid4").html(jsondata.pnl4);
		  	          $("#sid5").html(jsondata.pnl5);
		  	          $("#sid6").html(jsondata.pnl6);
		  	          $("#sid7").html(jsondata.pnl7);
		  	     	  $("#sid8").html(jsondata.pnl8);
		  	          $("#sid9").html(jsondata.pnl9);
		  	          $("#sid10").html(jsondata.pnl10);
		  	          $("#sid11").html(jsondata.pnl11);
		  	          $("#sid12").html(jsondata.pnl12);
		  	          $("#sid13").html(jsondata.pnl13);
		  	          $("#sid14").html(jsondata.pnl14);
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
