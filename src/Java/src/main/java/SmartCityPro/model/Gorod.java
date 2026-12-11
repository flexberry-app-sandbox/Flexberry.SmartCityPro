package SmartCityPro.model;

import org.eclipse.persistence.annotations.Convert;
import org.eclipse.persistence.annotations.Converter;
import SmartCityPro.utils.UUIDConverter;

import javax.persistence.*;
import java.util.UUID;

import java.util.Date;

/**
 * Entity implementation class for Entity: Город
 */
@Entity(name = "IISSmartCityProГород")
@Table(schema = "public", name = "Город")
public class Gorod {

    @Id
    @Converter(converterClass = UUIDConverter.class, name = "primarykey")
    @Convert("primarykey")
    @Column(name = "primarykey", length = 16, unique = true, nullable = false)
    private UUID primarykey;

    @Column(name = "Наименование")
    private String наименование;

    @Column(name = "Площадь")
    private Double площадь;

    @Column(name = "Население")
    private Integer население;

    @Column(name = "Бюджет")
    private String бюджет;

    @Column(name = "Столица")
    private Boolean столица;

    @Column(name = "ДатаОснования")
    private Date датаоснования;


    public Gorod() {
        super();
    }

    public void setPrimarykey(UUID primarykey) {
        this.primarykey = primarykey;
    }

    public UUID getPrimarykey() {
        return primarykey;
    }

    public String getНаименование() {
      return наименование;
    }

    public void setНаименование(String наименование) {
      this.наименование = наименование;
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

    public String getБюджет() {
      return бюджет;
    }

    public void setБюджет(String бюджет) {
      this.бюджет = бюджет;
    }

    public Boolean getСтолица() {
      return столица;
    }

    public void setСтолица(Boolean столица) {
      this.столица = столица;
    }

    public Date getДатаОснования() {
      return датаоснования;
    }

    public void setДатаОснования(Date датаоснования) {
      this.датаоснования = датаоснования;
    }


}