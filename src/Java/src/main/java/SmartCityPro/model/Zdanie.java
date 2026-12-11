package SmartCityPro.model;

import org.eclipse.persistence.annotations.Convert;
import org.eclipse.persistence.annotations.Converter;
import SmartCityPro.utils.UUIDConverter;

import javax.persistence.*;
import java.util.UUID;

import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmIgnore;
import java.util.Date;
import java.util.List;

/**
 * Entity implementation class for Entity: Здание
 */
@Entity(name = "IISSmartCityProЗдание")
@Table(schema = "public", name = "Здание")
public class Zdanie {

    @Id
    @Converter(converterClass = UUIDConverter.class, name = "primarykey")
    @Convert("primarykey")
    @Column(name = "primarykey", length = 16, unique = true, nullable = false)
    private UUID primarykey;

    @Column(name = "Номер")
    private Integer номер;

    @Column(name = "Адрес")
    private String адрес;

    @Column(name = "КолвоЭтажей")
    private Integer колвоэтажей;

    @Column(name = "Площадь")
    private Double площадь;

    @Column(name = "КадастрЦена")
    private String кадастрцена;

    @Column(name = "ЕстьЛифт")
    private Boolean естьлифт;

    @Column(name = "ДатаВвода")
    private Date датаввода;

    @Column(name = "Тип")
    private String тип;

    @Column(name = "Паспорт")
    private String паспорт;

    @EdmIgnore
    @Converter(converterClass = UUIDConverter.class, name = "Rajon")
    @Convert("Rajon")
    @Column(name = "Район", length = 16, unique = true, nullable = false)
    private UUID _rajonid;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "Rajon", insertable = false, updatable = false)
    private Rajon rajon;

    @OneToMany(mappedBy = "zdanie", fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
    private List<Pomeshhenie> pomeshhenies;


    public Zdanie() {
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

    public String getАдрес() {
      return адрес;
    }

    public void setАдрес(String адрес) {
      this.адрес = адрес;
    }

    public Integer getКолвоЭтажей() {
      return колвоэтажей;
    }

    public void setКолвоЭтажей(Integer колвоэтажей) {
      this.колвоэтажей = колвоэтажей;
    }

    public Double getПлощадь() {
      return площадь;
    }

    public void setПлощадь(Double площадь) {
      this.площадь = площадь;
    }

    public String getКадастрЦена() {
      return кадастрцена;
    }

    public void setКадастрЦена(String кадастрцена) {
      this.кадастрцена = кадастрцена;
    }

    public Boolean getЕстьЛифт() {
      return естьлифт;
    }

    public void setЕстьЛифт(Boolean естьлифт) {
      this.естьлифт = естьлифт;
    }

    public Date getДатаВвода() {
      return датаввода;
    }

    public void setДатаВвода(Date датаввода) {
      this.датаввода = датаввода;
    }

    public String getТип() {
      return тип;
    }

    public void setТип(String тип) {
      this.тип = тип;
    }

    public String getПаспорт() {
      return паспорт;
    }

    public void setПаспорт(String паспорт) {
      this.паспорт = паспорт;
    }


}