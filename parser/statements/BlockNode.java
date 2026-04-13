package parser.statements;
import Tokenizer.*;
import parser.*;

public class BlockNode extends StatementNode {
    public BlockNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("LBRACE", "{"));
    }
    @Override
    public AstNode parse() {
        parser.tokenIndex++; // Consume the '{' token
        while (parser.tokenIndex < parser.tokens.size() && !parser.tokens.get(parser.tokenIndex).equals(new Token("RBRACE", "\\}"))) {
            addChild(new StatementNode(parser).parse());
        }
        parser.tokenIndex++; // Consume the '}' token
        return this;
    }
    @Override
    public AstNode createChild() {
        return null;
    }
    
}
