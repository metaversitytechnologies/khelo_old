  <%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags"%>
  

  <div class="row no-gutters details-box ">
    <div class="col-md-12">
       <div>
		<div class="listing-grid">
			<div class="detail-row">
			<h2>Virtual Casino</h2>
				
			<div class="row m-t-20" id="eventlist">
			
		</div>
		</div>
	  </div>
	</div>
  </div>
</div>

<script>

	$(document).ready(function(){
		getActiveEventListBySportId();
		
	});
  function getActiveEventListBySportId()
  { 
        $("#eventlist").html('');
		$.ajax({
 			url:'<s:url value="/api/getActiveVirtualCasinoList"/>',
			success: function(jsondata, textStatus, xhr) {

				$.each(jsondata, function(key,value){
                    var betlock="";
                    if(${user.usertype} == 4){
                    	if(value.betLock == true){

                         	betlock =	'<button  onclick="matchbetUnLock('+value.tableId+')" class="btn btn-success" id="matchbetUnLock">Bet UnLock </button>';
                         }else{
                         	betlock = '<button  onclick="matchbetLock('+value.tableId+')" id="matchbetLock" class="btn btn-success">Bet Lock </button>';
                         }
                        }
                  
                        

                    $('#eventlist').append('<div class="col-md-4 m-b-30 div-figure" style="margin-top: 10px;"><div>'+betlock+'</div><div style="margin-top: 10px;"><a href="<s:url value="/casino/'+value.tablename+'/'+value.tableId+'"/>"><img class="img-fluid" style="width: 400px;height: 250px;"  src="<s:url value="'+value.image+'"/>"></a></div></div>')
				 });
				
  		}
  	});
  } 

  function matchbetLock(eventId){
  	
		$.ajax({
	   			type:'POST',
	   			url:'<s:url value="/api/betLockMatch"/>',
	   			data: JSON.stringify({eventId:eventId}),
	   			contentType:"application/json; charset=utf-8",
	  			success: function(jsondata, textStatus, xhr) {
	    				if(xhr.status == 200)
	    				{   
	    					showMessage(jsondata.message,jsondata.type,jsondata.title);
	    					getActiveEventListBySportId();
	   					}else{
	   						showMessage(jsondata.message,jsondata.type,jsondata.title);
	   					}
	    		}
	
	 });
}


  function matchbetUnLock(eventId){
	  	
		$.ajax({
	   			type:'POST',
	   			url:'<s:url value="/api/betUnLockMatch"/>',
	   			data: JSON.stringify({eventId:eventId}),
	   			contentType:"application/json; charset=utf-8",
	  			success: function(jsondata, textStatus, xhr) {
	    				if(xhr.status == 200)
	    				{   
	    					showMessage(jsondata.message,jsondata.type,jsondata.title);
	    					getActiveEventListBySportId();
	   					}else{
	   						showMessage(jsondata.message,jsondata.type,jsondata.title);
	   					}
	    		}
	
	 });
}

</script>



