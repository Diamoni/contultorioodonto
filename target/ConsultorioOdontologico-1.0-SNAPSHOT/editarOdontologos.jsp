<%@page import="logica.Odontologo"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>


<h1>Editar Odontológos</h1>
<p>Por favor modifique los datos en el siguiente formulario: </p>
<%
Odontologo odontoEditar=(Odontologo)request.getSession().getAttribute("odontoEditar");
%>

<form class="user" action="SvEditOdontologos" method="POST">
                                <div class="form-group col">
                                     <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" id="cedula" name="cedula"
                                            placeholder="Cédula" value="<%=odontoEditar.getCedula()%>" readonly>
                                    </div>
                                    <div class="col-sm-6 mb-3 ">
                                        <input type="text" class="form-control form-control-user" id="nombre" name="nombre"
                                            placeholder="Nombre"value="<%=odontoEditar.getNombre()%>">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" id="apellido" name="apellido"
                                            placeholder="Apellido"value="<%=odontoEditar.getApellido()%>">
                                    </div>
                                    
                                      <div class="col-sm-6 mb-3">
                                        <input type="date" class="form-control form-control-user" id="fechanac" name="fechanac"
                                            placeholder="Fecha de Nacimiento"value="<%=odontoEditar.getFecha_nac()%>" readonly>
                                    </div>
                                      <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" id="especialidad" name="especialidad"
                                            placeholder="Especialidad" value="<%=odontoEditar.getEspecialidad()%>">
                                    </div>
                                    
                                     <!-- línea  de información de los  usuarios -->
                                       
                                     <div class="col-sm-6 mb-3">
                                          <input type="email" class="form-control form-control-user" id="correo_electronico" name="correo_electronico"
                                            placeholder="Correo electrónico"value="<%=odontoEditar.getUnUsuario().getCorreo_electronico()%>">
                                    </div>
                                     <div class="col-sm-6 mb-3">
                                          <input type="text" class="form-control form-control-user" id="celular" name="celular"
                                            placeholder="Número celular"value="<%=odontoEditar.getUnUsuario().getCelular()%>">
                                    </div>
                                    <div class="col-sm-3 mb-3">
                                        <input type="password" class="form-control form-control-user" id="contrasenia" name="contrasenia"
                                            placeholder="Contraseña"value="<%=odontoEditar.getUnUsuario().getContrasenia()%>">
                                    </div>
                                    <div class="col-sm-3 mb-3">
                                        <input type="password" class="form-control form-control-user" id="repetir_contrasenia" name="repetir_contrasenia"
                                            placeholder="Repita su Contraseña"value="<%=odontoEditar.getUnUsuario().getRepetir_contrasenia()%>">
                                    </div>
                                    <div class="col-sm-3 mb-3">
                                        <input type="text" class="form-control form-control-user" id="rol" name="rol"
                                            placeholder="Rol"value="<%=odontoEditar.getUnUsuario().getRol()%>"readonly>
                                    </div>
                                     
                                      <!-- línea  de información de los  horarios -->
                                      <div class="col-sm-6 mb-3">
                                        <input type="time" class="form-control form-control-user" id="horaIni" name="horaIni"
                                            placeholder="Hora Inicial"value="<%=odontoEditar.getUnHorario().getHorario_inicio()%>"required>
                                    </div>
                                      <div class="col-sm-6 mb-3">
                                        <input type="time" class="form-control form-control-user" id="horaFin" name="horaFin"
                                            placeholder="Hora Fin" value="<%=odontoEditar.getUnHorario().getHorario_fin()%>"required>
                                    </div>     
                          </div>
                               <button  class="btn btn-primary btn-user btn-block" type="submit">
                                   Editar Odontologo
                                </button>
                          
                            </form>


<%@include file="components/bodyfinal.jsp"%>

