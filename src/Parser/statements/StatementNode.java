package Parser.statements;
import Parser.AstNode;
import Parser.Parser;
import Tokenizer.Token;
import Visitor.Visitor;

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
        parser.statementCount++;
        Token currentToken = parser.tokens.get(parser.tokenIndex);
        if (currentToken.getTokenName().equals("KW_POKEMON") || 
            (currentToken.getTokenName().equals("KW_INT")) ||
            (currentToken.getTokenName().equals("KW_STRING")) ||
            (currentToken.getTokenName().equals("KW_BOOLEAN"))) return new VariableDeclarationNode(parser);
        else if (currentToken.getTokenName().equals("KW_IF")) return new IfStatementNode(parser);
        else if (currentToken.getTokenName().equals("KW_WHILE")) return new WhileStatementNode(parser);
        else if (currentToken.getTokenName().equals("KW_FOR")) return new ForStatementNode(parser);
        else if (currentToken.getTokenName().equals("KW_BREAK")) return new BreakStatementNode(parser);
        else if (currentToken.getTokenName().equals("KW_CONTINUE")) return new ContinueStatementNode(parser);
        else if (currentToken.getTokenName().equals("KW_RETURN")) return new ReturnStatementNode(parser);
        else if (currentToken.getTokenName().equals("KW_PRINT")) return new PrintStatementNode(parser);
        else if (currentToken.getTokenName().equals("KW_SHOW")) return new ShowStatementNode(parser);
        else if (currentToken.getTokenName().equals("KW_SPELLDATABASE")) return new SpellDatabaseStatementNode(parser);
        else if (currentToken.getTokenName().equals("IDENTIFIER")) return new IdentifierStartNode(parser);
        else if (currentToken.getTokenName().equals("KW_FUNCTION")) return new FunctionDeclarationNode(parser);
        else {
            parser.errorCount++;
            System.err.println("Unexpected token at statement start: " + currentToken.getTokenName());
        }
        
        return null;
    }
    @Override
    public Object accept(Visitor visitor) {
        return visitor.visitStatement(this);
    }
}
