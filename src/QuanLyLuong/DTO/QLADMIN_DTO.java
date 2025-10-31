/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package QuanLyLuong.DTO;

/**
 *
 * @author Admin
 */
public class QLADMIN_DTO {

    private int PCNVHC;
    private float HSLTCNVHC;
    private int PCCN;
    private float A;
    private float B;
    private float C;
    private float D;

    public QLADMIN_DTO() {
    }

    public QLADMIN_DTO(int PCNVHC, float HSLTCNVHC, int PCCN, float A, float B, float C, float D) {
        this.PCNVHC = PCNVHC;
        this.HSLTCNVHC = HSLTCNVHC;
        this.PCCN = PCCN;
        this.A = A;
        this.B = B;
        this.C = C;
        this.D = D;
    }

    public int getPCNVHC() {
        return PCNVHC;
    }

    public float getHSLTCNVHC() {
        return HSLTCNVHC;
    }

    public int getPCCN() {
        return PCCN;
    }

    public float getA() {
        return A;
    }

    public float getB() {
        return B;
    }

    public float getC() {
        return C;
    }

    public float getD() {
        return D;
    }

    public void setPCNVHC(int PCNVHC) {
        this.PCNVHC = PCNVHC;
    }

    public void setHSLTCNVHC(float HSLTCNVHC) {
        this.HSLTCNVHC = HSLTCNVHC;
    }

    public void setPCCN(int PCCN) {
        this.PCCN = PCCN;
    }

    public void setA(float A) {
        this.A = A;
    }

    public void setB(float B) {
        this.B = B;
    }

    public void setC(float C) {
        this.C = C;
    }

    public void setD(float D) {
        this.D = D;
    }

}
