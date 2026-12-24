package model;

public class Review {
    private String email;
    private String text;

    public Review(String email, String text){
        setEmail(email);
        setText(text);
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        if(email == null) {
            throw new IllegalArgumentException("Email cannot be null!");
        }
        email = email.trim();
        if(isEmailValid(email)) {
            this.email = email;
        }
    }
    public String getText() {
        return text;
    }
    public void setText(String text) {
        if(text == null || text.isBlank()) {
            throw new IllegalArgumentException("Your review cannot be blank!");
        }
        text = text.trim();
        if(text.length() > 200){
            throw new IllegalArgumentException("Your review cannot be more than 200 characters!");
        }
        this.text = text;
    }

    private static boolean isEmailValid(String email){
        if(email == null || email.isBlank()){
            throw new IllegalArgumentException("Email can't be null or blank");
        }
        for(int i = 0; i < email.length(); i++){
            if(Character.isWhitespace(email.charAt(i))){
                throw new IllegalArgumentException("Email cannot contain space!");
            }
        }
        int at = email.lastIndexOf("@");
        int at2 = email.indexOf("@");
        if(at == -1 || at != at2){
            throw new IllegalArgumentException("Check the @! Email invalid!");
        }

        String email1 = email.substring(0, at);
        String email2 = email.substring(at+1);

        if(email1.isEmpty()){
            throw new IllegalArgumentException("Local name can't be empty!");
        }

        if (!email2.contains(".")) {
            throw new IllegalArgumentException("The domain needs a dot!");
        }
        if (email2.startsWith(".") || email2.endsWith(".")) {
            throw new IllegalArgumentException("The domain cannot start or end with a dot!");
        }
        if (email2.contains("..")) {
            throw new IllegalArgumentException("The domain cannot have two dots in a row!");
        }

        return true;
    }

    public String getDomain(){
        int at = email.lastIndexOf("@");
        return email.substring(at+1);
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("REVIEWER: ").append(email).append("\n");
        sb.append("   REVIEW: ").append(text).append("\n");
        return sb.toString();
    }
}
