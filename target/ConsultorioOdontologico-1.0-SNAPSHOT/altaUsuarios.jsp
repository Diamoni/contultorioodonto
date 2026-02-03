<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>



<div class="container-fluid" style="text-align: center">
    <div>
         <h1 style="font-size: 20px;">Ingreso nuevo Usuario</h1>
    </div>
    <div>
         <p>Señor usuario por favor ingrese sus datos en el siguiente formulario:</p>
    </div>
    <br>

<form class="user" action= "SvUsuarios" method="POST">
                                
                                <div class="form-group row">      
                                <div class="col-sm-3
                                     mb-3">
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
                                            placeholder="Rol"required >
                                    </div>
                                     </div>
    
                                   <div class=" text-center">
                               <button  class=  "btn btn-primary btn-user" type="submit"  style="width: 200px ;">
                                   Crear Usuario
                                </button>
                                          </div>
                        
                      
                            </form>
                                           
</div>

<%@include file="components/bodyfinal.jsp"%>
