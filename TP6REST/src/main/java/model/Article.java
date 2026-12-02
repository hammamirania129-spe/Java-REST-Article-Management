package model;

import java.io.Serializable;
import javax.xml.bind.annotation.XmlRootElement;
@XmlRootElement
public class Article implements Serializable {

    private static final long serialVersionUID = -6787627531626381012L;

    private int code;
    private String designation;
    private float prixHT;
    private float prixTTC;
    private float marge;
    private float remise;
    private float TVA;

    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public float getPrixHT() { return prixHT; }
    public void setPrixHT(float prixHT) { this.prixHT = prixHT; }

    public float getPrixTTC() { return prixTTC; }
    public void setPrixTTC(float prixTTC) { this.prixTTC = prixTTC; }

    public float getMarge() { return marge; }
    public void setMarge(float marge) { this.marge = marge; }

    public float getRemise() { return remise; }
    public void setRemise(float remise) { this.remise = remise; }

    public float getTVA() { return TVA; }
    public void setTVA(float tVA) { TVA = tVA; }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + code;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Article other = (Article) obj;
        return code == other.code;
    }

    @Override
    public String toString() {
        return "Article [code=" + code + ", designation=" + designation
                + ", prixHT=" + prixHT + ", prixTTC=" + prixTTC
                + ", marge=" + marge + ", remise=" + remise + ", TVA=" + TVA + "]";
    }
}
