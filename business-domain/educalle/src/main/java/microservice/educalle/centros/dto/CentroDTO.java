package microservice.educalle.centros.dto;

import lombok.Data;

@Data
public class CentroDTO {

    private Long idEspInterv;
    private Long idUnidadOrganica;
    private String nombreUnidad;
    private Integer centroUbigeo;
    private String departamento;
    private String provincia;
    private String distrito;
    private Long idPersonal;
    private String respDirector;
    private String tipoCentro;
}