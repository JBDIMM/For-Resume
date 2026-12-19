<html>
    <head>
        <meta charset="UTF-8">
        <title>Student's Information Editing</title>
    </head>
    <body>
        <?php
            $edit_rec = $_GET['stu'];
            
            $con = mysqli_connect("localhost", "root", '', 'sisdb');
            $que = "SELECT * FROM sisregister WHERE stu_id=$edit_rec";
            $run = mysqli_query($con, $que);
            
            $row = mysqli_fetch_array($run);
            
            $student_name = $row[1];
            $student_b = $row[2];
            $student_dob = $row[3];
        ?>
        <form method='post' action='edit.php?stu=<?php echo $edit_rec; ?>'>
            <table width="500" border="1" align="center">
                <tr>
                    <th bgcolor="lightgrey" colspan="5">Student's Information Editing</th>
                </tr>
                <tr>
                    <td>Student's Name</td>
                    <td><input type='text' name='student_name' value="<?php echo $student_name; ?>"></td>
                </tr>
                
                <tr>
                    <td>B Number</td>
                    <td><input type='text' name='student_b' value="<?php echo $student_b;?>"></td>
                </tr>
                <tr>
                    <td>Date of Birth</td>
                    <td>
                        <select name='student_dob' >
                            <option value="<?php echo $student_dob; ?>"><?php echo $student_dob; ?></option>
                            <option value='1991'>1991</option>
                            <option value='1992'>1992</option>
                            <option value='1993'>1993</option>
                            <option value='1994'>1994</option>
                            <option value='1995'>1995</option>
                        </select>
                    </td>
                </tr>
                <tr align='center'>
                    <td colspan='5'><input type="submit" name="submit" value='submit'></td>
                </tr>
            </table>
        </form>
        
        
        <?php
            
            if(isset($_POST['submit'])){
                $student_name = $_POST['student_name'];
                $student_b = $_POST['student_b'];
                $student_dob = $_POST['student_dob'];
                
                $que = "UPDATE sisregister
                        SET stu_name = '$student_name', stu_b = '$student_b', stu_dob = '$student_dob'
                        WHERE stu_id = '$edit_rec'";
                
                if(mysqli_query($con, $que)){
                    echo "<script>window.open('view.php?edited=data has been edited','_self');</script>";
                }//fi
                
            }//fi(isset)
            
        ?>
        
    </body>
</html>

