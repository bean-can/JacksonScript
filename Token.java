public class Token {
    private String regex;
        private String token;
        public Token(String token, String regex){
            this.token = token;
            this.regex = regex;
        }
        public String getRegex(){
            return this.regex;
        }
        public String getToken(){
            return this.token;
        }
}
