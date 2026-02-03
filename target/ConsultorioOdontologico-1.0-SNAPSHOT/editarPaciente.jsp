<%@page import="logica.Paciente"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>
<%@page import="java.text.SimpleDateFormat"%>


<h1>Editar Pacientes</h1>
<p>Por favor actualice la información del paciente: </p>
<% 
    Paciente paciEditar= (Paciente)request.getSession().getAttribute("paciEditar");
%>

<form class="user" action="SvEditPacientes" method="POST">
                                <div class="form-group col">
                                     <!-- línea  de información del responsable-->
                                     <div class="col-sm-6 mb-3 ">
                                         <p>Datos del Acompañante:  </p>
                                             </div>
                                           <div class="col-sm-6 mb-3 ">
                                          <label>Tipo de documento:  <select  id="documento" name="documento" disabled>
                                                     <option  value="cedula"> Cédula </option>
                                                     <option  value="RC"> Registro civil </option>
                                                      <option  value="TI"> Tarjeta de identidad </option>
                                                     <option  value="DE"> Documento de extranjeria </option>
                                                 </select></label>
                                    </div>
                                          <div class="col-sm-6 mb-3 ">
                                        <input type="text" class="form-control form-control-user" id="docNum" name="docNum"
                                            placeholder="Documento N° " value="<%=paciEditar.getCedula()%>" readonly>
                                        </div>
                                      <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" id="nombreR" name="nombreR"
                                            placeholder="Nombre " value="<%=paciEditar.getNombre()%>">
                                    </div>
                                      <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" id="apellidoR" name="apellidoR"
                                            placeholder="Apellido" value="<%=paciEditar.getApellido()%>">
                                    </div>    
                                          <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" id="telefono" name="telefono"
                                            placeholder="Teléfono" value="<%=paciEditar.getTelefono()%>">
                                    </div>
                                      <div class="col-sm-6 mb-3">
                                        <input type="email" class="form-control form-control-user" id="correo_electronico" name="correo_electronico"
                                            placeholder="Correo Electrónico" value="<%=paciEditar.getCorreo_electronico()%>">
                                    </div>
                                         <div class="col-sm-6 mb-3">
                                             <% SimpleDateFormat sdf= new SimpleDateFormat("yyyy-MM-dd");
                                             String fechaF= sdf.format(paciEditar.getFecha_nac());
                                             %>
                                        <input type="date" class="form-control form-control-user" id="fechanac" name="fechanac"
                                            placeholder="Fecha de Nacimiento" value="<%=fechaF%>" readonly>
                                    </div>
                                          <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" id="parentesco" name="parentesco"
                                            placeholder="Parentesco" value="<%=(paciEditar.getUnResponsable()!= null )? paciEditar.getUnResponsable().getParentesco(): ""%>">
                                    </div>         
                                </div>
                                     <div class="col-sm-6 mb-3">
                                         <p>Datos del Paciente:  </p>
                                         </div>
                                     <div class="col-sm-6 mb-3">
                                          <label>Afiliado a EPS:  <select  id="eps" name="eps" value="<%=paciEditar.isTiene_EPS()%>">
                                                     <option  value="true"> Si </option>
                                                     <option  value="false"> No </option>
                                                 </select></label>
                                     </div>
                                    <div class="col-sm-6 mb-3 ">
                                        <label>Tipo de documento:  <select  id="documento" name="documento" disabled>
                                                     <option  value="cedula"> Cédula </option>
                                                     <option  value="RC"> Registro civil </option>
                                                      <option  value="TI"> Tarjeta de identidad </option>
                                                     <option  value="DE"> Documento de extranjeria </option>
                                                 </select></label>
                                    </div>
                                     <div class="col-sm-6 mb-3 ">
                                        <input type="text" class="form-control form-control-user" id="docNum" name="docNumP"
                                            placeholder="Documento N° " value="<%=paciEditar.getCedula()%>" readonly>
                                        </div>
                                    <div class="col-sm-6 mb-3 ">
                                        <input type="text" class="form-control form-control-user" id="nombre" name="nombreP"
                                            placeholder="Nombre" value="<%=paciEditar.getNombre()%>">
                                    </div>
                                    <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" id="apellido" name="apellidoP"
                                            placeholder="Apellido" value="<%=paciEditar.getApellido()%>">
                                    </div>
                                     <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" id="telefono" name="telefonoP"
                                            placeholder="Teléfono" value="<%=paciEditar.getTelefono()%>">
                                    </div>
                                      <div class="col-sm-6 mb-3">
                                        <input type="email" class="form-control form-control-user" id="correo_electronico" name="correo_electronicoP"
                                            placeholder="Correo Electrónico" value="<%=paciEditar.getCorreo_electronico()%>">
                                    </div>
                                      <div class="col-sm-6 mb-3">
                                          <% SimpleDateFormat sdfp= new SimpleDateFormat("yyyy-MM-dd");
                                             String fechaFP= sdfp.format(paciEditar.getFecha_nac());
                                             %>
                                        <input type="date" class="form-control form-control-user" id="fechanacP" name="fechanacP"
                                            placeholder="Fecha de Nacimiento" value="<%=fechaFP%>" readonly>
                                    </div>
                                      <div class="col-sm-6 mb-3">
                                        <input type="text" class="form-control form-control-user" id="rh" name="rh"
                                            placeholder="RH" value="<%=paciEditar.getRH()%>">
                                    </div>
                                    <br>
                                     
                               <button  class="btn btn-primary btn-user btn-block" type="submit">
                                   Editar Paciente
                                </button>
                          
                            </form>


<%@include file="components/bodyfinal.jsp"%>



