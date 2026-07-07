package br.com.gestcondominio.condominium.entities;

import br.com.gestcondominio.condominium.enums.UnitType;
import br.com.gestcondominio.core.audit.listener.AuditEntityListener;
import br.com.gestcondominio.core.enums.BlockUnit;
import br.com.gestcondominio.core.enums.SituationUnit;
import br.com.gestcondominio.people.entities.Resident;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "units")
@EntityListeners(AuditEntityListener.class)
public class Unit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true) private String code;
    private Integer num;
    private String street;
    @Enumerated(EnumType.STRING) private BlockUnit block;
    @Enumerated(EnumType.STRING) private SituationUnit situation;
    @Column(nullable = false, precision = 10, scale = 4) private BigDecimal permillage;
    @Column(nullable = false) private boolean active = true;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private UnitType type;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "condominium_id", nullable = false)
    private Condominium condominium;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "resident_id", nullable = false)
    private Resident resident;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public Integer getNum() { return num; }
    public void setNum(Integer num) { this.num = num; }
    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }
    public BlockUnit getBlock() { return block; }
    public void setBlock(BlockUnit block) { this.block = block; }
    public SituationUnit getSituation() { return situation; }
    public void setSituation(SituationUnit situation) { this.situation = situation; }
    public BigDecimal getPermillage() { return permillage; }
    public void setPermillage(BigDecimal permillage) { this.permillage = permillage; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public UnitType getType() { return type; }
    public void setType(UnitType type) { this.type = type; }
    public Condominium getCondominium() { return condominium; }
    public void setCondominium(Condominium condominium) { this.condominium = condominium; }
    public Resident getResident() { return resident; }
    public void setResident(Resident resident) { this.resident = resident; }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof Unit unit)) return false; return Objects.equals(id, unit.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
