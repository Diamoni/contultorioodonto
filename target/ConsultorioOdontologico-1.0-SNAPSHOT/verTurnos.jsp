<%@page import="logica.Turno"%>
<%@page import="logica.Odontologo"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>



 <!-- Begin Page Content -->
                <div class="container-fluid" >

                    <!-- Page Heading -->
                    <h1 class="h3 mb-2 text-gray-800">Lista turnos</h1>
                    <p class="mb-4"> En la siguiente tabla se puede visualizar la lista de turnos</p>

                    <!-- DataTales Example -->
                    <div class="card shadow mb-4">
                        <div class="card-header py-3">
                            <h6 class="m-0 font-weight-bold text-primary">Base de Datos Turnos</h6>
                        </div>
                        <div class="card-body">
                            <div class="table-responsive">
                                <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                                    <thead>
                                        <tr>
                                            <th>Fecha Turno</th>
                                            <th>Hora Turno</th>
                                            <th>Motivo Consulta</th>
                                            <th>Nombre Especialista</th>
                                            <th>Nombre Paciente</th>
                                            <th style="width: 210px">Accion</th>
                                        </tr>
                                    </thead>
                                    <%
                                     List<Turno>listaTurnos=(List)request.getSession().getAttribute("listaTurnos");
                                    %>
                                    <tbody>
                                        <%
                                      for(Turno turn:listaTurnos){
                                        %>
                                        <tr>
                                            <td><%=turn.getFecha_turno()%></td>
                                            <td><%=turn.getHora_turno()%></td>
                                            <td><%=turn.getMotivo_consulta()%></td>
                                            <td><%=turn.getOdonto().getNombre()%>&nbsp;<%=turn.getOdonto().getApellido()%></td>
                                            <td><%=turn.getPaciente().getNombre()%>&nbsp;<%=turn.getPaciente().getApellido()%></td>
                                             <td  style="display: flex; width: 230px">
                                                 
                                                     <form name="eliminar" action="SvElimTurnos" method="POST">
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="background-color: red;margin-right: 5px;"><!-- comment -->
                                                        <i class="fas fa-trash-alt"></i> Eliminar     
                                                    </button>
                                                         <input type="hidden" name="id_elim" value="<%=turn.getId_turno()%>">
                                                </form>
                                                 <form name="editar" action="SvEditTurnos" method="GET">
                                                    <button type="submit" class="btn btn-primary btn-user btn-block" style="margin-left:  5px;"><!-- comment -->
                                                        <i class="fas fa-pencil-alt"></i> Editar     
                                                    </button>
                                                     <input type="hidden" name="id_edit" value="<%=turn.getId_turno()%>">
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
