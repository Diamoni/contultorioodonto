<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>


<div class="container-fluid" style="text-align: center">
    <div>
         <h1 style="font-size: 20px;">Ingreso nuevo Paciente</h1>
    </div>
    <div>
        <p>Por favor diligencie el siguiente formulario: </p>
    </div>
    <br>
   
<form class="user" action="SvPacientes" method="POST">
                        <div >
                            <p ><b>Datos del Responsable:  </b></p>
                                         </div>
                                <div class="form-group row">
                                     <!-- línea  de información del responsable-->
                                           <div class="col-sm-3 mb-3">
                                               <label>Tipo de documento:  <select class="form-control rounded-pill" id="documento" name="documento"required>
                                                     <option  value="cedula"> Cédula </option>
                                                     <option  value="RC"> Registro civil </option>
                                                      <option  value="TI"> Tarjeta de identidad </option>
                                                     <option  value="DE"> Documento de extranjeria </option>
                                                 </select></label>
                                    </div>
                                         <div class="col-sm-3 mb-3 ">
                                        <input type="text" class="form-control form-control-user" id="docNum" name="docNum"
                                            placeholder="Documento N° "required>
                                        </div>
                                      <div class="col-sm-3 mb-3 ">
                                        <input type="text" class="form-control form-control-user" id="nombreR" name="nombreR"
                                            placeholder="Nombre "required>
                                    </div>
                                       <div class="col-sm-3 mb-3 ">
                                        <input type="text" class="form-control form-control-user" id="apellidoR" name="apellidoR"
                                            placeholder="Apellido"required>
                                    </div>    
                                           <div class="col-sm-3 mb-3 ">
                                        <input type="text" class="form-control form-control-user" id="telefono" name="telefono"
                                            placeholder="Teléfono"required>
                                    </div>
                                       <div class="col-sm-3 mb-3 ">
                                        <input type="email" class="form-control form-control-user" id="correo_electronico" name="correo_electronico"
                                            placeholder="Correo Electrónico"required>
                                    </div>
                                          <div class="col-sm-3 mb-3 ">
                                        <input type="date" class="form-control form-control-user" id="fechanac" name="fechanac"
                                            placeholder="Fecha de Nacimiento"required>
                                    </div>
                                           <div class="col-sm-3 mb-3 ">
                                        <input type="text" class="form-control form-control-user" id="parentesco" name="parentesco"
                                            placeholder="Parentesco"required>
                                    </div>         
                                </div>
    <br>
    <div>
                             <div >
                                 <p><b>Datos del Paciente:</b>  </p>
                                         </div>
                            <div class="form-group row">      
                                      <div class="col-sm-3 mb-3 ">
                                          <label>Afiliado a EPS:  <select class="form-control rounded-pill"  id="eps" name="eps"required>
                                                     <option  value="true"> Si </option>
                                                     <option  value="false"> No </option>
                                                 </select></label>
                                     </div>
                                     <div class="col-sm-3 mb-3 ">
                                          <label>Tipo de documento:  <select class="form-control rounded-pill" id="documento" name="documento"required
                                                     <option  value="cedula"> Cédula </option>
                                                     <option  value="RC"> Registro civil </option>
                                                      <option  value="TI"> Tarjeta de identidad </option>
                                                     <option  value="DE"> Documento de extranjeria </option>
                                                 </select></label>
                                    </div>
                                     <div class="col-sm-3 mb-3 ">
                                        <input type="text" class="form-control form-control-user" id="docNum" name="docNumP"
                                            placeholder="Documento N° "required>
                                        </div>
                                     <div class="col-sm-3 mb-3 ">
                                        <input type="text" class="form-control form-control-user" id="nombre" name="nombreP"
                                            placeholder="Nombre"required>
                                    </div>
                                     <div class="col-sm-3 mb-3 ">
                                        <input type="text" class="form-control form-control-user" id="apellido" name="apellidoP"
                                            placeholder="Apellido"required>
                                    </div>
                                      <div class="col-sm-3 mb-3 ">
                                        <input type="text" class="form-control form-control-user" id="telefono" name="telefonoP"
                                            placeholder="Teléfono">
                                    </div>
                                       <div class="col-sm-3 mb-3 ">
                                        <input type="email" class="form-control form-control-user" id="correo_electronico" name="correo_electronicoP"
                                            placeholder="Correo Electrónico"required>
                                    </div>
                                       <div class="col-sm-3 mb-3 ">
                                        <input type="date" class="form-control form-control-user" id="fechanacP" name="fechanacP"
                                            placeholder="Fecha de Nacimiento"required>
                                    </div>
                                       <div class="col-sm-3 mb-3 ">
                                        <input type="text" class="form-control form-control-user" id="rh" name="rh"
                                            placeholder="RH"required>
                                    </div>
                    </div>
        </div>
                            <div class=" text-center">
                               <button  class=  "btn btn-primary btn-user" type="submit"  style="width: 200px ;">
                                   Crear Paciente
                                </button>
                                          </div>
    </div>
                             
                            </form>


<%@include file="components/bodyfinal.jsp"%>



