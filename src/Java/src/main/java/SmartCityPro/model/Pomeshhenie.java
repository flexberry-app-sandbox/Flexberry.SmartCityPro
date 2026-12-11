package SmartCityPro.model;

import org.eclipse.persistence.annotations.Convert;
import org.eclipse.persistence.annotations.Converter;
import SmartCityPro.utils.UUIDConverter;

import javax.persistence.*;
import java.util.UUID;

import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmIgnore;

/**
 * Entity implementation class for Entity: Помещение
 */
@Entity(name = "IISSmartCityProПомещение")
@Table(schema = "public", name = "Помещение")
public class Pomeshhenie {

    @Id
    @Converter(converterClass = UUIDConverter.class, name = "primarykey")
    @Convert("primarykey")
    @Column(name = "primarykey", length = 16, unique = true, nullable = false)
    private UUID primarykey;

    @Column(name = "Номер")
    private Integer номер;

    @Column(name = "Этаж")
    private Integer этаж;

    @Column(name = "Комнат")
    private Integer комнат;

    @Column(name = "Площадь")
    private Double площадь;

    @Column(name = "Тариф")
    private String тариф;

    @Column(name = "Приватиз")
    private Boolean приватиз;

    @Column(name = "Статус")
    private String статус;

    @EdmIgnore
    @Converter(converterClass = UUIDConverter.class, name = "Zdanie")
    @Convert("Zdanie")
    @Column(name = "Здание", length = 16, unique = true, nullable = false)
    private UUID _zdanieid;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "Zdanie", insertable = false, updatable = false)
    private Zdanie zdanie;


    public Pomeshhenie() {
        super();
    }

    public void setPrimarykey(UUID primarykey) {
        this.primarykey = primarykey;
    }

    public UUID getPrimarykey() {
        return primarykey;
    }

    public Integer getНомер() {
      return номер;
    }

    public void setНомер(Integer номер) {
      this.номер = номер;
    }

    public Integer getЭтаж() {
      return этаж;
    }

    public void setЭтаж(Integer этаж) {
      this.этаж = этаж;
    }

    public Integer getКомнат() {
      return комнат;
    }

    public void setКомнат(Integer комнат) {
      this.комнат = комнат;
    }

    public Double getПлощадь() {
      return площадь;
    }

    public void setПлощадь(Double площадь) {
      this.площадь = площадь;
    }

    public String getТариф() {
      return тариф;
    }

    public void setТариф(String тариф) {
      this.тариф = тариф;
    }

    public Boolean getПриватиз() {
      return приватиз;
    }

    public void setПриватиз(Boolean приватиз) {
      this.приватиз = приватиз;
    }

    public String getСтатус() {
      return статус;
    }

    public void setСтатус(String статус) {
      this.статус = статус;
    }


}