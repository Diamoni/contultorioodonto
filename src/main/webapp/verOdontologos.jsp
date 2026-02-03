<%@page import="logica.Odontologo"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>



 <!-- Begin Page Content -->
                <div class="container-fluid" >

                    <!-- Page Heading -->
                    <h1 class="h3 mb-2 text-gray-800">Ver odontologos</h1>
                    <p class="mb-4"> En la siguiente tabla se puede visualizar la lista de especialistas</p>

                    <!-- DataTales Example -->
                    <div class="card shadow mb-4">
                        <div class="card-header py-3">
                            <h6 class="m-0 font-weight-bold text-primary">Base de Datos Odontologos</h6>
                        </div>
                        <div class="card-body">
                            <div class="table-responsive">
                                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                                    <thead>
                                        <tr>
                                            <th>Id</th>
                                            <th>Nombre Odontologo</th>
                                            <th>Especialidad</th>
                                            <th>Hora Entrada</th>
                                            <th>Hora Sálida</th>
                                             <th>Turnos</th>
                                            <th style="width: 210px">Accion</th>
                                        </tr>
                                    </thead>
                                    <%
                                      List<Odontologo>listaOdontologos= (List)request.getSession().getAttribute("listaOdontologos");
                                    %>
                                    <tbody>
                                        <%
                                        for(Odontologo odonto:listaOdontologos){
                                        %>
                                        <tr>
                                            <td><%=odonto.getId_persona()%></td>
                                            <td><%=odonto.getNombre()%> &nbsp;<%=odonto.getApellido()%></td>
                                            <td><%=odonto.getEspecialidad()%></td>
                                            <td><%=odonto.getUnHorario().getHorario_inicio()%></td>
                                            <td><%=odonto.getUnHorario().getHorario_fin()%></td>
                                            <td>
                                                <a href="SvTurnosPorOdontologo?id=<%=odonto.getId_persona()%>"> Ver turnos</a>
                                            </td>
                                             <td  style="display: flex; width: 230px">
                                                 
                                                     <form name="eliminar" action="SvElimOdontologos" method="POST">
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="background-color: red;margin-right: 5px;"><!-- comment -->
                                                        <i class="fas fa-trash-alt"></i> Eliminar     
                                                    </button>
                                                         <input type="hidden" name="id_elim" value="<%=odonto.getId_persona()%>">
                                                </form>
                                                 <form name="editar" action="SvEditOdontologos" method="GET">
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="margin-left:  5px;"><!-- comment -->
                                                        <i class="fas fa-pencil-alt"></i> Editar     
                                                    </button>
                                                     <input type="hidden" name="id_edit" value="<%=odonto.getId_persona()%>">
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
