<%@page import="logica.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>


<h1>Editar Usuarios</h1>
<p>Ingrese los datos que desee modificar:</p>
<% Usuario usuarioEditar= (Usuario) request.getSession().getAttribute("usuEditar");%>

<form class="user" action= "SvEditUsuarios" method="POST">
                                <div class="form-group col">
                                      <div class="col-sm-6 mb-3">
                                          <input type="email" class="form-control form-control-user" id="correo_electronico" name="correo_electronico"
                                            placeholder="Correo electrónico" value="<%=usuarioEditar.getCorreo_electronico()%>">
                                    </div>
                                     <div class="col-sm-6 mb-3">
                                          <input type="text" class="form-control form-control-user" id="celular" name="celular"
                                            placeholder="Número celular" value="<%=usuarioEditar.getCelular()%>">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="password" class="form-control form-control-user" id="contrasenia" name="contrasenia"
                                            placeholder="Contraseña" value="<%=usuarioEditar.getContrasenia()%>">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="password" class="form-control form-control-user" id="repetContrasenia" name="repetContrasenia"
                                            placeholder="Repita su Contraseña" value="<%=usuarioEditar.getRepetir_contrasenia()%>">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" id="rol" name="rol"
                                            placeholder="Rol" value="<%=usuarioEditar.getRol()%>"readonly>
                                    </div>
                  
                                </div>
  
    <button  class="btn btn-primary btn-user btn-block" type="submit">
                                   Guardar
                                </button>
                          
                            </form>


<%@include file="components/bodyfinal.jsp"%>
