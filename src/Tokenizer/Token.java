package Tokenizer;

public class Token{
    private String regex;
        private String token;
        public Token(String token, String regex){
            this.token = token;
            this.regex = regex;
        }
        public String getRegex(){
            return this.regex;
        }
        public String getTokenName(){
            return this.token;
        }
        @Override
        public boolean equals(Object obj) {
            if (this.getTokenName().equals(((Token) obj).getTokenName())) {
                return true;
            }
            return false;

        }
    }