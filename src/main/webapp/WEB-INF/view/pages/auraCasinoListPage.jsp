  <%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib prefix="s" uri="http://www.springframework.org/tags"%>
  

  <div class="row no-gutters details-box ">
    <div class="col-md-12">
       <div>
		<div class="listing-grid">
			<div class="detail-row">
			<h2>Aura Casino</h2>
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
			url:'<s:url value="/api/admin/aura-table-list"/>',
		success: function(jsondata, textStatus, xhr) {
			var data1 = JSON.parse(jsondata);
			var data =data1.data;
			$.each(data, function(key,value){
	
                
               $('#eventlist').append('<div class="col-md-2 m-b-30 div-figure" style="margin-top: 10px;"><div style="margin-top: 10px;"><a href="<s:url value="/auraCasinoDetilaD/'+value.game_id+'/'+value.match_id+'"/>"><img class="img-fluid" style="width: 220px;height: 140px;"  src="<s:url value="'+value.thumb+'"/>"></a></div></div>')
			 });
			
		}
	});
}

</script>