<!DOCTYPE html>
<html lang="en">
<head>
    <title></title>
    <!-- Meta Tags -->
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta charset="utf-8">
   
    <script>
        addEventListener("load", function () {
            setTimeout(hideURLbar, 0);
        }, false);

        function hideURLbar() {
            window.scrollTo(0, 1);
        }
    </script>
    <!-- //Meta Tags -->

    <!-- Style-sheets -->
    <!-- Bootstrap Css -->
    <link href="css/bootstrap.css" rel="stylesheet" type="text/css" media="all" />
    <!-- Bootstrap Css -->
    
    <!-- Common Css -->
    <link href="css/style3.css" rel="stylesheet" type="text/css" media="all" />
    <!--// Common Css -->
    <!-- Nav Css -->
    <link rel="stylesheet" href="css/style4.css">
    <!--// Nav Css -->
    <!-- Fontawesome Css -->
    <link href="css/fontawesome-all.css" rel="stylesheet">
    <!--// Fontawesome Css -->
    <!--// Style-sheets -->

    <!--web-fonts-->
    <link href="//fonts.googleapis.com/css?family=Poiret+One" rel="stylesheet">
    <link href="//fonts.googleapis.com/css?family=Open+Sans:300,400,600,700" rel="stylesheet">
    <!--//web-fonts-->
</head>

<body>
    <div class="se-pre-con"></div>
    <div class="wrapper">
        <!-- Sidebar Holder -->
        <nav id="sidebar">
            <div class="sidebar-header">
                <h1>
					Police Department
                    <!--a href="index.html">Modernize</a-->
                </h1>
                <span>PD</span>
            </div>
            <div class="profile-bg"></div>
            <ul class="list-unstyled components">
                <li>
                    <a href="welcomeBranch.jsp">
                        <i class="fas fa-th-large"></i>
                        Dashboard
                    </a>
                </li>
                <li>
   
                </li>
                
                <li>
                    <a href="addMissingPeople.jsp" >
                        <i class="fas fa-users"></i>
                       Add Missing People Details
                       
                    </a>
                    
                </li>
				 <li>
                    <a href="addCriminals.jsp" >
                        <i class="fas fa-users"></i>
                       Add Criminal Details
                        
                    </a>
                    
                </li>
				<li>
                    <a href="viewmissingpeople.jsp">
                        <i class="fas fa-eye"></i>
                       View Missing People Details
                       
                    </a>
                    
                </li>
				<li>
                    <a href="viewcriminal.jsp">
                        <i class="fas fa-eye"></i>
                       View Criminals Details
                        
                    </a>
                    
                </li>
                <li>
                    <a href="findLogBranch.jsp" >
                        <i class="fas fa-eye"></i>
                       View Logs
                       
                    </a>
                    
                </li>
				
                
            </ul>
        </nav>

        <!-- Page Content Holder -->
        <div id="content">
            <!-- top-bar -->
            <nav class="navbar navbar-default mb-xl-5 mb-4">
                <div class="container-fluid">

                    <div class="navbar-header">
                        <button type="button" id="sidebarCollapse" class="btn btn-info navbar-btn">
                            <i class="fas fa-bars"></i>
                        </button>
                    </div>
                   
                    <ul class="top-icons-agileits-w3layouts float-right">
                        <li class="nav-item dropdown">
                            
                        </li>
                        
                        <li class="nav-item dropdown">
                            <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown2" role="button" data-toggle="dropdown" aria-haspopup="true"
                                aria-expanded="false">
                                <i class="far fa-user"></i>
                            </a>
                            <div class="dropdown-menu drop-3">
                                <div class="profile d-flex mr-o">
                                    
                                </div>
                                
                                <a class="dropdown-item" href="Branchlogin.jsp">Logout</a>
                            </div>
                        </li>
                    </ul>
                </div>
            </nav>
            <!--// top-bar -->
          

            
            <div class="outer-w3-agile mt-3">
                <h4 class="tittle-w3-agileits mb-4">Add Missing Person's Details</h4>
                            
         		 <div class="col-md-12">
          
        <form action="AddMissingPeople" method="post" enctype="multipart/form-data">
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">First Name:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="fname" placeholder="Enter First Name" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Last Name:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="lname" placeholder="Enter Last Name" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Father's Full Name:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="faname" placeholder="Enter Father's Full Name" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Mother's Full Name:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="Momname" placeholder="Enter Mother's Name" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Relative's Full Name:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="relname" placeholder="Enter Relative's Full Name" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Age:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="age" placeholder="Enter Age" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Gender:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="gender" placeholder="Enter Gender" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Eye Colour:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="eyecol" placeholder="Enter Eye Colour" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Hair Colour:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="hcol" placeholder="Enter Hair Colour" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Height:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="ht" placeholder="Enter Height in CMS" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Weight:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="wt" placeholder="Enter Weight in KG" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Blood Group:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="bgrp" placeholder="Enter Blood Group" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Birth Mark:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="birthmrk" placeholder="Enter Birth-Mark Specifications" required>
                  </div>
                </div>
          <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Phone Number:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="phno" placeholder="Enter Phone Number" onkeypress="return isNumberKey(event)" minlength="10" maxlength="10" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Address:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="add" placeholder="Enter Address" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">City:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="city" placeholder="Enter City"  required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">State:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="state" placeholder="Enter State" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Nationality:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="nation" placeholder="Enter Nationality" required>
                  </div>
                </div>
 
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Occupation:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="occup" placeholder="Enter Occupation" required>
                  </div>
                </div>
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Last Seen Location:</label>
                  <div class="col-sm-9">
                    <input cols="7" rows="1" class="form-control" name="lastloc" placeholder="Enter Last Seen Location" required>
                  </div>
                </div>
                
                
                <div class="form-group row">
                <input type="hidden" name="action" value="add"/>
    			<label for="inputEmail3" class="col-sm-3 form-control-label">Date of Missing:</label>
                  <div class="col-sm-9">
                    <input type="date" cols="7" rows="1" class="form-control" name="dom"  required>
                  </div>
                </div>
                
                <div class="form-group row m-b-0">
                  <div class="col-sm-offset-3 col-sm-9">
                   
                   <button type="submit" class="btn btn-primary">Add Details</button>
                    <div class="nextbtn">
                   <a href="uploadpic.jsp" >NEXT</a>
                   </div>
                  </div>
                </div>
                
              </form>
            </div>
        </div>
         		</div>
                   
                </div>
               
            
            <!--// Bar-Chart -->
    <!-- Required common Js -->
    <script src='js/jquery-2.2.3.min.js'></script>
    <!-- //Required common Js -->
    
    <!-- loading-gif Js -->
    <script src="js/modernizr.js"></script>
    <script>
        //paste this code under head tag or in a seperate js file.
        // Wait for window load
        $(window).load(function () {
            // Animate loader off screen
            $(".se-pre-con").fadeOut("slow");;
        });
    </script>
    <!--// loading-gif Js -->

    <!-- Sidebar-nav Js -->
    <script>
        $(document).ready(function () {
            $('#sidebarCollapse').on('click', function () {
                $('#sidebar').toggleClass('active');
            });
        });
    </script>
    <!--// Sidebar-nav Js -->
	<!-- Js for bootstrap working-->
    <script src="js/bootstrap.min.js"></script>
    <!-- //Js for bootstrap working -->
    <SCRIPT language=Javascript>
     function isNumberKey(evt)
{
var charCode = (evt.which) ? evt.which : event.keyCode;

if (charCode > 31 && (charCode<48 || charCode>57))
	return false;
	
return true;
}
       
</SCRIPT>

</body>
</html>