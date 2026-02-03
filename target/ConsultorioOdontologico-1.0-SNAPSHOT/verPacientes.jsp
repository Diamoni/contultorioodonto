<%@page import="logica.Paciente"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>



 <!-- Begin Page Content -->
                <div class="container-fluid" >

                    <!-- Page Heading -->
                    <h1 class="h3 mb-2 text-gray-800">Ver pacientes</h1>
                    <p class="mb-4"> En la siguiente tabla se puede visualizar la lista de pacientes</p>

                    <!-- DataTales Example -->
                    <div class="card shadow mb-4">
                        <div class="card-header py-3">
                            <h6 class="m-0 font-weight-bold text-primary">Base de Datos Pacientes</h6>
                        </div>
                        <div class="card-body">
                            <div class="table-responsive">
                                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                                    <thead>
                                        <tr>
                                            <th>Id</th>
                                            <th>Nombre Paciente</th>
                                            <th>Nombre Responsable</th>
                                            <th>Parentesco</th>
                                            <th style="width: 210px">Accion</th>
                                        </tr>
                                    </thead>
                                    <%
                                    List<Paciente>listaPacientes=(List)request.getSession().getAttribute("listaPacientes");
                                    %>
                                    <tbody>
                                        <%
                                            for(Paciente paci: listaPacientes){
                                        %>
                                        <tr>
                                            <td><%=paci.getId_persona()%></td>
                                           
                                            <td><%=paci.getNombre()%> &nbsp;<%=paci.getApellido()%></td>
                                            <td>
                                                 <% if (paci.getUnResponsable()!=null) {%>
                                                <%=paci.getUnResponsable().getNombre()%>&nbsp;<%=paci.getUnResponsable().getApellido()%>
                                                
                                              <% } else { %>
                                             No aplica
                                            <% } %>
                                            </td>
                                            
                                            <td>
                                           <% if (paci.getUnResponsable()!=null) {%>
                                                <%=paci.getUnResponsable().getParentesco()%>
                                              <% } else { %>
                                             No aplica
                                            <% } %>
                                            </td>
                                             <td  style="display: flex; width: 230px">
                                                 
                                                     <form name="eliminar" action="SvElimPacientes" method="POST">
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="background-color: red;margin-right: 5px;"><!-- comment -->
                                                        <i class="fas fa-trash-alt"></i> Eliminar     
                                                    </button>
                                                         <input type="hidden" name="id_elim" value="<%=paci.getId_persona()%>">
                                                </form>
                                                 <form name="editar" action="SvEditPacientes" method="GET">
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="margin-left:  5px;"><!-- comment -->
                                                        <i class="fas fa-pencil-alt"></i> Editar     
                                                    </button>
                                                     <input type="hidden" name="id_edit" value="<%=paci.getId_persona()%>">
                                                </form>
                                              </td>
                                        </tr>
                                        <% } %>
                                       </tbody>
                                </table>
                            </div>
                        </div>
                    </div>

                </div>
                <!-- /.container-fluid -->

            </div>
            <!-- End of Main Content -->
     

<%@include file="components/bodyfinal.jsp"%>
