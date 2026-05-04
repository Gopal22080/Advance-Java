<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<script
  src="https://code.jquery.com/jquery-3.7.1.js"
  integrity="sha256-eKhayi8LEQwp4NKxN+CfCh+3qOVUtJn3QNZ0TciWLP4="
  crossorigin="anonymous"></script>

<script type="text/javascript">

$(document).ready(function(){
	getCountries()
})


function getCountries(){
	
	$.get("countries",{},function(rt){
		$("#country").html(rt)
	})
}


function getStates(cid){
	/* alert(cid) */
	
	 $.get("states",{cid},function(rt){
		$("#state").html(rt)
	}) 
	
}


function getCities(ctid){
	//alert(ctid)
	
	
	 $.get("cities",{ctid},function(rt){
		$("#city").html(rt)
	}) 
}




</script>
</head>
<body>
							<!--01- onchange==Jyare pan Click kare koii country par 
							tyare onchange thii GateState  par Pochii jay  
							je thii getState no method Call thay...
							-->
<select id = "country" onchange="getStates(value)" >
											<!--02- Value jem k country na option ma jee Value aapeli 
											che ne ee kee ma aapde je Option Select kariyee eeni value aavi jay em  
											[current Value aapva mate] -->
												
<option>-------Select country----------</option>
</select>
							<!--  Without This pan bakii-->
<select id = "state" onchange="getCities(this.value)" >
<option>-------Select state----------</option>
</select>

<select id = "city" >
<option>-------Select City----------</option>
</select>

</body>
</html>



