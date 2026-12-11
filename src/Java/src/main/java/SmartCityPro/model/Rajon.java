package SmartCityPro.model;

import org.eclipse.persistence.annotations.Convert;
import org.eclipse.persistence.annotations.Converter;
import SmartCityPro.utils.UUIDConverter;

import javax.persistence.*;
import java.util.UUID;

import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmIgnore;

/**
 * Entity implementation class for Entity: Район
 */
@Entity(name = "IISSmartCityProРайон")
@Table(schema = "public", name = "Район")
public class Rajon {

    @Id
    @Converter(converterClass = UUIDConverter.class, name = "primarykey")
    @Convert("primarykey")
    @Column(name = "primarykey", length = 16, unique = true, nullable = false)
    private UUID primarykey;

    @Column(name = "Название")
    private String название;

    @Column(name = "Индекс")
    private String индекс;

    @Column(name = "Площадь")
    private Double площадь;

    @Column(name = "Население")
    private Integer население;

    @EdmIgnore
    @Converter(converterClass = UUIDConverter.class, name = "Gorod")
    @Convert("Gorod")
    @Column(name = "Город", length = 16, unique = true, nullable = false)
    private UUID _gorodid;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "Gorod", insertable = false, updatable = false)
    private Gorod gorod;


    public Rajon() {
        super();
    }

    public void setPrimarykey(UUID primarykey) {
        this.primarykey = primarykey;
    }

    public UUID getPrimarykey() {
        return primarykey;
    }

    public String getНазвание() {
      return название;
    }

    public void setНазвание(String название) {
      this.название = название;
    }

    public String getИндекс() {
      return индекс;
    }

    public void setИндекс(String индекс) {
      this.индекс = индекс;
    }

    public Double getПлощадь() {
      return площадь;
    }

    public void setПлощадь(Double площадь) {
      this.площадь = площадь;
    }

    public Integer getНаселение() {
      return население;
    }

    public void setНаселение(Integer население) {
      this.население = население;
    }


}