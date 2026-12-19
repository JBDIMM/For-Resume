<html>
    <head>
        <title>Student's Information Records</title>
    </head>
    
    <body>
        
        
        <table border='1' width='1000' align='center'>
            <tr>
                <th colspan='20' align='center' bgcolor='lightgrey'>Student's Information Record</th>
            </tr>
            <tr align='center'>
                <td>Sequence</td>
                <td>Student's Name</td>
                <td>B Number</td>
                <td>Date of Birth</td>
                <td>Delete</td>
                <td>Edit</td>
            </tr>
            <tr>
                <?php
                    $con = mysqli_connect("localhost", "root", "", "sisdb");
                    $que = "SELECT * FROM sisregister";
                    $run = mysqli_query($con, $que);
                    
                    $i=1;
                    while($row=mysqli_fetch_array($run)){
                        $student_id = $row['stu_id'];
                        $student_name =$row[1];
                        $student_b = $row[2];
                        $student_dob = $row[3];
                    //}//while
                ?>
                <td><?php echo $i; $i++; ?></td>
                <td><?php echo $student_name; ?></td>
                <td><?php echo $student_b; ?></td>
                <td><?php echo $student_dob; ?></td>
                <td><a href="delete.php?stu=<?php echo $student_id; ?>">delete</a></td>
                <td><a href="edit.php?stu=<?php echo $student_id; ?>">edit(doesn't work)</a></td>
                    
            </tr>
            <?php
                }//while
            ?>
        </table>
        
        <br>
        <br>
        
        <?php echo @$_GET['deleted']?>
        <br>
        <center><a href='reg.php'>new registration</a></center>
        <br>
        <center><a href='logout.php'>logout</a></center>
        
        <br>
        <br>
    </body>
</html>

