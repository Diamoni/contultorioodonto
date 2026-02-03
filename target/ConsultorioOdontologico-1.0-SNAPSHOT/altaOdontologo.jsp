<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>

<div class="container-fluid" style="text-align: center">
    <div>
        <h1 style="font-size: 20px;">Ingreso nuevo Odontológo</h1>
    </div>
    <div>
        <p>Por favor diligencie el siguiente formulario: </p>
    </div>
    <br>
<form class="user" action="SvOdontologos" method="POST" >
                                <div class="form-group row">
                                     <div class="col-sm-3 mb-3">
                                        <input type="text" class="form-control form-control-user" id="cedula" name="cedula"
                                            placeholder="Cédula"required>
                                    </div>
                                    <div class="col-sm-3 mb-3">
                                        <input type="text" class="form-control form-control-user" id="nombre" name="nombre"
                                            placeholder="Nombre"required>
                                    </div>
                                   <div class="col-sm-3 mb-3">
                                        <input type="text" class="form-control form-control-user" id="apellido" name="apellido"
                                            placeholder="Apellido"required>
                                    </div>
                                    
                                      <div class="col-sm-3 mb-3">
                                        <input type="date" class="form-control form-control-user" id="fechanac" name="fechanac"
                                            placeholder="Fecha de Nacimiento"required>
                                    </div>
                                      <div class="col-sm-3 mb-3">
                                        <input type="text" class="form-control form-control-user" id="especialidad" name="especialidad"
                                            placeholder="Especialidad"required>
                                    </div>
                                    
                                     <!-- línea  de información de los  usuarios -->
                                       
                                     <div class="col-sm-3 mb-3">
                                          <input type="email" class="form-control form-control-user" id="correo_electronico" name="correo_electronico"
                                            placeholder="Correo electrónico"required>
                                    </div>
                                     <div class="col-sm-3 mb-3">
                                          <input type="text" class="form-control form-control-user" id="celular" name="celular"
                                            placeholder="Número celular"required>
                                    </div>
                                    <div class="col-sm-3 mb-3">
                                        <input type="password" class="form-control form-control-user" id="contrasenia" name="contrasenia"
                                            placeholder="Contraseña"required>
                                    </div>
                                    <div class="col-sm-3 mb-3">
                                        <input type="password" class="form-control form-control-user" id="repetir_contrasenia" name="repetir_contrasenia"
                                            placeholder="Repita su Contraseña"required>
                                    </div>
                                    <div class="col-sm-3 mb-3">
                                        <input type="text" class="form-control form-control-user" id="rol" name="rol"
                                            placeholder="Rol"required>
                                    </div>
                                     
                                      <!-- línea  de información de los  horarios -->
                                    <div class="col-sm-3 mb-3">
                                        <input type="time" class="form-control form-control-user" id="horaIni" name="horaIni"
                                            placeholder="Hora Inicial" required>
                                    </div>
                                      <div class="col-sm-3 mb-3">
                                        <input type="time" class="form-control form-control-user" id="horaFin" name="horaFin"
                                            placeholder="Hora Fin" required>
                                    </div>     
                          </div>
    
                                <div class=" text-center">
                               <button  class=  "btn btn-primary btn-user" type="submit"  style="width: 200px ;">
                                   Crear Odontólogo
                                </button>
                                          </div>
        
                            </form>
</div>
                                           

              


                                            
                                           
                                         


<%@include file="components/bodyfinal.jsp"%>



