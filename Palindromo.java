public class Palindromo {
    public static boolean Palindromo1(String palabra,int inicio, int fin)
    {
        if (inicio>=fin){
            return true;
        }
        if(palabra.charAt(inicio)!=palabra.charAt(fin))
        {
            return false;
        }
        return Palindromo1(palabra, inicio+1, fin-1);
    }
    public static void main(String[] args){
        String palabra="hola";
        if (Palindromo1(palabra,0, palabra.length()-1)){
            System.out.println(palabra+"Es palindromo");
        }else{
            System.out.println(palabra+"No es palindromo");
        }
    }
}

