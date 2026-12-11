package SmartCityPro.model;

import org.eclipse.persistence.annotations.Convert;
import org.eclipse.persistence.annotations.Converter;
import SmartCityPro.utils.UUIDConverter;

import javax.persistence.*;
import java.util.UUID;

import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmIgnore;
import java.util.Date;

/**
 * Entity implementation class for Entity: Заявка
 */
@Entity(name = "IISSmartCityProЗаявка")
@Table(schema = "public", name = "Заявка")
public class Zayavka {

    @Id
    @Converter(converterClass = UUIDConverter.class, name = "primarykey")
    @Convert("primarykey")
    @Column(name = "primarykey", length = 16, unique = true, nullable = false)
    private UUID primarykey;

    @Column(name = "Тема")
    private String тема;

    @Column(name = "Описание")
    private String описание;

    @Column(name = "ДатаСоздания")
    private Date датасоздания;

    @Column(name = "Срочная")
    private Boolean срочная;

    @Column(name = "Смета")
    private String смета;

    @Column(name = "Важность")
    private String важность;

    @Column(name = "Решена")
    private Boolean решена;

    @EdmIgnore
    @Converter(converterClass = UUIDConverter.class, name = "ZHitel")
    @Convert("ZHitel")
    @Column(name = "Житель", length = 16, unique = true, nullable = false)
    private UUID _zhitelid;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "ZHitel", insertable = false, updatable = false)
    private ZHitel zhitel;

    @EdmIgnore
    @Converter(converterClass = UUIDConverter.class, name = "Inzhener")
    @Convert("Inzhener")
    @Column(name = "Инженер", length = 16, unique = true, nullable = false)
    private UUID _inzhenerid;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "Inzhener", insertable = false, updatable = false)
    private Inzhener inzhener;

    @EdmIgnore
    @Converter(converterClass = UUIDConverter.class, name = "Zdanie")
    @Convert("Zdanie")
    @Column(name = "Здание", length = 16, unique = true, nullable = false)
    private UUID _zdanieid;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "Zdanie", insertable = false, updatable = false)
    private Zdanie zdanie;


    public Zayavka() {
        super();
    }

    public void setPrimarykey(UUID primarykey) {
        this.primarykey = primarykey;
    }

    public UUID getPrimarykey() {
        return primarykey;
    }

    public String getТема() {
      return тема;
    }

    public void setТема(String тема) {
      this.тема = тема;
    }

    public String getОписание() {
      return описание;
    }

    public void setОписание(String описание) {
      this.описание = описание;
    }

    public Date getДатаСоздания() {
      return датасоздания;
    }

    public void setДатаСоздания(Date датасоздания) {
      this.датасоздания = датасоздания;
    }

    public Boolean getСрочная() {
      return срочная;
    }

    public void setСрочная(Boolean срочная) {
      this.срочная = срочная;
    }

    public String getСмета() {
      return смета;
    }

    public void setСмета(String смета) {
      this.смета = смета;
    }

    public String getВажность() {
      return важность;
    }

    public void setВажность(String важность) {
      this.важность = важность;
    }

    public Boolean getРешена() {
      return решена;
    }

    public void setРешена(Boolean решена) {
      this.решена = решена;
    }


}