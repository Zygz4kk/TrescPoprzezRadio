package com.example.a4grudnia;

public class Pytanie {
    public Pytanie(String trescPytania, String odpa, String odpb, String odpc, String odpd, int indexPoprawnejOdpowiedzi) {
        TrescPytania = trescPytania;
        odpowiedzi = new String[]{
                odpa,odpb,odpc,odpd
        };
        indexUdzielonejOdpowiedzi = -1;
        this.indexPoprawnejOdpowiedzi = indexPoprawnejOdpowiedzi;
    }

    public String getTrescPytania() {
        return TrescPytania;
    }

    public String[] getOdpowiedzi() {
        return odpowiedzi;
    }
    public int getIndexPoprawnejOdpowiedzi(){
        return indexPoprawnejOdpowiedzi;
    }
    public void setIndexPoprawnejOdpowiedzi(int indexPoprawnejOdpowiedzi) {
        this.indexPoprawnejOdpowiedzi = indexPoprawnejOdpowiedzi;
    }
    public int getIndexUdzielonejOdpowiedzi() {
        return indexUdzielonejOdpowiedzi;
    }

    public void setIndexUdzielonejOdpowiedzi(int indexUdzielonejOdpowiedzi) {
        this.indexUdzielonejOdpowiedzi = indexUdzielonejOdpowiedzi;
    }

    private String TrescPytania;
    private String[] odpowiedzi;
    private int indexPoprawnejOdpowiedzi; //odp A to 0
    private int indexUdzielonejOdpowiedzi;

}
