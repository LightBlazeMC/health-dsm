<?php
require "conn.php";
$id = $_POST["id"];
$Measurement = $_POST["Measurement"];
#$id = 'John';
#$Measurement = '454';
#$date = new DateTime();
#$datetime = $date->getTimestamp();
$datetime = date("Y-m-d H:i:s");
#echo $id;
#echo $Measurement;
#echo $datetime;

#$mysql_qry = "select * from measurement where userid = '$id'";
$mysql_qry =  "INSERT INTO measurement (userid, measur, datetime) VALUES ('$id', '$Measurement', '$datetime')"; 
$result = mysqli_query($conn ,$mysql_qry);
#if (mysqli_num_rows($result) > 0) {
#	echo "qry success";
#	
#}
#else {
#	echo "qry not success";
#}

?>