<html>
    <head>
        
    </head>
    <body>
        <?php
            $con = mysqli_connect("localhost", "root", "", "sisdb");
            $del_rec = $_GET['stu'];
            $que = "DELETE from sisregister where stu_id='$del_rec'";
            if(mysqli_query($con, $que)){
                echo "<script>window.open('view.php?deleted=data has been deleted','_self');</script>";
            }//fi
        ?>
    </body>
</html>