<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="components/header.jsp"%>
<%@include file="components/bodyprimeraparte.jsp"%>



<div class="container-fluid" style="text-align: center">
    <div>
        <h1 style="font-size: 20px;">Ingreso nuevo Turno</h1>  
    </div>
    <div>
         <p>Por favor diligencie el siguiente formulario: </p>
    </div>
    <br>
<form class="user" action="SvTurnos" method="POST">
                                <div class="form-group row">        
                                      <div class="col-sm-3 mb-3">
                                        <input type="date" class="form-control form-control-user" id="fechaTurno" name="fechaTurno"
                                            placeholder="Fecha Turno"required>
                                    </div>
                                       <div class="col-sm-3 mb-3">
                                        <input type="time" class="form-control form-control-user" id="horaTurno" name="horaTurno"
                                            placeholder="Hora Turno" required>
                                    </div>                 
                                   <div class="col-sm-3 mb-3">
                                    <textarea type="text" class="form-control form-control-user" placeholder="Motivo consulta" id="motivoConsul" 
                                              name="motivoConsul" style="height: 50px" required> </textarea>
                                  </div>
                                    
                                     <!-- línea  de información del especielista -->
                                       <div class="col-sm-3 mb-3">
                                        <input type="text" class="form-control form-control-user" id="IdOdontologo" name="IdOdontologo"
                                            placeholder="Número ID del especialista"required>
                                    </div>
                                      <!-- línea  de información de los  pacientes -->
                                       <div class="col-sm-3 mb-3">
                                        <input type="text" class="form-control form-control-user" id="idPaciente" name="idPaciente"
                                            placeholder="Número ID del Paciente" required>
                                    </div>     
                                </div>
                                    <div class=" text-center">
                               <button  class=  "btn btn-primary btn-user" type="submit"  style="width: 200px ;">
                                   Crear Turno
                                </button>
                                          </div>
                            
                            </form>
</div>
                           
                                    


<%@include file="components/bodyfinal.jsp"%>



