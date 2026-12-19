<html>
    <head>
        
    </head>
    
    <body>
        <form method="post" action="login.php">
            <table border="1" align='center' width='400'>
                <tr>
                    <th align='center' bgcolor='lightgray' colspan='4'>
                        Administrator Login Form
                    </th>
                </tr>
                <tr>
                    <td align='right'>Admin Name: </td>
                    <td><input type='text' name='administrator_name'></td>
                </tr>
                <tr>
                    <td align='right'>Admin Password: </td>
                    <td><input type='text' name='administrator_password'></td>
                </tr>
                <tr>
                    <td colspan='4' align='center'>
                        <input type='submit' name='login' value='login'>
                    </td>
                </tr>
            </table>
        </form>
        
        <?php
            if(isset($_POST['login'])){
                $administrator_name = $_POST['administrator_name'];
                $administrator_password = $_POST['administrator_password'];
                
                $con = mysqli_connect("localhost", "root", "", "sisdb");
                $que = "SELECT * FROM sisdb_admin WHERE admin_id='$administrator_name'"
                    . "AND admin_pw='$administrator_password'";
                
                $result = mysqli_query($con, $que);
                
                if(mysqli_num_rows($result) == 1){
                    echo "<script>window.open('view.php?logged in successfully!','_self');</script>";
                } else{
                    echo "<script>alert('invalid input .... try again later!');</script>";
                }
                
            }//fi isset
        ?>
        
    </body>
</html>