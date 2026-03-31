 <%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/core" prefix = "s" %>
 <div id="page-wrapper">			
            <div class="inner-wrap">
				<div class="row">
					<div class="col-lg-12">
						<h3 class="page-header">Client Login Banner</h3>
						<section class="menu-content">
					
					<form action="/api/admin/updateClientLoginlogoimg" method="post" enctype="multipart/form-data">		
					<input type="hidden" name="type" value="desktop"/>
					<table id="suspectUserTable" class="table table-striped table-bordered masterTable dataTable no-footer" style="width: 100%;" role="grid" aria-describedby="masterTable_info">
                    <tbody>
                    <tr><td><img src="${bannerimg.desktop}" style="width: 250px; height: 250px;" /></td><td> Desktop :  <input type="file" id="logo" name="logo" accept="image/png, image/jpeg" required></td><td><button type="submit">Upload</button></td></tr>
                    
                    </tbody>
                    </table>
                    </form>

					<form action="/api/admin/updateClientLoginlogoimg" method="post" enctype="multipart/form-data">
					<input type="hidden" name="type" value="mobile"/>		
					<table id="suspectUserTable" class="table table-striped table-bordered masterTable dataTable no-footer" style="width: 100%;" role="grid" aria-describedby="masterTable_info">
                    <tbody>
                    <tr><td><img src="${bannerimg.mobile}" style="width: 250px; height: 250px;" /></td><td> Mobile :  <input type="file" id="logo" name="logo" accept="image/png, image/jpeg" required></td><td><button type="submit">Upload</button></td></tr>
                    
                    </tbody>
                    </table>
                    </form>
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
    
function matchbetLock(){
    	//+'${eventid}'
 		$.ajax({
	   			type:'POST',
	   			url:'<s:url value="/api/admin/funting-user-list"/>',
	  			success: function(jsondata, textStatus, xhr) {
	  				var rowCounter = 1;
	    				if(xhr.status == 200)
	    				{   
	    					if (Array.isArray(jsondata)) {
	    					$.each(jsondata, function(index, item) {
	    						//$("#suspectUserTable  tbody").append("<tr><td>"+rowCounter+"</td><td>"+item.userid+"</td><td>"+item.amount+"</td><td>"+item.betCount+"</td><td>"+item.fancyName+"</td><td>"+item.matchName+"</td></tr>");
	    						rowCounter = rowCounter + 1;
	    					});
	    				}
	   					}else{
	   						
	   					}
	    		}
	
	 });
  }
        
$(document).ready(function(){
	matchbetLock();

	
});
    </script>
    