<?php
require "conn.php";
$id = "10";

$mysql_qry = "select * from measurement where id like '$id'";
$result = mysqli_query($conn ,$mysql_qry);
if (mysqli_num_rows($result) > 0) {
	echo "qry success";
	
}
else {
	echo "qry not success";
}

?>