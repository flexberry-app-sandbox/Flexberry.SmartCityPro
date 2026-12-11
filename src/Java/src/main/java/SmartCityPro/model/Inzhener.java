package SmartCityPro.model;

import org.eclipse.persistence.annotations.Convert;
import org.eclipse.persistence.annotations.Converter;
import SmartCityPro.utils.UUIDConverter;

import javax.persistence.*;
import java.util.UUID;


/**
 * Entity implementation class for Entity: Инженер
 */
@Entity(name = "IISSmartCityProИнженер")
@Table(schema = "public", name = "Инженер")
public class Inzhener {

    @Id
    @Converter(converterClass = UUIDConverter.class, name = "primarykey")
    @Convert("primarykey")
    @Column(name = "primarykey", length = 16, unique = true, nullable = false)
    private UUID primarykey;

    @Column(name = "Разряд")
    private Integer разряд;

    @Column(name = "Ставка")
    private String ставка;

    @Column(name = "НаДежурстве")
    private Boolean надежурстве;

    @Column(name = "ФИО")
    private String фио;

    @Column(name = "Телефон")
    private String телефон;

    @Column(name = "Активен")
    private Boolean активен;


    public Inzhener() {
        super();
    }

    public void setPrimarykey(UUID primarykey) {
        this.primarykey = primarykey;
    }

    public UUID getPrimarykey() {
        return primarykey;
    }

    public Integer getРазряд() {
      return разряд;
    }

    public void setРазряд(Integer разряд) {
      this.разряд = разряд;
    }

    public String getСтавка() {
      return ставка;
    }

    public void setСтавка(String ставка) {
      this.ставка = ставка;
    }

    public Boolean getНаДежурстве() {
      return надежурстве;
    }

    public void setНаДежурстве(Boolean надежурстве) {
      this.надежурстве = надежурстве;
    }

    public String getФИО() {
      return фио;
    }

    public void setФИО(String фио) {
      this.фио = фио;
    }

    public String getТелефон() {
      return телефон;
    }

    public void setТелефон(String телефон) {
      this.телефон = телефон;
    }

    public Boolean getАктивен() {
      return активен;
    }

    public void setАктивен(Boolean активен) {
      this.активен = активен;
    }


}