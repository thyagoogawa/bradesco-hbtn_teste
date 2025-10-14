public class Person {

    public static final String CARACTERES_ESPECIAIS = "áéíóúç!?.,;:+-×÷=<>$€£¥@#&*%^~";
    public static final String LETRAS_MAIUSCULAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final String NUMEROS = "0123456789";

    public boolean checkUser(String username) {
        if (username.length() < 8) {
            return false;
        }
        if (isStringContainsCharacter(username, CARACTERES_ESPECIAIS)) {
            return false;
        }

        return true;
    }

    public boolean checkPassword(String password) {
        if ( !isStringContainsCharacter(password, LETRAS_MAIUSCULAS)) {
            return false;
        }
        if ( !isStringContainsCharacter(password, NUMEROS)) {
            return false;
        }
        if ( !isStringContainsCharacter(password, CARACTERES_ESPECIAIS)) {
            return false;
        }
        if (password.length() < 8) {
            return false;
        }

        return true;
    }

    private boolean isStringContainsCharacter(String stringVerificada, String charsDeVerificacao) {
        for (int i = 0; i < charsDeVerificacao.length(); i++) {
            if (stringVerificada.indexOf(charsDeVerificacao.charAt(i)) >= 0) {
                return true;
            }
        }
        return false;
    }

}