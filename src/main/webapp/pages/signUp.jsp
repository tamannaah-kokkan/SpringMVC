<html>
<head>
<title></title>
</head>
<body>
	<form action="/sign-up" method="post">
	
		<label>Name: </label> <input type="text" name="name"> <br><br>
		<label>Age: </label> <input type="text" name="age"> <br><br>
		<label>Username: </label> <input type="text" name="username"> <br><br>
		<label>Password: </label> <input type="text" name="password"> <br><br>
		<input type="submit" value="Sign Up">

	</form>
	
	<br>
	   <p style="color:red;">${message}</p>
</body>
</html>