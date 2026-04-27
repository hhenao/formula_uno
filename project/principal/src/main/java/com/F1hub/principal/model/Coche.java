package com.F1hub.principal.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.UUID;



/**
 *
 * @author Jordy
 */
@Entity
@Table(name = "auto", schema = "f1hub")
public class Coche {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "id_auto")
    private Long idAuto;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "codigo", nullable = false, length = 50, unique = true)
    private String codigo;

    @Column(name = "ers_curva_lenta", precision = 5, scale = 3)
    private BigDecimal ersCurvaLenta;

    @Column(name = "ers_curva_media", precision = 5, scale = 3)
    private BigDecimal ersCurvaMedia;

    @Column(name = "ers_curva_rapida", precision = 5, scale = 3)
    private BigDecimal ersCurvaRapida;

    @Column(name = "consumo", precision = 5, scale = 2)
    private BigDecimal consumo;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_equipo", nullable = false)
    private Equipo equipo;
    
    /*
    //Para crear el coche se debe asociar a un equipo/escuderia, es decir, a la que pertenece el responsable.    
    @ManyToOne
    @JoinColumn(name = "id_equipo", nullable = false) 
    private Equipo equipo;
    */
    
    public Coche() {
    }

    public Coche(String nombre, String codigo, BigDecimal ersCurvaLenta, BigDecimal ersCurvaMedia, BigDecimal ersCurvaRapida, BigDecimal consumo, Equipo equipo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.ersCurvaLenta = ersCurvaLenta;
        this.ersCurvaMedia = ersCurvaMedia;
        this.ersCurvaRapida = ersCurvaRapida;
        this.consumo = consumo;
        this.equipo = equipo;
    }

    

    public Long getIdAuto() {
        return idAuto;
    }

    public void setIdAuto(Long idAuto) {
        this.idAuto = idAuto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public BigDecimal getErsCurvaLenta() {
        return ersCurvaLenta;
    }

    public void setErsCurvaLenta(BigDecimal ersCurvaLenta) {
        this.ersCurvaLenta = ersCurvaLenta;
    }

    public BigDecimal getErsCurvaMedia() {
        return ersCurvaMedia;
    }

    public void setErsCurvaMedia(BigDecimal ersCurvaMedia) {
        this.ersCurvaMedia = ersCurvaMedia;
    }

    public BigDecimal getErsCurvaRapida() {
        return ersCurvaRapida;
    }

    public void setErsCurvaRapida(BigDecimal ersCurvaRapida) {
        this.ersCurvaRapida = ersCurvaRapida;
    }

    public BigDecimal getConsumo() {
        return consumo;
    }

    public void setConsumo(BigDecimal consumo) {
        this.consumo = consumo;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }
    
    

}
