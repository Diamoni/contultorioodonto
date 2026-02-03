<%@page contentType="text/html" pageEncoding="UTF-8"%>
<html>
    <body id="page-top">
    <!-- Validacion sesión -->
   <% HttpSession misesion=request.getSession();
        String usuario=(String) request.getSession().getAttribute("usuario");
        if(usuario==null){
         response.sendRedirect("noLogin.jsp");
        }
        %>


    <!-- Page Wrapper -->
    <div id="wrapper">

        <!-- Sidebar -->
        <ul class="navbar-nav bg-gradient-primary sidebar sidebar-dark accordion" id="accordionSidebar">

            <!-- Sidebar - Brand -->
            <a class="sidebar-brand d-flex align-items-center justify-content-center" href="index.jsp" >
                <div class="sidebar-brand-icon rotate-n-15">
                    <i class="fas fa-solid fa-tooth" style="font-size: 50px;"></i>
                </div>
                <div class="sidebar-brand-text mx-3">CLÍNICA ODONTOLÓGICA</div>
            </a>

            <!-- Divider -->
            <hr class="sidebar-divider my-1">
            

            <!-- Nav Item - Dashboard -->
           
            <li  class="nav-item active">
                <a class="nav-link" href="index.html">
                    <i class="fas fa-solid fa-cogs" style="font-size: 18px;" ></i>&nbsp;
                    <span style="font-size: 18px;">Menú </span></a>   
            </li>
            

            <!-- Divider -->
            <hr class="sidebar-divider" my-0>

            <!-- Heading -->
            

            <!-- Nav Item - Pages Collapse Menu -->
            <li class="nav-item">
                <a class="nav-link collapsed" href="#" data-toggle="collapse" data-target="#collapseTwo"
                    aria-expanded="true" aria-controls="collapseTwo">
                    <i class="fas fa-solid fa-user-nurse" style="font-size: 25px;"></i> &nbsp;&nbsp;
                    <span>Odontólogos</span>
                </a>
                <div id="collapseTwo" class="collapse" aria-labelledby="headingTwo" data-parent="#accordionSidebar">
                    <div class="bg-white py-2 collapse-inner rounded">
                        <h6 class="collapse-header">Opciones</h6>
                        <a class="collapse-item" href="SvOdontologos">Ver Odontológos</a>
                        <a class="collapse-item" href="altaOdontologo.jsp">Ingresar Odontológos</a>
                    </div>
                </div>
            </li>

            <!-- Nav Item - Utilities Collapse Menu -->
            <li class="nav-item">
                <a class="nav-link collapsed" href="#" data-toggle="collapse" data-target="#collapseUtilities"
                    aria-expanded="true" aria-controls="collapseUtilities">
                  <i class="fas fa-solid fa-hospital-user" style="font-size: 25px;"></i>&nbsp;
                    <span>Pacientes</span>
                </a>
                <div id="collapseUtilities" class="collapse" aria-labelledby="headingUtilities"
                    data-parent="#accordionSidebar">
                    <div class="bg-white py-2 collapse-inner rounded">
                        <h6 class="collapse-header">Opciones</h6>
                        <a class="collapse-item" href="SvPacientes">Ver Pacientes</a>
                        <a class="collapse-item" href="altaPaciente.jsp">Crear Pacientes</a>
                    </div>
                </div>
            </li>
                       <!-- Nav Item - Utilities Collapse Menu -->
            <li class="nav-item">
                <a class="nav-link collapsed" href="#" data-toggle="collapse" data-target="#collapseUsers"
                    aria-expanded="true" aria-controls="collapseUsers">
                    <i class="fas fa-duotone fa-solid fa-user" style="font-size: 25px;"></i>&nbsp;&nbsp;&nbsp;
                    <span>Usuarios</span>
                </a>
                <div id="collapseUsers" class="collapse" aria-labelledby="headingUsers"
                    data-parent="#accordionSidebar">
                    <div class="bg-white py-2 collapse-inner rounded">
                        <h6 class="collapse-header">Opciones</h6>
                        <a class="collapse-item" href="SvUsuarios">Ver Usuarios</a>
                        <a class="collapse-item" href="altaUsuarios.jsp">Crear Usuarios</a>
                    </div>
                </div>
            </li>
              <li class="nav-item">
                <a class="nav-link collapsed" href="#" data-toggle="collapse" data-target="#collapseShifts"
                    aria-expanded="true" aria-controls="collapseShifts">
                    <i class="fas fa-solid fa-calendar" style="font-size: 25px;"> <i class="fas fa-regular fa-clock" style="font-size: 15px;"></i></i>
                   
                    <span>Turnos</span>
                </a>
                <div id="collapseShifts" class="collapse" aria-labelledby="headingShifts"
                    data-parent="#accordionSidebar">
                    <div class="bg-white py-2 collapse-inner rounded">
                        <h6 class="collapse-header">Opciones</h6>
                        <a class="collapse-item" href="SvTurnos">Ver Turnos</a>
                        <a class="collapse-item" href="altaTurnos.jsp">Crear Turnos</a>
                    </div>
                </div>
            </li>
        </ul>
        <!-- End of Sidebar -->

        <!-- Content Wrapper -->
        <div id="content-wrapper" class="d-flex flex-column">

            <!-- Main Content -->
            <div id="content">

                <!-- Topbar -->
                <nav class="navbar navbar-expand navbar-light bg-gradient-light topbar mb-3 static-top shadow">

                    <!-- Sidebar Toggle (Topbar) -->
                    <button id="sidebarToggleTop" class="btn btn-link d-md-none rounded-circle mr-3">
                        <i class="fa fa-bars"></i>
                    </button>

                    <!-- Topbar Navbar -->
                    <ul class="navbar-nav ml-auto">

                        <!-- Nav Item - User Information -->
                        <li class="nav-item dropdown no-arrow">
                            <a class="nav-link dropdown-toggle" href="" id="userDropdown" role="button"
                                data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
                                <span class="mr-3 d-none d-lg-inline text-black-50 fs-1"><%=request.getSession().getAttribute("usuario")%></span>
                                <img class="img-profile rounded-pill"
                                    src="img/undraw_profile.svg" style="width: 50px;height: 50px;">
                            </a>
                            <!-- Dropdown - User Information -->
                            <div class="dropdown-menu dropdown-menu-right shadow animated--grow-in"
                                aria-labelledby="userDropdown">
                                <a class="dropdown-item" href="#">
                                    <i class="fas fa-user fa-sm fa-fw mr-2 text-gray-400"></i>
                                    Perfil
                                </a>
                                <a class="dropdown-item" href="#">
                                    <i class="fas fa-cogs fa-sm fa-fw mr-2 text-gray-400"></i>
                                   Configuración
                                </a>
                                <a class="dropdown-item" href="">
                                    <i class="fas fa-list fa-sm fa-fw mr-2 text-gray-400"></i>
                                    Registro de actividad
                                </a>
                                <div class="dropdown-divider"></div>
                                <a class="dropdown-item" href="" data-toggle="modal" data-target="#logoutModal">
                                    <i class="fas fa-sign-out-alt fa-sm fa-fw mr-2 text-gray-400"></i>
                                    Cerrar sesión
                                </a>
                            </div>
                        </li>

                    </ul>

                </nav>
                <!-- End of Topbar -->

                <!-- Begin Page Content -->
                <div class="container-fluid">

                    <!-- Page Heading -->
                    <div class="d-sm-flex align-items-center justify-content-between mb-4">
                        <h1 class="h3 mb-0 text-gray-800" >Clínica Odontológica</h1>
                     </div>
         
</html>
