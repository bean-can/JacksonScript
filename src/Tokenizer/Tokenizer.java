package Tokenizer;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Tokenizer{
    public static ArrayList<Token> main(String[] args){
        System.out.println("\n\n\nTokenizer started...");
        String path = args[0];
        //String path = "./src/Tokenizer/TestScript.jackscript";
        ArrayList<Token> tokens = new ArrayList<Token>();
        ArrayList<Token> output = new ArrayList<Token>();
        {
        tokens.add(new Token("KW_POKEMON","Pokemon"));
        tokens.add(new Token("KW_INT","int"));
        tokens.add(new Token("KW_STRING","String"));
        tokens.add(new Token("KW_BOOLEAN","boolean"));
        tokens.add(new Token("KW_FUNCTION","function"));
        tokens.add(new Token("KW_VOID","void"));
        tokens.add(new Token("KW_IF","if"));
        tokens.add(new Token("KW_ELSEIF","elseif"));
        tokens.add(new Token("KW_ELSE","else"));
        tokens.add(new Token("KW_WHILE","while"));
        tokens.add(new Token("KW_FOR","for"));
        tokens.add(new Token("KW_BREAK","break"));
        tokens.add(new Token("KW_CONTINUE","continue"));
        tokens.add(new Token("KW_RETURN","return"));
        tokens.add(new Token("KW_PRINT","print"));
        tokens.add(new Token("KW_SHOW","show"));
        tokens.add(new Token("KW_SPELLDATABASE","spelldatabase"));
        tokens.add(new Token("KW_move1","move1"));
        tokens.add(new Token("KW_move2","move2"));
        tokens.add(new Token("KW_move3","move3"));
        tokens.add(new Token("KW_move4","move4"));
        tokens.add(new Token("KW_TRUE","true"));
        tokens.add(new Token("KW_FALSE","false"));
        tokens.add(new Token("IDENTIFIER","[a-zA-Z][a-zA-Z0-9]*"));
        tokens.add(new Token("INT_LITERAL","0|[1-9][0-9]*"));
        tokens.add(new Token("STRING_LITERAL","\"[^\"]*\""));
        tokens.add(new Token("OP_GT", ">"));
        tokens.add(new Token("OP_LT", "<"));
        tokens.add(new Token("OP_GTE", ">="));
        tokens.add(new Token("OP_LTE", "<="));
        tokens.add(new Token("OP_ASSIGN","="));
        tokens.add(new Token("OP_EQUALS","=="));
        tokens.add(new Token("OP_INCREMENT", "\\+\\+"));
        tokens.add(new Token("OP_DECREMENT", "--"));
        tokens.add(new Token("OP_PLUS_ASSIGN","\\+="));
        tokens.add(new Token("OP_MINUS_ASSIGN","-="));
        tokens.add(new Token("OP_PLUS","\\+"));
        tokens.add(new Token("OP_MINUS","-"));
        tokens.add(new Token("OP_MULTIPLY","\\*"));
        tokens.add(new Token("OP_DIVIDE","/"));
        tokens.add(new Token("OP_AND","&&"));
        tokens.add(new Token("OP_OR","\\|\\|"));
        tokens.add(new Token("OP_NOT","!"));
        tokens.add(new Token("OP_NOTEQUAL","!="));
        tokens.add(new Token("LPAREN","\\("));
        tokens.add(new Token("RPAREN","\\)"));
        tokens.add(new Token("LBRACE","\\{"));
        tokens.add(new Token("RBRACE","\\}"));
        tokens.add(new Token("SEMICOLON",";"));
        tokens.add(new Token("COMMA",","));
        tokens.add(new Token("DOT","\\."));
        }
        try {
            String content = Files.readString(Paths.get(path));
            //System.out.println(content);
            Pattern pattern;
            Matcher matcher;
            for (int i = 0; i<content.length();i++){
                String largestMatch = "";
                String tokenType = "";
                for (int j = 0; j<tokens.size(); j++){
                    pattern = Pattern.compile(tokens.get(j).getRegex());
                    matcher = pattern.matcher(content);
                    if(matcher.find(i) && matcher.start() == i){
                        if (matcher.end()-matcher.start() > largestMatch.length()){
                            largestMatch = matcher.group();
                            tokenType = tokens.get(j).getTokenName();
                        }
                    }
                }
                if (!largestMatch.isEmpty()){
                    i += largestMatch.length() - 1;
                    output.add(new Token(tokenType, largestMatch));
                }
            }
        } catch (IOException e){
            e.printStackTrace();
        }
        return output; //output is an ArrayList of Tokens
    }
}
