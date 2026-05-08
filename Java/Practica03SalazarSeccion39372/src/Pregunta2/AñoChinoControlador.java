package Pregunta2;

/**
 *
 * @author LAB-USR-LNORTE
 */
public class AñoChinoControlador {
    private AñoChinoModelo modelo;
    
    public AñoChinoControlador() {
       modelo = new AñoChinoModelo();
    }
    
    public String[] calcularSigno(int año) {
                
        String[] signo = new String[2];
        for (int i = 0; i < modelo.getRata().length; i++) {
            if (modelo.getRata()[i] == año) {
                signo[0] = "RATA";
                signo[1] = "src/img/Rata.jpg";
            } else if (modelo.getBuey()[i] == año) {
                signo[0] = "BUEY";
                signo[1] = "src/img/Buey.jpg";
            } else if (modelo.getTigre()[i] == año) {
                signo[0] = "TIGRE";
                signo[1] = "src/img/Tigre.jpg";
            } else if (modelo.getConejo()[i] == año) {
                signo[0] = "CONEJO";
                signo[1] = "src/img/Conejo.jpg";
            } else if (modelo.getDragon()[i] == año) {
                signo[0] = "DRAGON";
                signo[1] = "src/img/Dragon.jpg";
            } else if (modelo.getSerpiente()[i] == año) {
                signo[0] = "SERPIENTE";
                signo[1] = "src/img/Serpiente.jpg";
            } else if (modelo.getCaballo()[i] == año) {
                signo[0] = "CABALLO";
                signo[1] = "src/img/Caballo.jpg";
            } else if (modelo.getCabra()[i] == año) {
                signo[0] = "CABRA";
                signo[1] = "src/img/Cabra.jpg";
            } else if (modelo.getMono()[i] == año) {
                signo[0] = "MONO";
                signo[1] = "src/img/Mono.jpg";
            } else if (modelo.getGallo()[i] == año) {
                signo[0] = "GALLO";
                signo[1] = "src/img/Gallo.jpg";
            } else if (modelo.getPerro()[i] == año) {
                signo[0] = "PERRO";
                signo[1] = "src/img/Perro.jpg";
            } else if (modelo.getCerdo()[i] == año) {
                signo[0] = "CERDO";
                signo[1] = "src/img/Cerdo.jpg";
            }
        }        
        return signo;
    }    
    
    public String calcularSignoZodiacal(String mes, String dia) {
        String signoZodiacal = "";        
        int diaInt = Integer.parseInt(dia); // Convertir el día a un entero

        switch (mes.toLowerCase()) {
            case "enero":
                if (diaInt >= 1 && diaInt <= 19) {
                    signoZodiacal = "Capricornio";
                } else if (diaInt >= 20 && diaInt <= 31) {
                    signoZodiacal = "Acuario";
                }
                break;
            case "febrero":
                if (diaInt >= 1 && diaInt <= 18) {
                    signoZodiacal = "Acuario";
                } else if (diaInt >= 19 && diaInt <= 29) { // Considerando año bisiesto
                    signoZodiacal = "Piscis";
                }
                break;
            case "marzo":
                if (diaInt >= 1 && diaInt <= 20) {
                    signoZodiacal = "Piscis";
                } else if (diaInt >= 21 && diaInt <= 31) {
                    signoZodiacal = "Aries";
                }
                break;
            case "abril":
                if (diaInt >= 1 && diaInt <= 19) {
                    signoZodiacal = "Aries";
                } else if (diaInt >= 20 && diaInt <= 30) {
                    signoZodiacal = "Tauro";
                }
                break;
            case "mayo":
                if (diaInt >= 1 && diaInt <= 20) {
                    signoZodiacal = "Tauro";
                } else if (diaInt >= 21 && diaInt <= 31) {
                    signoZodiacal = "Géminis";
                }
                break;
            case "junio":
                if (diaInt >= 1 && diaInt <= 20) {
                    signoZodiacal = "Géminis";
                } else if (diaInt >= 21 && diaInt <= 30) {
                    signoZodiacal = "Cáncer";
                }
                break;
            case "julio":
                if (diaInt >= 1 && diaInt <= 22) {
                    signoZodiacal = "Cáncer";
                } else if (diaInt >= 23 && diaInt <= 31) {
                    signoZodiacal = "Leo";
                }
                break;
            case "agosto":
                if (diaInt >= 1 && diaInt <= 22) {
                    signoZodiacal = "Leo";
                } else if (diaInt >= 23 && diaInt <= 31) {
                    signoZodiacal = "Virgo";
                }
                break;
            case "septiembre":
                if (diaInt >= 1 && diaInt <= 22) {
                    signoZodiacal = "Virgo";
                } else if (diaInt >= 23 && diaInt <= 30) {
                    signoZodiacal = "Libra";
                }
                break;
            case "octubre":
                if (diaInt >= 1 && diaInt <= 22) {
                    signoZodiacal = "Libra";
                } else if (diaInt >= 23 && diaInt <= 31) {
                    signoZodiacal = "Escorpio";
                }
                break;
            case "noviembre":
                if (diaInt >= 1 && diaInt <= 21) {
                    signoZodiacal = "Escorpio";
                } else if (diaInt >= 22 && diaInt <= 30) {
                    signoZodiacal = "Sagitario";
                }
                break;
            case "diciembre":
                if (diaInt >= 1 && diaInt <= 21) {
                    signoZodiacal = "Sagitario";
                } else if (diaInt >= 22 && diaInt <= 31) {
                    signoZodiacal = "Capricornio";
                }
                break;
            default:
                return "Mes no válido, escriba en texto y minuscula"; // Manejo de errores para meses no válidos
        }

        return signoZodiacal;
    }
}
