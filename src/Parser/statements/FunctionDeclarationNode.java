package Parser.statements;
import Parser.*;
import Tokenizer.*;
import Visitor.Visitor;

public class FunctionDeclarationNode extends StatementNode {
    public FunctionDeclarationNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_FUNCTION", "function"));
    }
    @Override
    public AstNode parse() {
        consume("KW_FUNCTION");
        if (parser.tokens.get(parser.tokenIndex).getTokenName().equals("KW_VOID")) {
            consume("KW_VOID"); 
        } else if (parser.tokens.get(parser.tokenIndex).getTokenName().equals("KW_INT")) {
            consume("KW_INT");
        } else if (parser.tokens.get(parser.tokenIndex).getTokenName().equals("KW_STRING")) {
            consume("KW_STRING");
        } else if (parser.tokens.get(parser.tokenIndex).getTokenName().equals("KW_BOOLEAN")) {
            consume("KW_BOOLEAN");
        } else if (parser.tokens.get(parser.tokenIndex).getTokenName().equals("KW_SPELLDATABASE")) {
            consume("KW_SPELLDATABASE");
        } else {
            parser.errorCount++;
            throw new RuntimeException("Expected return type (void, int, string, or boolean) but found: " + parser.tokens.get(parser.tokenIndex));
        }
        consume("IDENTIFIER"); 
        consume("LPAREN");
        while (parser.tokenIndex < parser.tokens.size() && !parser.tokens.get(parser.tokenIndex).equals(new Token("RPAREN", ")"))) {
            addChild(new ParameterNode(parser).parse());
            if (parser.tokens.get(parser.tokenIndex).equals(new Token("COMMA", ","))) {
                consume("COMMA"); 
            } else {
                break;
            }
        }
        consume("RPAREN"); 
        addChild(new BlockNode(parser).parse());
        return this;
    }
    @Override
    public Object accept(Visitor visitor) {
        return visitor.visitFunctionDeclaration(this);
    }
}
