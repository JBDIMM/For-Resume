<html>
    <head>
        <meta charset="UTF-8">
        <title>Student's Information Form</title>
    </head>
    <body>
        <form method='post' action='reg.php'>
            <table width="500" border="1" align="center">
                <tr>
                    <th bgcolor="lightgrey" colspan="5">Student's Information Form</th>
                </tr>
                <tr>
                    <td>Student's Name</td>
                    <td><input type='text' name='student_name'></td>
                </tr>
                <tr>
                    <td>B Number</td>
                    <td><input type='text' name='student_b'></td>
                </tr>
                <tr>
                    <td>Date of Birth</td>
                    <td>
                        <select name='student_dob'>
                            <option value='null'>year</option>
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
        
        <br>
        <br>
        
        
        <center><a href='view.php'>View records</a></center>
        
        
        <br>
        <br>
        
        
        <?php
            $con = mysqli_connect("localhost", "root", "", "sisdb");
            
            if(isset($_POST['submit'])){
                echo $student_name = $_POST['student_name']; echo "<br>";
                echo $student_b = $_POST['student_b']; echo "<br>";
                echo $student_dob = $_POST['student_dob']; echo "<br>";
                
                $que = "INSERT INTO sisregister(stu_name, stu_b, stu_dob)
                        VALUES ('$student_name', '$student_b', '$student_dob')";
                
                if(mysqli_query($con, $que)){
                    echo "data has successfully registered";
                }//fi
                
            }//fi(isset)
            
        ?>
        
    </body>
</html>