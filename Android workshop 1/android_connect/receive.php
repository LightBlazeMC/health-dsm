<?php
require "conn.php";
$response = array();
$id = $_GET['id'];
#$id = 'John';
#echo $id;
$mysql_qry = "select * from measurement where userid = '$id'";
#$mysql_qry = "select * from measurement where userid = 'Nada'";
#$mysql_qry = "select * from measurement";
$result = mysqli_query($conn ,$mysql_qry);


if (mysqli_num_rows($result) > 0) {
	#echo "qry success";
	$response['success'] = 1;
	$measurs = array();
	while ($row = mysqli_fetch_assoc($result)){
	# code....
	array_push($measurs, $row);
}
$response['measurement'] = $measurs;
}
else {
	#echo "qry not success";
	$response['success'] = 0;
	$response['message'] = 'No data';
}
echo json_encode($response);
mysqli_close($conn);

?>