package modelos;

public class productoModelo {

    private String idproducto;
    private String nomproducto;

    public productoModelo(String idproducto, String nomproducto) {
        this.idproducto = idproducto;
        this.nomproducto = nomproducto;
    }

    public String getId_producto() {
        return idproducto;
    }

    public void setId_producto(String id_producto) {
        this.idproducto = id_producto;
    }

    public String getNom_producto() {
        return nomproducto;
    }

    public void setNom_producto(String nom_producto) {
        this.nomproducto = nom_producto;
    }

    public String verInof() {
        String info = "ID: " + this.idproducto + "\n"
                + "nombre: " + this.nomproducto;
        return info;
    }
}
    


