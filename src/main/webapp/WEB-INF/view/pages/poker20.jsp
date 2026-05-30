<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="s"%>


<!-- The core Firebase JS SDK is always required and must be listed first -->
<script src="https://www.gstatic.com/firebasejs/7.16.0/firebase.js"></script>
<script src="https://www.gstatic.com/firebasejs/7.16.0/firebase-analytics.js"></script>

<script id="vluckyoddshandler" type="text/x-handlebars-template">
<input type="hidden" value="{{data.t1.0.C1}}" id="cardc1text">


<input type="hidden" id="roundid" value="">
<div class="game-heading rounded-right-2">
					<span class="card-header-title">Poker 20  
						<small class="teenpatti-rules" data-toggle="modal" data-target="#modalrulesteenpatti"><u></u></small>
					</span>
					<span class="round-id">
                        Round ID:
                        <span id="roundid_span"></span>
                    </span>
				</div>

<div class="score-panel">
					<div class="lucky7-screen">
						<iframe _ngcontent-hnv-c80="" width="100%" height="420" style="border: 0px;" src="https://alpha-n.qnsports.live/route/raj.php?id=3052"></iframe>
				<!--		<iframe _ngcontent-hnv-c80="" width="100%" height="420" style="border: 0px;" src="http://cricexch.live/video/dragontiger"></iframe>
			-->
					</div>
				</div>
<div id="oddsdata">
</div>


</script>


<script id="oddsHandler" type="text/x-handlebars-template">
<input type="hidden" value="{{jdata.t1.0.C1}}" id="cardc1text">
<input type="hidden" value="{{jdata.t1.0.C2}}" id="cardc2text">

<input type="hidden" id="roundid" value="{{jdata.t1.0.mid}}">

			
            <div class="paati-seven-cont py-2 mt-2">
				<div class="pl-3 pr-3">
					<div class="row mt-2">
						<div class="col-md-6">
							<div class="row">
								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.0.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.0.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.0.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>
								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.2.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.2.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.2.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>
								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.4.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.4.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.4.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>

								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.6.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.6.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.6.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>
								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.8.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.8.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.8.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>
								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.10.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.10.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.10.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>


								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.12.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.12.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.12.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>
								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.14.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.14.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.14.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>
								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.16.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.16.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.16.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>
								


								
							</div>
						</div>



		<div class="col-md-6">
							<div class="row">
								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.1.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.1.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.1.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>
								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.3.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.3.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.3.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>
								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.5.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.5.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.5.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>

								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.7.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.7.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.7.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>
								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.9.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.9.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.9.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>
								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.11.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.11.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.11.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>


								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.13.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.13.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.13.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>
								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.15.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.15.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.15.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>
								<div class="col-sm-4 sm-mb-2 text-center">
									<div class="mb-2"><b>{{jdata.t2.17.nation}}</b></div>								
									{{#if_eq jdata.t1.0.autotime "0"}}  	
									  <button type="button" id="dragon" class="patti-count-btn bet-info suspended">{{jdata.t2.15.rate}}</button>
									{{else}}
									  <button type="button" id="dragon" class="patti-count-btn bet-info">{{jdata.t2.17.rate}}</button>
									{{/if_eq}}	
										<div id="sid2" class="positive">0</div>
								</div>
								


								
							</div>
						</div>

<!--
						<div class="col-sm-3 pair-block text-center">
							<div class="mb-2"><b>{{jdata.t2.3.rate}}</b></div>									
								{{#if_eq jdata.t1.0.autotime "0"}}  	
								 <button type="button" id="pair" class="patti-count-btn bet-info suspended">PAIR</button>
								{{else}}
								  <button type="button" id="pair" class="patti-count-btn bet-info">PAIR</button>
								{{/if_eq}}
							<div id="sid4" class="positive">0</div>
							</div>						
					</div>-->
				</div>
				<div class="row px-2">
					<div class="col-sm-12 text-right mt-2">
						<ul class="cont-lenght mb-0">
							<li><span><b>Min:</b> </span>{{jdata.t2.0.min}}</li>
							<li><span><b>Max:</b> </span>{{jdata.t2.0.max}}</li>
						</ul>
					</div>
				</div>
			</div>

<!--
			<div class="form-row mt-2">
				<div class="col-sm-6">
					<div class="paati-seven-cont py-2">
						<h5 class="text-center">DRAGON</h5>
						<div class="row pl-3 pr-3">
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{jdata.t2.4.rate}}</b></div>								
								{{#if_eq jdata.t1.0.autotime "0"}}  	
								  <button type="button" id="deven" class="patti-count-btn bet-info">Even</button>
								{{else}}
								  <button type="button" id="deven" class="patti-count-btn bet-info">Even</button>
								{{/if_eq}}	
									<div id="sid5" class="positive">0</div>
							</div>
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{jdata.t2.5.rate}}</b></div>								
								{{#if_eq jdata.t1.0.autotime "0"}}  	
								  <button type="button" id="dodd" class="patti-count-btn bet-info">Odd</button>
								{{else}}
								  <button type="button" id="dodd" class="patti-count-btn bet-info">Odd</button>
								{{/if_eq}}	
									<div id="sid6" class="positive">0</div>
							</div>
						</div>
						<div class="row px-2">
							<div class="col-sm-12 text-right mt-2">
								<ul class="cont-lenght mb-0">
									<li><span><b>Min:</b> </span>{{jdata.t2.5.min}}</li>
									<li><span><b>Max:</b> </span>{{jdata.t2.5.max}}</li>
								</ul>
							</div>
						</div>
						<div class="row pl-3 pr-3 mt-3">
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{data.t2.6.rate}}</b></div>								
								{{#if_eq jdata.t1.0.autotime "0"}}  	
								  <button type="button" id="dred" class="patti-count-btn bet-info suspended">
									<img src="../../images/cards/ccard-1.png" width="40" class="img-fluid" />
								  </button>
								{{else}}
								  <button type="button" id="dred" class="patti-count-btn bet-info">
									<img src="../../images/cards/ccard-1.png" width="40" class="img-fluid" />
								  </button>
								{{/if_eq}}	
									<div id="sid7" class="positive">0</div>
							</div>
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{data.t2.7.rate}}</b></div>								
								{{#if_eq jdata.t1.0.autotime "0"}}  	
								  <button type="button" id="dblack" class="patti-count-btn bet-info suspended">
									<img src="../../images/cards/ccard-2.png" width="40" class="img-fluid" />
								  </button>
								{{else}}
								  <button type="button" id="dblack" class="patti-count-btn bet-info">
									<img src="../../images/cards/ccard-2.png" width="40" class="img-fluid" />
								  </button>
								{{/if_eq}}	
									<div id="sid8" class="positive">0</div>
							</div>
						</div>
						<div class="row px-2">
							<div class="col-sm-12 text-right mt-2">
								<ul class="cont-lenght mb-0">
									<li><span><b>Min:</b> </span>{{jdata.t2.7.min}}</li>
									<li><span><b>Max:</b> </span>{{jdata.t2.7.max}}</li>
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
								<div class="mb-2"><b>{{jdata.t2.21.rate}}</b></div>								
								{{#if_eq jdata.t1.0.autotime "0"}}  	
								  <button type="button" id="teven" class="patti-count-btn bet-info">Even</button>
								{{else}}
								  <button type="button" id="teven" class="patti-count-btn bet-info">Even</button>
								{{/if_eq}}	
									<div id="sid22" class="positive">0</div>
							</div>
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{jdata.t2.22.rate}}</b></div>								
								{{#if_eq jdata.t1.0.autotime "0"}}  	
								  <button type="button" id="todd" class="patti-count-btn bet-info">Odd</button>
								{{else}}
								  <button type="button" id="todd" class="patti-count-btn bet-info">Odd</button>
								{{/if_eq}}	
									<div id="sid23" class="positive">0</div>
							</div>
						</div>
						<div class="row px-2">
							<div class="col-sm-12 text-right mt-2">
								<ul class="cont-lenght mb-0">
									<li><span><b>Min:</b> </span>{{jdata.t2.22.min}}</li>
									<li><span><b>Max:</b> </span>{{jdata.t2.22.max}}</li>
								</ul>
							</div>
						</div>
						<div class="row pl-3 pr-3 mt-3">
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{jdata.t2.23.rate}}</b></div>								
								{{#if_eq jdata.t1.0.autotime "0"}}  	
								  <button type="button" id="tred" class="patti-count-btn bet-info suspended">
									<img src="../../images/cards/ccard-1.png" width="40" class="img-fluid" />
								  </button>
								{{else}}
								  <button type="button" id="tred" class="patti-count-btn bet-info">
									<img src="../../images/cards/ccard-1.png" width="40" class="img-fluid" />
								  </button>
								{{/if_eq}}	
									<div id="sid24" class="positive">0</div>
							</div>
							<div class="col-sm-6 sm-mb-2 text-center">
								<div class="mb-2"><b>{{jdata.t2.24.rate}}</b></div>								
								{{#if_eq jdata.t1.0.autotime "0"}}  	
								  <button type="button" id="tblack" class="patti-count-btn bet-info suspended">
									<img src="../../images/cards/ccard-2.png" width="40" class="img-fluid" />
								  </button>
								{{else}}
								  <button type="button" id="tblack" class="patti-count-btn bet-info">
									<img src="../../images/cards/ccard-2.png" width="40" class="img-fluid" />
								  </button>
								{{/if_eq}}	
									<div id="sid25" class="positive">0</div>
							</div>
						</div>
						<div class="row px-2">
							<div class="col-sm-12 text-right mt-2">
								<ul class="cont-lenght mb-0">
									<li><span><b>Min:</b> </span>{{jdata.t2.24.min}}</li>
									<li><span><b>Max:</b> </span>{{jdata.t2.24.max}}</li>
								</ul>
							</div>
						</div>
					</div>
				</div>
			</div>




		
				</div>
			</div>
 			
		-->			 		
				
</script>


<script id="poker20sresulthandler" type="text/x-handlebars-template">
	

		    {{#if_eq result.0.result "11"}}  											
				<span class="ball-runs playera last-result" onclick="resultDetailLiveCasino({{result.0.mid}})" >A</span> 
 			{{/if_eq}}

  			{{#if_eq result.0.result "21"}}  											
				<span class="ball-runs playera last-result" onclick="resultDetailLiveCasino({{result.0.mid}})" >B</span> 
 			{{/if_eq}}

  			{{#if_eq result.0.result "0"}}  											
				<span class="ball-runs playera last-result" onclick="resultDetailLiveCasino({{result.0.mid}})" >T</span> 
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
	getMyProfit();
	getAddminBet();
	loadHtml();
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
						url:'<s:url value="https://casino.rolex247.net/betfair_api/casino/result/meta-poker20"/>',
						success: function(jsondata, textStatus, xhr) {
							if(xhr.status == 200){ 		
								
								$("#last-result").html('');
								var source   = $("#poker20sresulthandler").html();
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
						//url:'<s:url value="/api/DT20Data/"/>',
						url:'https://casino.rolex247.net/betfair_api/casino/data/meta-poker20',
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
						url:'https://casino.rolex247.net/betfair_api/casino/data/meta-poker20',
						success: function(jsondata, textStatus, xhr) {
							if(xhr.status == 200){ 		
								
								
								          $("#roundid").val(jsondata.t1[0]['mid'])
								     	 $("#roundid_span").html(jsondata.t1[0]['mid'])
											
								     	 if(parseInt(jsondata.t1[0].autotime) <4){
											  $(".patti-count-btn").addClass("suspended")
											  
										    }else{
										    	$(".patti-count-btn").removeClass("suspended")
												 
												      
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
		setInterval(function(){dataRepete()},3000)
		
</script>
<jsp:include page="resultdetail.jsp" />

<jsp:include page="handlebars.jsp" />