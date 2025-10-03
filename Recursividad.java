public class Recursividad{
        public static void mensaje (String cadena, int i){
            if (i<=10){
                String guion="";
                for(int j=0; j<i;j++){
                    guion+="_";
                }
                System.out.println(cadena);
                System.out.println(i+""+cadena+guion);
                mensaje(cadena, i+1);
            }
        }
        public static void main(String[] args) {
            mensaje("_", 1);
        }
    }
    