package Parser.statements;
import Parser.*;
import Tokenizer.*;
import Visitor.Visitor;

public class ParameterNode extends StatementNode {
    public ParameterNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_INT", "int"));
        FIRST.add(new Token("KW_STRING", "string"));
        FIRST.add(new Token("KW_BOOLEAN", "boolean"));
        FIRST.add(new Token("KW_POKEMON", "pokemon"));
    }
public AstNode parse() {
    if (parser.tokens.get(parser.tokenIndex).getTokenName().equals("KW_INT")) {
        consume("KW_INT");
    } else if (parser.tokens.get(parser.tokenIndex).getTokenName().equals("KW_STRING")) {
        consume("KW_STRING");
    } else if (parser.tokens.get(parser.tokenIndex).getTokenName().equals("KW_BOOLEAN")) {
        consume("KW_BOOLEAN");
    } else if (parser.tokens.get(parser.tokenIndex).getTokenName().equals("KW_POKEMON")) {
        consume("KW_POKEMON");
    } else {
        System.err.println("Expected parameter type but found: " + 
            parser.tokens.get(parser.tokenIndex).getTokenName());
        parser.errorCount++;
    }
    consume("IDENTIFIER");
    return this;
}
@Override
    public Object accept(Visitor visitor) {
        return visitor.visitParameter(this);
    }
}
