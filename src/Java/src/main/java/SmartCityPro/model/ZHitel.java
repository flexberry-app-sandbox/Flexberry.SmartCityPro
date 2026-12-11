package SmartCityPro.model;

import org.eclipse.persistence.annotations.Convert;
import org.eclipse.persistence.annotations.Converter;
import SmartCityPro.utils.UUIDConverter;

import javax.persistence.*;
import java.util.UUID;

import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmIgnore;
import java.util.Date;

/**
 * Entity implementation class for Entity: Житель
 */
@Entity(name = "IISSmartCityProЖитель")
@Table(schema = "public", name = "Житель")
public class ZHitel {

    @Id
    @Converter(converterClass = UUIDConverter.class, name = "primarykey")
    @Convert("primarykey")
    @Column(name = "primarykey", length = 16, unique = true, nullable = false)
    private UUID primarykey;

    @Column(name = "ДатаЗаезда")
    private Date датазаезда;

    @Column(name = "Льготник")
    private Boolean льготник;

    @Column(name = "Email")
    private String email;

    @Column(name = "ФИО")
    private String фио;

    @Column(name = "Телефон")
    private String телефон;

    @Column(name = "Активен")
    private Boolean активен;

    @EdmIgnore
    @Converter(converterClass = UUIDConverter.class, name = "Pomeshhenie")
    @Convert("Pomeshhenie")
    @Column(name = "Помещение", length = 16, unique = true, nullable = false)
    private UUID _pomeshhenieid;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "Pomeshhenie", insertable = false, updatable = false)
    private Pomeshhenie pomeshhenie;


    public ZHitel() {
        super();
    }

    public void setPrimarykey(UUID primarykey) {
        this.primarykey = primarykey;
    }

    public UUID getPrimarykey() {
        return primarykey;
    }

    public Date getДатаЗаезда() {
      return датазаезда;
    }

    public void setДатаЗаезда(Date датазаезда) {
      this.датазаезда = датазаезда;
    }

    public Boolean getЛьготник() {
      return льготник;
    }

    public void setЛьготник(Boolean льготник) {
      this.льготник = льготник;
    }

    public String getEmail() {
      return email;
    }

    public void setEmail(String email) {
      this.email = email;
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