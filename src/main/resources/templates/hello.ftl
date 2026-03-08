<html>
<head>
    <meta charset="UTF-8">
    <title>Jetty + FreeMarker</title>
</head>
<body>
    <h1>${message}</h1>
    <h3>ผลลัพธ์</h3>

	<ul>
	<#list items as it>
	    <li><#if it_index == 0><b>FIRST:</b></#if>${it}</li>
	</#list>
	</ul>
	
	<table border="1">
	<tr><th>Name</th><th>Price</th></tr>
	<#list products as p>
	<tr>
	    <td>${p.name}</td>
	    <td>${p.price?string(',##0.00')}</td>
	</tr>
	</#list>
	</table>

    <div id="demo"></div>
	<script>
		document.getElementById("demo").innerHTML = "Hello JavaScript!  ทดสอบ";
	</script>

</body>
</html>
