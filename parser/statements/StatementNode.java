package parser.statements;
import java.util.ArrayList;
import Tokenizer.Token;
import parser.AstNode;
import parser.Parser;

public class StatementNode extends AstNode {
    public StatementNode(Parser parser){
        super(parser);
        FIRST.add(new Token("KW_POKEMON","Pokemon"));
        FIRST.add(new Token("KW_INT","int"));
        FIRST.add(new Token("KW_STRING","String"));
        FIRST.add(new Token("KW_BOOLEAN","Boolean"));
        FIRST.add(new Token("KW_FUNCTION","function"));
        FIRST.add(new Token("KW_IF","if"));
        FIRST.add(new Token("KW_ELSEIF","elseif"));
        FIRST.add(new Token("KW_ELSE","else"));
        FIRST.add(new Token("KW_WHILE","while"));
        FIRST.add(new Token("KW_FOR","for"));
        FIRST.add(new Token("KW_BREAK","break"));
        FIRST.add(new Token("KW_CONTINUE","continue"));
        FIRST.add(new Token("KW_RETURN","return"));
        FIRST.add(new Token("KW_PRINT","print"));
        FIRST.add(new Token("KW_SHOW","show"));
        FIRST.add(new Token("KW_SPELLDATABASE","spelldatabase"));
        FIRST.add(new Token("IDENTIFIER","[a-zA-Z][a-zA-Z0-9]*"));
    }
    @Override
    public AstNode createChild() {
        Token currentToken = parser.tokens.get(parser.tokenIndex);  
        if (currentToken.getTokenName().equals("KW_POKEMON") || 
            (currentToken.getTokenName().equals("KW_INT")) ||
            (currentToken.getTokenName().equals("KW_STRING")) ||
            (currentToken.getTokenName().equals("KW_BOOLEAN")) ||
            (currentToken.getTokenName().equals("KW_FUNCTION"))) return new VariableDeclarationNode(parser);
        if (currentToken.getTokenName().equals("KW_IF")) return new IfStatementNode(parser);
        if (currentToken.getTokenName().equals("KW_WHILE")) return new WhileStatementNode(parser);
        if (currentToken.getTokenName().equals("KW_FOR")) return new ForStatementNode(parser);
        if (currentToken.getTokenName().equals("KW_BREAK")) return new BreakStatementNode(parser);
        if (currentToken.getTokenName().equals("KW_CONTINUE")) return new ContinueStatementNode(parser);
        if (currentToken.getTokenName().equals("KW_RETURN")) return new ReturnStatementNode(parser);
        if (currentToken.getTokenName().equals("KW_PRINT")) return new PrintStatementNode(parser);
        if (currentToken.getTokenName().equals("KW_SHOW")) return new ShowStatementNode(parser);
        if (currentToken.getTokenName().equals("KW_SPELLDATABASE")) return new SpellDatabaseStatementNode(parser);
        return null;
    }
}
