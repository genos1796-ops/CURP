package newpackage;

public class Curp {

    private String nombre;
    private String paterno;
    private String materno;
    private String dia;
    private String mes;
    private String año;
    private String entidad;
    private String sexo;

    public Curp() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPaterno() {
        return paterno;
    }

    public void setPaterno(String paterno) {
        this.paterno = paterno;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public String getAño() {
        return año;
    }

    public void setAño(String año) {
        this.año = año;
    }

    public String getEntidad() {
        return entidad;
    }

    public void setEntidad(String entidad) {
        this.entidad = entidad;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String CalcularCurp(
            String nombre,
            String paterno,
            String materno,
            String dia,
            String mes,
            String año,
            String entidad,
            String sexo) {

        String curp = "";
        char c1 = obtenerPrimeraLetra(paterno);
        char c2 = obtenerPrimeraVocal(paterno);
        char c3 = obtenerPrimeraLetra(materno);
        char c4 = obtenerPrimeraLetra(nombre);
        char c14 = obtenerPrimeraConsonanteInterna(paterno);
        char c15 = obtenerPrimeraConsonanteInterna(materno);
        char c16 = obtenerPrimeraConsonanteInterna(nombre);
        String estado = obtenerCodigoEntidad(entidad);
        String anio = año.substring(año.length()-2);
        curp = ""
                + c1
                + c2
                + c3
                + c4
                + anio
                + mes
                + dia
                + sexo
                + estado
                + c14
                + c15
                + c16;
                
        return curp;
    }

    public static char obtenerPrimeraLetra(String texto) {
        String textoMayuscula = texto.toUpperCase();

        for (int i = 0; i < textoMayuscula.length(); i++) {
            char c = textoMayuscula.charAt(i);
            if (Character.isLetter(c)) {
                return c;
            }
        }
        return '\0';
    }

    public static char obtenerPrimeraVocal(String texto) {
        String textoMayuscula = texto.toUpperCase();

        for (int i = 0; i < textoMayuscula.length(); i++) {
            char c = textoMayuscula.charAt(i);
            if (String.valueOf(c).matches("[AEIOU]")) {
                return c;
            }
        }
        return '\0';
    }

    public static char obtenerPrimeraConsonante(String texto) {
        String textoMayuscula = texto.toUpperCase();

        for (int i = 0; i < textoMayuscula.length(); i++) {
            char c = textoMayuscula.charAt(i);
            if (String.valueOf(c).matches("[B-DF-HJ-NP-TV-Z]")) {
                return c;
            }
        }
        return '\0';
    }

    public static char obtenerPrimeraConsonanteInterna(String texto) {
        String textoMayuscula = texto.toUpperCase();

        for (int i = 1; i < textoMayuscula.length(); i++) {
            char c = textoMayuscula.charAt(i);
            if (String.valueOf(c).matches("[B-DF-HJ-NP-TV-Z]")) {
                return c;
            }
        }
        return '\0';
    }

    public static String obtenerCodigoEntidad(String entidad) {

        String estado = entidad.toUpperCase().trim();

        switch (estado) {
            case "AGUASCALIENTES":
                return "AS";
            case "BAJA CALIFORNIA":
                return "BC";
            case "BAJA CALIFORNIA SUR":
                return "BS";
            case "CAMPECHE":
                return "CC";
            case "COAHUILA":
            case "COAHUILA DE ZARAGOZA":
                return "CL";
            case "COLIMA":
                return "CM";
            case "CHIAPAS":
                return "CS";
            case "CHIHUAHUA":
                return "CH";
            case "CIUDAD DE MÉXICO":
            case "CIUDAD DE MEXICO":
            case "CDMX":
            case "DISTRITO FEDERAL":
            case "DF":
                return "DF";
            case "DURANGO":
                return "DG";
            case "GUANAJUATO":
                return "GT";
            case "GUERRERO":
                return "GR";
            case "HIDALGO":
                return "HG";
            case "JALISCO":
                return "JC";
            case "MÉXICO":
            case "MEXICO":
                return "MC";
            case "MICHOACÁN":
            case "MICHOACAN":
            case "MICHOACÁN DE OCAMPO":
                return "MN";
            case "MORELOS":
                return "MS";
            case "NAYARIT":
                return "NT";
            case "NUEVO LEÓN":
            case "NUEVO LEON":
                return "NL";
            case "OAXACA":
                return "OC";
            case "PUEBLA":
                return "PL";
            case "QUERÉTARO":
            case "QUERETARO":
                return "QT";
            case "QUINTANA ROO":
                return "QR";
            case "SAN LUIS POTOSÍ":
            case "SAN LUIS POTOSI":
                return "SP";
            case "SINALOA":
                return "SL";
            case "SONORA":
                return "SR";
            case "TABASCO":
                return "TC";
            case "TAMAULIPAS":
                return "TS";
            case "TLAXCALA":
                return "TL";
            case "VERACRUZ":
            case "VERACRUZ DE IGNACIO DE LA LLAVE":
                return "VZ";
            case "YUCATÁN":
            case "YUCATAN":
                return "YN";
            case "ZACATECAS":
                return "ZS";
            case "EXTRANJERO":
            case "NACIDO EN EL EXTRANJERO":
                return "NE";

            default:
                return "NE"; // Por defecto extranjero o no especificado
        }
    }

}
